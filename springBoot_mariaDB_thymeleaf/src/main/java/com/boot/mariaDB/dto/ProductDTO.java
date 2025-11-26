package com.boot.mariaDB.dto;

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

	// PK(id)를 AUTO_INCREMENT 즉 postgreSQL, MariaDB 에서 SERIAL로 생성한 경우이며, 생략시 키 중복 오류
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Id		// PK
	private int id;
	private String name;
	private String brand;
	private String madein;
	private int price;
	
}
