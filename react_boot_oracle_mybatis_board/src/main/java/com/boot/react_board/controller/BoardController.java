package com.boot.react_board.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boot.react_board.dto.BoardDTO;
import com.boot.react_board.service.BoardServiceImpl;

/*
 * 컨트롤러에 @CrossOrigin을 붙여주면 컨트롤러 진입 직전에 동작한다.
 * 외부에서 자바스크립트 요청이 오는 것을 허용한다. F5해서 콘솔 다시 확인
 */

@RestController
@RequestMapping("/api")
@CrossOrigin
public class BoardController {
	
	@Autowired
	private BoardServiceImpl service;
	
	// localhost:8081/api/list
//	@GetMapping("/list")
//	public String test() {
//		
//		return "실행성공";
//	}
	
	// 게시판 목록 => GetMapping => http://localhost:8081/api/boardList 
	@GetMapping("/boardList")
	public ResponseEntity<?>  findAll() {
		System.out.println("<<< boardList >>>");
		
		return new ResponseEntity<>(service.boardList(), HttpStatus.OK);		// 200 상태값 리턴
	}
	
	// 게시글 등록 PostMapping => http://localhost:8081/api/board
	@PostMapping("/board")
	public ResponseEntity<?> save(@RequestBody BoardDTO board) {
		System.out.println("<<< save >>>");
		
		return new ResponseEntity<>(service.saveBoard(board), HttpStatus.CREATED);	// 201 상태값 리턴
	}
	
	// 게시글 상세 GetMapping => http://localhost:8081/api/board/{b_num}
	@GetMapping("/board/{b_num}")
	public ResponseEntity<?> findById(@PathVariable int b_num) {
		System.out.println("<<< findById >>>");
		
		return new ResponseEntity<>(service.findById(b_num), HttpStatus.OK);	// 200
	}
	
	// 게시글 수정 PutMapping => http://localhost:8081/api/board/{b_num}
	@PutMapping("/board/{b_num}")
	public ResponseEntity<?> updateBoard(@PathVariable int b_num, @RequestBody BoardDTO board) {
		System.out.println("<<< updateBoard >>>");
		
		return new ResponseEntity<>(service.updateBoard(b_num, board), HttpStatus.OK);	// 200
	}
	
	// 게시글 삭제 DeleteMapping => http://localhost:8081/api/board/{b_num}
	@DeleteMapping("/board/{b_num}")
	public ResponseEntity<?> deleteBoard(@PathVariable int b_num) {
		System.out.println("<<< deleteBoard >>>");
		
		return new ResponseEntity<>(service.deleteBoard(b_num), HttpStatus.OK);	// 200
	}

}
