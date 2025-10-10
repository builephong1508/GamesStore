package com.phongle.demo_project.user.enums;

public enum RoleEnum {
    ADMIN("Admin"),
    USER("User"),
    MANAGER("Manager"),
    STAFF("Staff"),
    GUEST("Guest");

    private final String name;

    RoleEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

