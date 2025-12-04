package com.example.demo.controller;

import com.example.demo.common.ApiResponse;
import com.example.demo.dto.MemberDTO;
import com.example.demo.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@CrossOrigin(origins = "http://localhost:3000")
@RestController   // ✅ @Controller → @RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/members") // REST API용 prefix 변경 권장
public class MemberController {


	private final MemberService memberService;

	/** 회원 목록 조회 */
	@GetMapping
	public ResponseEntity<ApiResponse<List<MemberDTO>>> list() {
		log.info("GET /api/members - 회원 목록 조회");
		List<MemberDTO> list = memberService.getMemberList();
		return ResponseEntity.ok(
				new ApiResponse<>(true, "회원 목록 조회 성공", list)
		);
	}

	/** 회원 상세 조회 */
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<MemberDTO>> get(@PathVariable String id) {
		log.info("GET /api/members/{} - 회원 상세 조회", id);
		MemberDTO member = memberService.getMemberById(id);

		if (member == null) {
			return ResponseEntity
					.status(404)
					.body(new ApiResponse<>(false, "회원을 찾을 수 없습니다.", null));
		}

		return ResponseEntity.ok(
				new ApiResponse<>(true, "회원 조회 성공", member)
		);
	}

	/** 회원 등록 */
	@PostMapping
	public ResponseEntity<ApiResponse<MemberDTO>> create(@RequestBody MemberDTO member) {
		log.info("POST /api/members - 회원 등록");
		memberService.createMember(member);

		return ResponseEntity
				.status(201)
				.body(new ApiResponse<>(true, "회원 등록 성공", member));
	}

	/** 회원 수정 */
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<MemberDTO>> update(@PathVariable String id,
															 @RequestBody MemberDTO member) {
		log.info("PUT /api/members/{} - 회원 수정", id);
		member.setId(id);
		memberService.updateMember(member);

		return ResponseEntity.ok(
				new ApiResponse<>(true, "회원 수정 성공", member)
		);
	}

	/** 회원 삭제 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable String id) {
		log.info("DELETE /api/members/{} - 회원 삭제", id);
		memberService.deleteMember(id);
		return ResponseEntity.noContent().build();
	}

}

