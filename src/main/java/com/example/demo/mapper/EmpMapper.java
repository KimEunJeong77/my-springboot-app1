package com.example.demo.mapper;

import com.example.demo.dto.EmpDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface EmpMapper {

    // 전체 조회
    List<EmpDTO> findAll();

    // ID로 조회
    EmpDTO findById(@Param("id") Integer id);

    // 삽입
    int insert(EmpDTO emp);

    // 수정
    int updateEmp(EmpDTO emp);

    // 삭제
    int deleteEmp(@Param("id") Integer id);
}
