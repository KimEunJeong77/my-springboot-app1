package com.example.demo.mapper;

import com.example.demo.dto.MemberDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberMapper {
	List<MemberDTO> findAll();
	MemberDTO findById(String id);
	int insert(MemberDTO member);
	int update(MemberDTO member);
	int delete(String id);
}
