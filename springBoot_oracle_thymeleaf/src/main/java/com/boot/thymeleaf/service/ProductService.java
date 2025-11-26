package com.boot.thymeleaf.service;

import java.util.List;

import com.boot.thymeleaf.dto.ProductDTO;

public interface ProductService {

	// list
	public List<ProductDTO> listAll();
	
	// insert, update
	public void save(ProductDTO dto);
	
	// 1건 select(상세화면)
	public ProductDTO selectProduct(int id);
	
	// delete
	public void deleteProudct(int id);
	
}
