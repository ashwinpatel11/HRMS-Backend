package com.user.service;


import com.user.dto.CompanyDto;
import com.user.dto.UserRequestDto;
import com.user.dto.UserResponseDto;
import com.user.entity.BaseEntity;
import com.user.entity.Company;
import com.user.entity.Role;
import com.user.entity.User;
import com.user.enums.Message;
import com.user.enums.UserRole;
import com.user.exception.CustomException;
import com.user.jwt.CommonUtil;
import com.user.repository.CompanyRepository;
import com.user.repository.RoleRepository;
import com.user.service.CompanyService;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final RoleRepository roleRepository;
    private final UserService userService;
    private final CommonUtil commonUtil;
    private static final Logger logger = LoggerFactory.getLogger(CompanyService.class);


    public String createCompany(CompanyDto companyDto) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name())) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }

        Company existingCompany = null;
        if (companyDto.id() == 0) {
            existingCompany = new Company();
        } else {
            existingCompany = companyRepository.findById(companyDto.id()).orElseThrow(() -> new RuntimeException("Company not found with id: " + companyDto.id()));
        }
        existingCompany.setCompanyName(companyDto.companyName());
        existingCompany.setCompanyCode(companyDto.companyCode());
        existingCompany.setCompanyType(companyDto.companyType());
        existingCompany.setRegistrationNo(companyDto.registrationNo());
        existingCompany.setAddress(companyDto.address());
        existingCompany.setPanNo(companyDto.panNo());
        existingCompany.setDescription(companyDto.description());
        List<Role> roleList = companyDto.roleList().stream().map(r -> roleRepository.findById(r).get()).collect(Collectors.toList());
        existingCompany.setRoleList(roleList);
        existingCompany.setActive(true);

        User user = existingCompany.getUser();
        UserRequestDto userRequestDto = new UserRequestDto(user != null ? existingCompany.getUser().getId() : 0, companyDto.contactPerson(), companyDto.email(), companyDto.contactPerson().toLowerCase().substring(0, 3) + "123", companyDto.mobileNo(), UserRole.ADMIN);

        UserResponseDto userResponseDto = userService.addEmp(userRequestDto, existingCompany.getId() != null ? existingCompany.getId() : 0);
        existingCompany.setUser(userService.getSingleUser(userResponseDto.id()));
        companyRepository.save(existingCompany);
        roleRepository.saveAll(roleList);
        return "Company Data Save";
    }

    public CompanyDto getCompanyById(Long id) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name())) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        Company c = companyRepository.findById(id).orElseThrow(() -> new RuntimeException("Company not found with id: " + id));

        User user = c.getUser();
        return new CompanyDto(c.getId(), c.getCompanyName(), c.getCompanyCode(), c.getCompanyType(), c.getRegistrationNo(), user != null ? user.getName() : null, user != null ? user.getMobile() : null, user != null ? user.getEmail() : null, c.getAddress(), c.getPanNo(), c.getDescription(), c.getRoleList().stream().map(BaseEntity::getId).toList());
    }


    public List<CompanyDto> getAllCompanies() {
        User loggedInUser = commonUtil.getLoggedInUser();
        logger.info("getAllCompany started");
        if (!loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name())) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        logger.info("getAllUser ended");
        return companyRepository.findAll()
                .stream()
                .map(c -> {
                    User user = c.getUser();
                    return new CompanyDto(
                            c.getId(),
                            c.getCompanyName(),
                            c.getCompanyCode(),
                            c.getCompanyType(),
                            c.getRegistrationNo(),
                            c.getUser() != null ? c.getUser().getName() : null,
                            c.getUser() != null ? c.getUser().getMobile() : null,
                            c.getUser() != null ? c.getUser().getEmail() : null,
                            c.getAddress(),
                            c.getPanNo(),
                            c.getDescription(),
                            null
                    );
                })
                .toList();
    }

    public String deleteCompany(Long id) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name())) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        Company existingCompany = companyRepository.findById(id).orElseThrow(() -> new RuntimeException("Company not found with id: " + id));
        existingCompany.setActive(false);
        companyRepository.save(existingCompany);
        return "Company Deleted";
    }
}