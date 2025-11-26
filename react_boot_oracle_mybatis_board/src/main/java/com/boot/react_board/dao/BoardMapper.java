package com.boot.react_board.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.boot.react_board.dto.BoardDTO;

@Mapper
@Repository
public interface BoardMapper {
	
	public List<BoardDTO> boardList();	// 게시글 목록

	public int insertBoard(BoardDTO dto);	// 게시글 등록
	
	public BoardDTO findByNum(int b_num);	// 게시글 1건 조회
	
	public int updateBoard(BoardDTO dto);	// 게시글 수정
	
	public int deleteBoard(int b_num);		// 게시글 삭제
	
}
