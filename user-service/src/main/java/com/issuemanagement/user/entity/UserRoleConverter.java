package com.issuemanagement.user.entity;

import com.issuemanagement.user.entity.User.UserRole;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * JPA Converter for UserRole enum that handles case-insensitive matching
 * and maps legacy values to valid enum constants.
 */
@Converter(autoApply = false)
public class UserRoleConverter implements AttributeConverter<UserRole, String> {

    @Override
    public String convertToDatabaseColumn(UserRole role) {
        if (role == null) {
            return null;
        }
        return role.name();
    }

    @Override
    public UserRole convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return null;
        }
        
        String upperValue = dbData.toUpperCase().trim();
        
        // Map legacy values to valid enum constants
        switch (upperValue) {
            case "OWNER":
                return UserRole.OWNER;
            case "ASSIGNEE":
                return UserRole.ASSIGNEE;
            case "USER":
            case "MEMBER":
                // Map legacy "user" or "member" values to ASSIGNEE
                return UserRole.ASSIGNEE;
            case "ADMIN":
            case "MANAGER":
                // Map legacy "admin" or "manager" values to OWNER
                return UserRole.OWNER;
            default:
                // Default fallback for unknown values
                return UserRole.ASSIGNEE;
        }
    }
}
