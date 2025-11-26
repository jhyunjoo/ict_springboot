package com.boot.postgresql.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.postgresql.dao.ProductRepository;
import com.boot.postgresql.dto.ProductDTO;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository dao;

	// list
	@Override
	public List<ProductDTO> listAll() {
		System.out.println("서비스 - listAll()");
		
		return dao.findAll();
	}

	// insert, update
	@Override
	public void save(ProductDTO dto) {
		System.out.println("서비스 - save()");
		
		dao.save(dto);
	}

	// 1건 select(상세화면)
	@Override
	public ProductDTO selectProduct(int id) {
		System.out.println("서비스 - selectProduct()");
		
		return dao.findById(id).get();
	}

	// delete
	@Override
	public void deleteProudct(int id) {
		System.out.println("서비스 - deleteProudct()");
		
		dao.deleteById(id);
	}

}
