package com.boot.springBoot_basic.dao;

import java.util.List;

import com.boot.springBoot_basic.dto.ProductDTO;

public interface ProductDAO {

	public List<ProductDTO> productList();
	
	public int insertProduct(ProductDTO dto);
	
	public int updateProduct(ProductDTO dto);
	
	public int deleteProduct(int id);
	
	public ProductDTO findById(int id);
}
