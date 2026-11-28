package com.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
public class Role extends BaseEntity {

    private String name;

    private String description;

    private String grade;

    @ManyToMany(mappedBy = "roleList")
    private List<Company> companyList;


}