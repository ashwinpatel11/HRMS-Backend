package com.user.dto;

import java.util.List;

public record CompanyDto(long id, String companyName,

                         String companyCode,

                         String companyType,

                         String registrationNo,

                         String contactPerson,
                         String mobileNo,
                         String email,
                         String address,
                         String panNo,
                         String description,
                         List<Long> roleList

                         ) {
}