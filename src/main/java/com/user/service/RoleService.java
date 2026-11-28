package com.user.service;

import com.user.dto.RoleDto;
import com.user.entity.Company;
import com.user.entity.Role;
import com.user.entity.User;
import com.user.enums.Message;
import com.user.enums.UserRole;
import com.user.exception.CustomException;
import com.user.jwt.CommonUtil;
import com.user.repository.CompanyRepository;
import com.user.repository.RoleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class RoleService {

    private final CommonUtil commonUtil;
    private final RoleRepository roleRepository;
    private final CompanyRepository companyRepository;

    public String addRole(String description, String grade, UserRole userRole) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name())) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        if (roleRepository.existsByName(userRole.name())) {
            throw new CustomException(Message.Role_Already_Exist.name());
        }
        Role role = new Role();
        role.setName(userRole.name());
        role.setGrade(grade);
        role.setDescription(description);
        roleRepository.save(role);
        return role.getName() + " " + Message.Role_Added_Successfully.name();
    }


    public RoleDto getRole(long id) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!(loggedInUser.getRole().equals(UserRole.ADMIN.name()) || loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name()))) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        Role r = roleRepository.findById(id).get();
        return new RoleDto(r.getId(), r.getName(), r.getGrade(), r.getDescription());
    }

    public List<RoleDto> getAllRoles() {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (!(loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name()) || loggedInUser.getRole().equals(UserRole.ADMIN.name()) || loggedInUser.getRole().equals(UserRole.HR.name()))) {
            throw new CustomException(Message.You_Do_Not_Have_Permission.name());
        }
        List<Role> roleList;
        if (loggedInUser.getRole().equals(UserRole.SUPER_ADMIN.name())) {
            roleList = roleRepository.findByNameNotContains(UserRole.SUPER_ADMIN.name());
        } else {
            Company company = companyRepository.findById(loggedInUser.getCompanyId()).get();
            roleList = company.getRoleList();
        }
        return roleList.stream().map(r -> new RoleDto(r.getId(), r.getName(), r.getGrade(), r.getDescription())).toList();
    }

}
