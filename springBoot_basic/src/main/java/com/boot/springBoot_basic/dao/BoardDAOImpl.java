package com.boot.springBoot_basic.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.boot.springBoot_basic.dto.BoardCommentDTO;
import com.boot.springBoot_basic.dto.BoardDTO;

@Repository
public class BoardDAOImpl implements BoardDAO {
	
	@Autowired
	private SqlSession sqlSession;

	// 게시글 목록
	@Override
	public List<BoardDTO> boardList(Map<String, Object> map) {
		System.out.println("BoardDAOImpl - boardList()");
		
		// 1. List 생성
		// 데이터가 존재하면
		// 2. dto 생성
		// 3. dto에 1건의 rs 게시글 정보를 담는다. 
		// 4. list에 dto를 추가한다.
		// 5. list 리턴
		List<BoardDTO> list = sqlSession.selectList("com.boot.springBoot_basic.dao.BoardDAO.boardList", map);
		
		return list;
	}

	// 게시글 갯수 구하기
	@Override
	public int boardCnt() {
		System.out.println("BoardDAOImpl - boardCnt()");
		
		int total = sqlSession.selectOne("com.boot.springBoot_basic.dao.BoardDAO.boardCnt"); 
				
		return total;
	}

	// 조회수 증가
	@Override
	public void plusReadCnt(int num) {
		System.out.println("BoardDAOImpl - plusReadCnt()");
		
		sqlSession.update("com.boot.springBoot_basic.dao.BoardDAO.plusReadCnt", num);
	}

	// 게시글 상세 화면 처리
	@Override
	public BoardDTO getBoardDetail(int board_num) {
		System.out.println("BoardDAOImpl - getBoardDetail()");
		
		// 1. DTO 생성
		// 값이 존재하면
		// 2. dto의 setter에 결과를 담는다.
		// 3. dto의 1건의 rs 게시글 결과를 담는다.
		// 4. dto 리턴
		
		BoardDTO dto = sqlSession.selectOne("com.boot.springBoot_basic.dao.BoardDAO.getBoardDetail", board_num);
		return dto;
	}

	// 게시글 수정 삭제 버튼 클릭시 - 비밀번호 인증처리
	@Override
	public int password_chk(Map<String, Object> map) {
		System.out.println("BoardDAOImpl - password_chk()");

		int selectCnt = sqlSession.selectOne("com.boot.springBoot_basic.dao.BoardDAO.password_chk", map);
		
		return selectCnt;
	}

	// 게시글 수정 처리
	@Override
	public void updateBoard(BoardDTO dto) {
		System.out.println("BoardDAOImpl - updateBoard()");
		
		sqlSession.update("com.boot.springBoot_basic.dao.BoardDAO.updateBoard", dto);
	}

	// 게시글 삭제 처리
	@Override
	public void deleteBoard(int board_num) {
		System.out.println("BoardDAOImpl - deleteBoard()");
		
		sqlSession.update("com.boot.springBoot_basic.dao.BoardDAO.deleteBoard", board_num);
	}

	// 게시글 작성 처리
	@Override
	public int insertBoard(BoardDTO dto) {
		System.out.println("BoardDAOImpl - insertBoard()");

		int insertCnt = sqlSession.insert("com.boot.springBoot_basic.dao.BoardDAO.insertBoard", dto);
		
		return insertCnt;
	}
	
	// b_num 구하기
	@Override
	public int selectB_num(String writer) {
		System.out.println("BoardDAOImpl - password_chk()");
		
		int selectCnt = sqlSession.selectOne("com.boot.springBoot_basic.dao.BoardDAO.selectB_num", writer);
		return selectCnt;
	}

	// 댓글 작성 처리
	@Override
	public void insertComment(BoardCommentDTO dto) {
		System.out.println("BoardDAOImpl - insertComment()");
		
		sqlSession.insert("com.boot.springBoot_basic.dao.BoardDAO.insertComment", dto);
	}
	
	// 댓글 수 없데이트
	@Override
	public void updateComment(BoardCommentDTO dto) {
		System.out.println("BoardDAOImpl - updateComment()");

		sqlSession.update("com.boot.springBoot_basic.dao.BoardDAO.updateComment", dto);
	}

	// 댓글 목록
	@Override
	public List<BoardCommentDTO> commentList(int board_num) {
		System.out.println("BoardDAOImpl - commentList()");
		
		// 1. List 생성
		List<BoardCommentDTO> list = sqlSession.selectList("com.boot.springBoot_basic.dao.BoardDAO.commentList", board_num);
		// 데이터가 존재하면
		// 2. dto 생성
		// 3. dto에 1건의 rs 게시글 정보를 담는다.
		// 4. list에 dto를 추가한다.
		// 5. list 리턴
		return list;
	}
}
