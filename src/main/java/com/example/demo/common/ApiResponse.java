package com.example.demo.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    boolean success ;  // 요청 성공 여부
    String message="";   // 설명 메시지
    T data;           // 실제 데이터
}
