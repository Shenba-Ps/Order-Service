package com.orderService.validator;

import lombok.Data;

import java.util.List;
@Data
public class ValidationResult {

    private boolean isValid =true;
    private List<String> errors;
    private Object object;
}
