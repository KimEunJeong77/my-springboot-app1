package com.example.demo.service;

import com.example.demo.dto.EmpDTO;
import java.util.List;

public interface EmpService {

    // 전체 사원 조회
    List<EmpDTO> getEmpList();

    // 사원 상세 조회
    EmpDTO getEmpById(Integer id);

    // 사원 등록
    int createEmp(EmpDTO emp);

    // 사원 수정
    void updateEmp(EmpDTO emp);

    // 사원 삭제
    void deleteEmp(Integer id);
}
