package com.boot.springBoot_basic.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.boot.springBoot_basic.dto.ProductDTO;

@Repository
public class ProductDAOImpl implements ProductDAO{
	
	@Autowired
	private SqlSession sqlSession;

	@Override
	public List<ProductDTO> productList() {
		System.out.println("ProductDAOImpl - productList()");
		
		List<ProductDTO> list = sqlSession.selectList("com.boot.springBoot_basic.dao.ProductDAO.productList");

		return list;
	}

	@Override
	public int insertProduct(ProductDTO dto) {
		System.out.println("ProductDAOImpl - insertProduct()");
		
		int insertCnt = sqlSession.insert("com.boot.springBoot_basic.dao.ProductDAO.insertProduct", dto);
		
		return insertCnt;
	}

	@Override
	public int updateProduct(ProductDTO dto) {
		System.out.println("ProductDAOImpl - updateProduct()");
		
		int updateCnt = sqlSession.update("com.boot.springBoot_basic.dao.ProductDAO.updateProduct", dto);
		
		return updateCnt;
	}

	@Override
	public int deleteProduct(int id) {
		System.out.println("ProductDAOImpl - deleteProduct()");
		
		int deleteCnt = sqlSession.delete("com.boot.springBoot_basic.dao.ProductDAO.deleteProduct", id);
		
		return deleteCnt;
	}

	@Override
	public ProductDTO findById(int id) {
		System.out.println("ProductDAOImpl - findById()");
		
		ProductDTO dto = sqlSession.selectOne("com.boot.springBoot_basic.dao.ProductDAO.findById", id);
		
		return dto;
	}

}
