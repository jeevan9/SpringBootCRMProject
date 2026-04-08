package com.crm.sales.common.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final String code;

    public BusinessException(String message) {
        super(message);
        this.code = "ERR_BIZ_001";
    }

    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
    }
}
