package com.example.demo.service;

import com.example.demo.dto.MemberDTO;
import com.example.demo.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class MemberServiceImpl implements MemberService {

	private final MemberMapper memberMapper;

	/** 회원 목록 조회 */
	@Override
	public List<MemberDTO> getMemberList() {
		log.info("회원 목록 조회");
		return memberMapper.findAll();
	}

	/** 회원 상세 조회 */
	@Override
	public MemberDTO getMemberById(String id) {
		log.info("회원 상세 조회, id={}", id);
		return memberMapper.findById(id);
	}

	/** 회원 등록 */
	@Override
	public int createMember(MemberDTO member) {
		log.info("회원 등록, member={}", member);
		return memberMapper.insert(member);
	}

	/** 회원 수정 */
	@Override
	public int updateMember(MemberDTO member) {
		log.info("회원 수정, member={}", member);
		return memberMapper.update(member);
	}

	/** 회원 삭제 */
	@Override
	public int deleteMember(String id) {
		log.info("회원 삭제, id={}", id);
		return memberMapper.delete(id);
	}
}
