package com.boot.springBoot_basic.service;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.boot.springBoot_basic.dao.ProductDAO;
import com.boot.springBoot_basic.dto.ProductDTO;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductDAO dao;

	// list
	@Override
	public void listAll(HttpServletRequest request, HttpServletResponse response, Model model)
			throws ServletException, IOException {
		System.out.println("서비스 - listAll()");
		
		List<ProductDTO> list = dao.productList();
		
		model.addAttribute("list", list);
	}

	// insert
	@Override
	public void insertProduct(HttpServletRequest request, HttpServletResponse response, Model model)
			throws ServletException, IOException {
		System.out.println("서비스 - insertProduct()");
		
		// 화면으로부터 입력받은 값을 받아서 dto에 담는다.
		ProductDTO dto = new ProductDTO();
		dto.setName(request.getParameter("name"));
		dto.setBrand(request.getParameter("brand"));
		dto.setMadein(request.getParameter("madein"));
		dto.setPrice(Integer.parseInt(request.getParameter("price")));
		
		int insertCnt = dao.insertProduct(dto);
	}

	// update
	@Override
	public void updateProduct(HttpServletRequest request, HttpServletResponse response, Model model)
			throws ServletException, IOException {
		System.out.println("서비스 - updateProduct()");
		
		ProductDTO dto = new ProductDTO();
		dto.setId(Integer.parseInt(request.getParameter("id")));
		dto.setName(request.getParameter("name"));
		dto.setBrand(request.getParameter("brand"));
		dto.setMadein(request.getParameter("madein"));
		dto.setPrice(Integer.parseInt(request.getParameter("price")));
		
		int updateCnt = dao.updateProduct(dto);
		
	}

	// delete
	@Override
	public void deleteProduct(HttpServletRequest request, HttpServletResponse response, Model model)
			throws ServletException, IOException {
		System.out.println("서비스 - deleteProduct()");
		
		int id = Integer.parseInt(request.getParameter("id"));
		
		dao.deleteProduct(id);
	}

	// 1건 select - 상세하면
	@Override
	public void selectProduct(HttpServletRequest request, HttpServletResponse response, Model model)
			throws ServletException, IOException {
		System.out.println("서비스 - selectProduct()");
		
		// get 방식의 url에서 id를 받아온다.
		int id = Integer.parseInt(request.getParameter("id"));
		
		ProductDTO dto = dao.findById(id);
		
		model.addAttribute("dto", dto);
	}

}
