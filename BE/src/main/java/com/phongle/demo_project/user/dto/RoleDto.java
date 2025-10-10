package com.phongle.demo_project.user.dto;

import com.phongle.demo_project.user.enums.RoleEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleDto {
    private Integer id;
    private RoleEnum name;
    private String displayName;
}
