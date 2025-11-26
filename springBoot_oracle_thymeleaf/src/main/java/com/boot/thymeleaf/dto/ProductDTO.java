package com.boot.thymeleaf.dto;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

// JSP가 추가되어야 @Entity, @Table import 가능

@Data					// getter setter 역할
@AllArgsConstructor		// 매개변수 생성자 역할
@NoArgsConstructor		// 디폴트 생성자 역할
@ToString				// ToStirng 역할
@Builder				// 매개변수 생성자에 순서없이 값을 입력해서 세팅해도 마지막에 build()를 통해 빌더를 작동, 같은 타입의 다른변수의 값을 서로 바꿔넣는 것을 방지한다.
@Entity					// ORM(table의 컬럼과 Object의 멤버변수를 매핑)
@Table(name="mvc_product_tbl")
public class ProductDTO {

	@SequenceGenerator(schema="springboot_ict05", name="PRODUCT_ID_SEQ", sequenceName="PRODUCT_ID_SEQ", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="PRODUCT_ID_SEQ")
	@Id		// PK
	private int id;
	private String name;
	private String brand;
	private String madein;
	private int price;
	
}

// 1) 시퀀스를 먼저 생성(부트에서 Product INSERT시 id 자동증가) 후 ProductDTO에서 전략추가
//CREATE SEQUENCE PRODUCT_ID_SEQ 		-- 시퀀스 명은 ProductDTO @SequenceGenerate에서 선언한 sequenceName과 일치
//START WITH 1 NOCACHE ORDER;
// 2) PRODUCTDTO에서 전략추가
// 3) 기존 데이터 삭제(unique 에러 방지) => DELETE FROM mvc_product_tbl;
//	  시퀀스 삭제 => DROP SEQUENCE PRODUCT_ID_SEQ;