package com.example.demo.service;

import com.example.demo.dto.EmpDTO;
import com.example.demo.exception.EmpNotFoundException;
import com.example.demo.mapper.EmpMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class EmpServiceImpl implements EmpService {

    private final EmpMapper empMapper;

    /** 전체 사원 조회 */
    @Override
    public List<EmpDTO> getEmpList() {
        log.info("전체 사원 조회");
        return empMapper.findAll();
    }

    /** 사원 상세 조회 */
    @Override
    public EmpDTO getEmpById(Integer id) {
        EmpDTO emp = empMapper.findById(id);
        if (emp == null) {
            throw new EmpNotFoundException(id);
        }
        return emp;
    }

    /** 사원 등록 */
    @Override
    public int createEmp(EmpDTO emp) {
        log.info("사원 등록, emp={}", emp);
        return empMapper.insert(emp);
    }

    /** 사원 수정 */
    @Override
    public void updateEmp(EmpDTO emp) {
        int rows = empMapper.updateEmp(emp);
        if (rows == 0) {
            throw new EmpNotFoundException(emp.getId());
        }
    }

    /** 사원 삭제 */
    @Override
    public void deleteEmp(Integer id) {
        int rows = empMapper.deleteEmp(id);
        if (rows == 0) {
            throw new EmpNotFoundException(id);
        }
        log.info("사원 삭제 완료, id={}", id);
    }
}
