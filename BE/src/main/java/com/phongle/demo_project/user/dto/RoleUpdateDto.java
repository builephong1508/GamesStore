package com.phongle.demo_project.user.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RoleUpdateDto {
    private List<Integer> roleIds;
}
