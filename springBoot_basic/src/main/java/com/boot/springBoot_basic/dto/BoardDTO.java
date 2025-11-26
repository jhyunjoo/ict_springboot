package com.boot.springBoot_basic.dto;

import java.sql.Date;	// 주의

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data			// getter setter 역할
@AllArgsConstructor		// 매개변수 생성자 역할
@NoArgsConstructor		// 디폴트 생성자 역할
@ToString				// ToStirng 역할
@Builder				// 매개변수 생성자에 순서없이 값을 입력해서 세팅해도 마지막에 build()를 통해 빌더를 작동, 같은 타입의 다른변수의 값을 서로 바꿔넣는 것을 방지한다.
@Entity			// ORM(table의 컬럼과 Object의 멤버변수를 매핑)
@Table(name="mvc_board_tbl")
public class BoardDTO {

	@Id			// PK
	private int b_num;				// 글번호
	private String b_title;			// 글제목
	private String b_content;		// 글내용
	private String b_writer;		// 작성자
	private String b_password;		// 수정,삭제용 비밀번호
	private int b_read_cnt;			// 조회수
	private Date b_reg_date;			// 작성일
	private int b_comment_count;	// 댓글갯수
	
}
