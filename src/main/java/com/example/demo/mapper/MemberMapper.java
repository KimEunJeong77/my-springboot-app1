package com.example.demo.mapper;

import com.example.demo.dto.MemberDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberMapper {
	List<MemberDTO> findAll();                  // 회원 목록 조회
	MemberDTO findById(String id);             // 회원 상세 조회
	int insert(MemberDTO member);              // 회원 등록
	int updateMember(MemberDTO member);        // 회원 수정
	int deleteMember(String id);               // 회원 삭제
}
