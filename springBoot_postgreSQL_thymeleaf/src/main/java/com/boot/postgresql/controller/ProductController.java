package com.boot.postgresql.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.boot.postgresql.dto.ProductDTO;
import com.boot.postgresql.service.ProductServiceImpl;

@Controller
public class ProductController {

	private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
	
	@Autowired
	private ProductServiceImpl service;
	
	// 실행 => main 클래스 우클릭 > Run As > Spring Boot App
	
	// localhost:8081/list => 상품 목록
	@RequestMapping("/")
	public String productList(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => productList >>>");
		
		List<ProductDTO> list = service.listAll();
		
		model.addAttribute("list", list);
		
		return "index";		// 타임리프 템플릿 => templates/index.html
	}
	
	// 상품 등록 화면
	@RequestMapping("/new")
	public String product_insertForm(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => product_insertForm >>>");
		
		return "product_insertForm";
	}
	
	// 상품 등록 처리
	@RequestMapping("/save")
	public String save(@ModelAttribute("dto") ProductDTO dto)
		throws ServletException, IOException{
		logger.info("<<< url => save >>>");
		
		service.save(dto);		// 참조변수
		
		return "redirect:/";		// 1건이 마지막에 추가된 후 productList로 이동
	}
	
	// 상세 화면
	@RequestMapping("/edit/{id}")		// "@{'/edit/' + ${dto.id}}"
	public String updateProductForm(@PathVariable(name="id") int id, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => edit >>>");
		
		ProductDTO dto = service.selectProduct(id);
		
		model.addAttribute("dto", dto);
		
		return "product_updateForm";
	}
	
	// 상품 삭제 처리
	@RequestMapping("/delete/{id}")		// "@{'/delete/' + ${dto.id}}"
	public String deleteProductForm(@PathVariable(name="id") int id)
		throws ServletException, IOException{
		logger.info("<<< url => delete >>>");
		
		service.deleteProudct(id);
		
		return "redirect:/";		// 삭제 후 productList로 이동
	}
}
