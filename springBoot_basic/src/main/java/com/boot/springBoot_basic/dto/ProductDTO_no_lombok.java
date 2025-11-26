package com.boot.springBoot_basic.dto;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

// JSP가 추가되어야 @Entity, @Table import 가능

@Entity			// ORM(table의 컬럼과 Object의 멤버변수를 매핑)
@Table(name="mvc_product_tbl")
public class ProductDTO_no_lombok {

	private int id;
	private String name;
	private String brand;
	private String madein;
	private int price;
	
	public ProductDTO_no_lombok() {
		super();
	}
	
	public ProductDTO_no_lombok(int id, String name, String brand, String madein, int price) {
		super();
		this.id = id;
		this.name = name;
		this.brand = brand;
		this.madein = madein;
		this.price = price;
	}
	
	@Id		// PK
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getMadein() {
		return madein;
	}
	public void setMadein(String madein) {
		this.madein = madein;
	}
	
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
}
