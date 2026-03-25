package com.ecommerce.Backend.exeption;

public class ResourceNotFoundException extends Throwable {

    Long fieldId;
    String field;
    String resourceName;
    String fieldName;

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String field, String resourceName, String fieldName) {
        super(String.format("%s not found with %s: %s", resourceName,field,fieldName));
        this.field = field;
        this.resourceName = resourceName;
        this.fieldName = fieldName;
    }

    public ResourceNotFoundException(Long fieldId, String resourceName, String field) {
        super(String.format("%s not found with %s: %d", resourceName,field,fieldId));
        this.fieldId = fieldId;
        this.resourceName = resourceName;
        this.field = field;
    }
}
