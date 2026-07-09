package com.example.exam.core.exception;

import com.example.exam.core.result.ResultCode;

import lombok.Getter;

@Getter
public class AuthException extends RuntimeException {
    
    private ResultCode code;

    public AuthException() {
        super(ResultCode.FAIL.getMsg());
        this.code = ResultCode.FAIL;
    }

    public AuthException(ResultCode code) {
        super(code.getMsg());
        this.code = code;
    }

    public AuthException(ResultCode code, String msg) {
        super(msg);
        this.code = code;
    }
}
