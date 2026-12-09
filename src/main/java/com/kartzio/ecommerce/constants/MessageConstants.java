package com.kartzio.ecommerce.constants;

public class MessageConstants {

    private MessageConstants(){}

    // Generic Errors
    public static final String INTERNAL_SERVER_ERROR =
            "An unexpected error occurred";

    public static final String INVALID_REQUEST =
            "Invalid request data";

    public static final String VALIDATION_FAILED =
            "Validation failed";

    public static final String ACCESS_DENIED =
            "Access denied";

    public static final String UNAUTHORIZED =
            "Unauthorized access";

    // Resource Errors
    public static final String RESOURCE_NOT_FOUND =
            "Resource not found";

    public static final String RESOURCE_ALREADY_EXISTS =
            "Resource already exists";

    public static final String RESOURCE_IN_USE =
            "Resource is currently in use";

    // Database Errors
    public static final String DATABASE_ERROR =
            "Database operation failed";

    public static final String DATA_INTEGRITY_VIOLATION =
            "Data integrity violation";

    // Employee Specific
    public static final String EMPLOYEE_NOT_FOUND =
            "Employee not found with id: ";

    public static final String EMPLOYEE_ALREADY_EXISTS =
            "Employee already exists";

    // API Responses
    public static final String OPERATION_SUCCESSFUL =
            "Operation completed successfully";

    public static final String CREATED_SUCCESSFULLY =
            "Resource created successfully";

    public static final String UPDATED_SUCCESSFULLY =
            "Resource updated successfully";

    public static final String DELETED_SUCCESSFULLY =
            "Resource deleted successfully";
}
