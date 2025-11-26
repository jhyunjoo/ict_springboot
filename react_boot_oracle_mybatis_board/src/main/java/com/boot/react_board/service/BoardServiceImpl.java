package com.boot.react_board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;	// import 주의

import com.boot.react_board.dao.BoardMapper;
import com.boot.react_board.dto.BoardDTO;

@Service
public class BoardServiceImpl implements BoardService {
	
	@Autowired
	private BoardMapper boardMapper;

	// 게시글 목록
	@Transactional(readOnly=true)	// 서비스 함수가 종료될 때 commit할지 rollback할지 트랜잭션 관리하겠다. (readOnly=true : select일때만 사용)
	@Override
	public List<BoardDTO> boardList() {
		System.out.println("BoardServiceImpl - boardList()");
		return boardMapper.boardList();
	}

	// 게시글 등록
	@Transactional
	@Override
	public int saveBoard(BoardDTO dto) {
		System.out.println("BoardServiceImpl - saveBoard()");
		return boardMapper.insertBoard(dto);	// 마이바티스 I,U,D 리턴타입이 int(1: 성공, 0:실패)
	}

	// 게시글 상세
	@Transactional(readOnly=true)
	@Override
	public BoardDTO findById(int num) {
		System.out.println("BoardServiceImpl - findById()");
		return boardMapper.findByNum(num);
	}
	
	// 게시글 수정
	@Transactional
	@Override
	public int updateBoard(int num, BoardDTO dto) {
		System.out.println("BoardServiceImpl - updateBoard()");
		return boardMapper.updateBoard(dto);
	}

	// 게시글 삭제
	@Transactional
	@Override
	public String deleteBoard(int num) {
		System.out.println("BoardServiceImpl - deleteBoard()");
		boardMapper.deleteBoard(num);
		return "ok";
	}

}
