package com.boot.react_jpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;	// import 주의

import com.boot.react_jpa.dto.BoardDTO;
import com.boot.react_jpa.repository.BoardRepository;

@Service
public class BoardServiceImpl implements BoardService {
	
	@Autowired
	private BoardRepository boardRepository;

	// 게시글 목록
	@Transactional(readOnly=true)	// 서비스 함수가 종료될 때 commit할지 rollback할지 트랜잭션 관리하겠다. (readOnly=true : select일때만 사용)
	@Override
	public List<BoardDTO> boardList() {
		System.out.println("BoardServiceImpl - boardList()");
		return boardRepository.findAll();
	}

	// 게시글 등록
	@Transactional
	@Override
	public BoardDTO saveBoard(BoardDTO dto) {
		System.out.println("BoardServiceImpl - saveBoard()");
		return boardRepository.save(dto);	// 마이바티스 I,U,D 리턴타입이 int(1: 성공, 0:실패)
	}

	// 게시글 상세
	@Transactional(readOnly=true)
	@Override
	public BoardDTO findById(int num) {
		System.out.println("BoardServiceImpl - findById()");
		return boardRepository.findById(num)
				.orElseThrow(() -> new IllegalArgumentException("게시글 번호를 확인해주세요.!!"));	// -> 람다식
		// 부모쪽으로 예외처리
	}
	
	// 게시글 수정
	@Transactional
	@Override
	public BoardDTO updateBoard(int num, BoardDTO dto) {
		System.out.println("BoardServiceImpl - updateBoard()");
		BoardDTO board = boardRepository.findById(num)
							.orElseThrow(() -> new IllegalArgumentException("게시글 번호를 확인해주세요.!!"));
		board.setB_title(dto.getB_title());
		board.setB_content(dto.getB_content());
		board.setB_password(dto.getB_password());
		board.setB_writer(dto.getB_writer());
		
		return board;
	}

	// 게시글 삭제
	@Transactional
	@Override
	public String deleteBoard(int num) {
		System.out.println("BoardServiceImpl - deleteBoard()");
		boardRepository.deleteById(num);
		return "ok";
	}

}
