package com.example.demo.controller;

import com.example.demo.dto.MemberDTO;
import com.example.demo.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController   // ✅ @Controller → @RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/member") // REST API용 prefix 변경 권장
public class MemberController {

	private final MemberService memberService;

	/** 회원 목록 조회 */
	@GetMapping("/list")
	public ResponseEntity<List<MemberDTO>> getMemberList() {
		log.info("[GET] /api/member/list 요청");
		List<MemberDTO> list = memberService.getMemberList();
		return ResponseEntity.ok(list);  // ✅ JSON 자동 변환
	}

	/** 회원 상세 조회 */
	@GetMapping("/detail/{id}")
	public ResponseEntity<MemberDTO> getMemberDetail(@PathVariable("id") String id) {
		log.info("[GET] /api/member/detail/{} 요청", id);
		MemberDTO member = memberService.getMemberById(id);
		if (member == null) {
			return ResponseEntity.notFound().build(); // 404 반환
		}
		return ResponseEntity.ok(member);
	}

	/** 회원 등록 */
	@PostMapping("/create")
	public ResponseEntity<MemberDTO> createMember(@RequestBody MemberDTO member) {
		log.info("[POST] /api/member/create 요청, member={}", member);
		memberService.createMember(member);
		return ResponseEntity.ok(member);
	}

	/** 회원 수정 */
	@PutMapping("/edit/{id}")
	public ResponseEntity<MemberDTO> editMember(@PathVariable("id") String id,
												@RequestBody MemberDTO member) {
		log.info("[PUT] /api/member/edit/{} 요청, member={}", id, member);
		member.setId(id); // PathVariable id 반영
		memberService.updateMember(member);
		return ResponseEntity.ok(member);
	}

	/** 회원 삭제 */
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteMember(@PathVariable("id") String id) {
		log.info("[DELETE] /api/member/delete/{} 요청", id);
		memberService.deleteMember(id);
		return ResponseEntity.noContent().build(); // 204 No Content
	}
}

