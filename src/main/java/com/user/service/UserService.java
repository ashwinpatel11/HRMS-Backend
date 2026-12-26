package com.user.service;

import com.user.dto.DashboardDto;
import com.user.dto.PersonalDetailRequestDto;
import com.user.dto.UserRequestDto;
import com.user.dto.UserResponseDto;
import com.user.entity.Image;
import com.user.entity.PersonalDetail;
import com.user.entity.User;
import com.user.enums.Message;
import com.user.enums.UserRole;
import com.user.exception.CustomException;
import com.user.jwt.CommonUtil;
import com.user.repository.ImageRepository;
import com.user.repository.PersonalDetailRepository;
import com.user.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PersonalDetailRepository personalDetailRepository;

    private final PasswordEncoder passwordEncoder;

    private final CommonUtil commonUtil;
    private final ImageRepository imageRepository;

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);


    public UserResponseDto addEmp(UserRequestDto userRequestDto, long companyId) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!(loggedInUser.getRole().equals(UserRole.ADMIN.name()) || loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name()) || loggedInUser.getRole().equals(UserRole.HR.name()))) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        User user = User.dtoToUser(userRequestDto);
        if (userRequestDto.id() != 0) {
            User existingUser = getSingleUser(userRequestDto.id());
            user.setId(userRequestDto.id());
            user.setCreatedBy(existingUser.getCreatedBy());
            user.setCreatedAt(existingUser.getCreatedAt());

        }
        if (userRequestDto.id() == 0) {
            user.setCreatedBy(loggedInUser.getId());
            user.setLeaveBalance(12);
            user.setJoiningDate(LocalDate.now());

        }
        user.setRole(userRequestDto.userRole().name());
        user.setUpdatedBy(loggedInUser.getId());
        if (userRequestDto.userRole().name().equals(UserRole.ADMIN.name())) {
            user.setCompanyId(companyId);
        } else {
            user.setCompanyId(loggedInUser.getCompanyId());
        }

        user.setActive(true);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User user1 = userRepository.save(user);
        UserResponseDto responseDto = new UserResponseDto(user1.getId(), user1.getName(), user1.getEmail(), user1.getMobile());
        return responseDto;
    }

    public User getSingleUser(long id) {
        if (id == 0) {
            User loggedInUser = commonUtil.getLoggedInUser();
            id = loggedInUser.getId();
        }
        User user = userRepository.findById(id).orElseThrow(() -> new CustomException(Message.User_Not_Found.name()));

        return user;
    }

    public String deleteUser(long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new CustomException(Message.User_Not_Found.name()));
        userRepository.deleteById(id);
        return Message.User_Deleted_Successfully.name();
    }

    public List<User> getAllUser() {
        User loggedInUser = commonUtil.getLoggedInUser();
        logger.info("getAllUser started");
        if (!(loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name()) || loggedInUser.getRole().equals(UserRole.ADMIN.name()) || loggedInUser.getRole().equals(UserRole.HR.name()))) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        List<User> userList = new ArrayList<>();
        if (loggedInUser.getId() == 1) {
            userList = userRepository.findActiveUser();
        } else {
            userList = userRepository.findByCreatedByAndIdNot(loggedInUser.getId(), loggedInUser.getId());
        }

        if (userList.isEmpty()) {
            throw new CustomException(Message.User_Not_Found.name());
        }
        logger.info("getAllUser ended");
        return userList;
    }

    public List<String> getAllDept() {
        return userRepository.getAllDept();
    }

    public List<User> getAllManager(String empType) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!(loggedInUser.getRole().equals(UserRole.ADMIN.name()) || loggedInUser.getRole().equals(UserRole.HR.name()))) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        List<User> empList = new ArrayList<>();
        if (empType != null) {
            empType = empType.toUpperCase();
            empList = userRepository.findByRole(empType);
        } else {
            empList = userRepository.findAll();
        }
        if (empList.isEmpty()) {
            throw new CustomException(Message.User_Not_Found.name());
        }
        return empList;
    }

    public DashboardDto getCount() {
        return new DashboardDto(userRepository.count(), userRepository.findActiveUser().size());
    }

    public String uploadFile(MultipartFile multipartFile) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!(loggedInUser.getRole().equals(UserRole.ADMIN.name()) || loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name()) || loggedInUser.getRole().equals(UserRole.HR.name()))) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }

        String contentType = multipartFile.getContentType();
        if (!"image/png".equals(contentType)) {
            throw new CustomException("Only PNG images are allowed");
        }
        if (multipartFile == null || multipartFile.isEmpty()) {
            throw new CustomException("Image is not valid");
        }
        if (multipartFile.getSize() > 500 * 1024) {
            throw new CustomException("Image size must not exceed 2 MB");
        }
        Image image = null;
        image = imageRepository.findByCompanyId(loggedInUser.getCompanyId());
        if (image == null) {
            image = new Image();
        }
        image.setName(multipartFile.getOriginalFilename());
        image.setImageType(multipartFile.getContentType());
        image.setCompanyId(loggedInUser.getCompanyId());
        imageRepository.save(image);
        writeFile(multipartFile);
        return "logo uploaded";
    }

    public void writeFile(MultipartFile multipartFile) {
        User loggedInUser = commonUtil.getLoggedInUser();
        String rootPath = System.getProperty("user.dir");
        Path parentPath = Paths.get(rootPath).getParent();
        String uploadDir = parentPath + "/uploads/" + loggedInUser.getCompanyId() + "/";
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        String fileName = multipartFile.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, fileName);
        try {
            Files.copy(multipartFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new CustomException(e.getMessage());
        }
    }

    public String getLogo() {
        User loggedInUser = commonUtil.getLoggedInUser();
        String uploadDir = "D:/work/abm/uploads/" + loggedInUser.getCompanyId() + "/";
        Image image = imageRepository.findByCompanyId(loggedInUser.getCompanyId());
        //  return uploadDir + image.getName();
        if (image == null) {
            return null;
        }
        return "/uploads/"
                + loggedInUser.getCompanyId()
                + "/"
                + image.getName();
    }


    public PersonalDetailRequestDto getPersonalDetail(long id) {
        if (id == 0) {
            User loggedInUser = commonUtil.getLoggedInUser();
            id = loggedInUser.getId();
        }
        PersonalDetail personalDetail = personalDetailRepository.findByUser_Id(id);
        if (personalDetail == null) {
            return null;
        }

        return new PersonalDetailRequestDto(
                personalDetail.getBloodGroup(), personalDetail.getDateOfBirth(), personalDetail.getNationality(),
                personalDetail.getMaritalStatus(), personalDetail.getMarriageDate(), personalDetail.getSpouse(),
                personalDetail.getReligion(), personalDetail.isPhysicallyChallenged(), personalDetail.getHeight(),
                personalDetail.getWeight(), personalDetail.getIdentificationMark(), personalDetail.getHobby(),
                personalDetail.getCaste(), personalDetail.getDegree(), personalDetail.getEducationDuration(),
                personalDetail.getInstitute(), personalDetail.getGrade(), personalDetail.getHighestQualification(),
                personalDetail.getJoiningDate(), personalDetail.getDepartment(), personalDetail.getReportingManager(),
                personalDetail.getAssetName(), personalDetail.getAssetNumber(), personalDetail.getAssetAssignedDate(),
                personalDetail.getAssetStatus(), personalDetail.getStreet(), personalDetail.getCity(),
                personalDetail.getState(), personalDetail.getCountry()
        );
    }

    public String addPersonalDetail(PersonalDetailRequestDto dto) {
        User loggedInUser = commonUtil.getLoggedInUser();
        PersonalDetail personalDetail = personalDetailRepository.findByUser_Id(loggedInUser.getId());
        if (personalDetail == null) {
            personalDetail = new PersonalDetail();
            personalDetail.setUser(loggedInUser);
        }
        personalDetail.setBloodGroup(dto.bloodGroup());
        personalDetail.setDateOfBirth(dto.dateOfBirth());
        personalDetail.setNationality(dto.nationality());
        personalDetail.setMaritalStatus(dto.maritalStatus());
        personalDetail.setMarriageDate(dto.marriageDate());
        personalDetail.setSpouse(dto.spouse());
        personalDetail.setReligion(dto.religion());
        personalDetail.setPhysicallyChallenged(dto.physicallyChallenged());
        personalDetail.setHeight(dto.height());
        personalDetail.setWeight(dto.weight());
        personalDetail.setIdentificationMark(dto.identificationMark());
        personalDetail.setHobby(dto.hobby());
        personalDetail.setCaste(dto.caste());

        personalDetail.setDegree(dto.degree());
        personalDetail.setEducationDuration(dto.educationDuration());
        personalDetail.setInstitute(dto.institute());
        personalDetail.setGrade(dto.grade());
        personalDetail.setHighestQualification(dto.highestQualification());

        personalDetail.setJoiningDate(dto.joiningDate());
        personalDetail.setDepartment(dto.department());
        personalDetail.setReportingManager(dto.reportingManager());

        personalDetail.setAssetName(dto.assetName());
        personalDetail.setAssetNumber(dto.assetNumber());
        personalDetail.setAssetAssignedDate(dto.assetAssignedDate());
        personalDetail.setAssetStatus(dto.assetStatus());
        personalDetail.setStreet(dto.street());
        personalDetail.setCity(dto.city());
        personalDetail.setState(dto.state());
        personalDetail.setCountry("India");
        personalDetailRepository.save(personalDetail);
        return "Personal details saved successfully";
    }
}
