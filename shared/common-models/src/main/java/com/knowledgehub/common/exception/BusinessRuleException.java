package com.knowledgehub.common.exception;

public class BusinessRuleException extends BaseException {
    public BusinessRuleException(String message) {
        super(message, HttpStatus.UNPROCESSABLE_ENTITY, "BUSINESS_RULE_VIOLATION");
    }
}