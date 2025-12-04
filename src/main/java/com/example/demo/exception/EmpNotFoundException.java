package com.example.demo.exception;

public class EmpNotFoundException extends RuntimeException {

    public EmpNotFoundException(Integer id) {
        super("사원 정보가 존재하지 않습니다. ID=" + id);
    }

    public EmpNotFoundException(String message) {
        super(message);
    }
}
