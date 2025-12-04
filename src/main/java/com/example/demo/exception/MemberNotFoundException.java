package com.example.demo.exception;

public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(String id) {
        super("회원이 존재하지 않습니다: " + id);
    }
}
