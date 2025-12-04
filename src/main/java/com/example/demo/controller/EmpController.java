package com.example.demo.controller;

import com.example.demo.dto.EmpDTO;
import com.example.demo.service.EmpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/emp")
public class EmpController {

    private final EmpService empService;

    /** 전체 사원 조회 */
    @GetMapping("/list")
    public ResponseEntity<List<EmpDTO>> getEmpList() {
        log.info("[GET] /api/emp/list 요청");
        List<EmpDTO> list = empService.getEmpList();
        return ResponseEntity.ok(list);
    }

    /** 사원 상세 조회 */
    @GetMapping("/detail/{id}")
    public ResponseEntity<EmpDTO> getEmpDetail(@PathVariable("id") Integer id) {
        log.info("[GET] /api/emp/detail/{} 요청", id);
        EmpDTO emp = empService.getEmpById(id);
        if (emp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(emp);
    }

    /** 사원 등록 */
    @PostMapping("/create")
    public ResponseEntity<EmpDTO> createEmp(@RequestBody EmpDTO emp) {
        log.info("[POST] /api/emp/create 요청, emp={}", emp);
        empService.createEmp(emp);
        return ResponseEntity.ok(emp);
    }

    /** 사원 수정 */
    @PutMapping("/update/{id}")
    public ResponseEntity<EmpDTO> editEmp(@PathVariable("id") Integer id,
                                          @RequestBody EmpDTO emp) {
        log.info("[PUT] /api/emp/update/{} 요청, emp={}", id, emp);
        emp.setId(id);
        empService.updateEmp(emp);
        return ResponseEntity.ok(emp);
    }

    /** 사원 삭제 */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteEmp(@PathVariable("id") Integer id) {
        log.info("[DELETE] /api/emp/delete/{} 요청", id);
        empService.deleteEmp(id);
        return ResponseEntity.noContent().build();
    }
}
