package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data               // Getter, Setter, toString, equals, hashCode 자동 생성
@NoArgsConstructor  // 기본 생성자 자동 생성
@AllArgsConstructor // 모든 필드 생성자 자동 생성
public class EmpDTO {

    private Integer id;
    private String lastName;
    private String firstName;
    private String userId;
    private Date startDate;
    private String comments;
    private Integer managerId;
    private String title;
    private Integer deptId;
    private BigDecimal salary;
    private BigDecimal commissionPct;
}
