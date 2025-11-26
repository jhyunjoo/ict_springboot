package com.boot.springBoot_basic.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.boot.springBoot_basic.service.ProductServiceImpl;

@Controller
public class ProductController {

	private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
	
	@Autowired
	private ProductServiceImpl service;
	
	// 실행 => main 클래스 우클릭 > Run As > Spring Boot App
	
	// localhost:8081/list => 상품 목록
	@RequestMapping("/list")
	public String productList(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => productList >>>");
		
		service.listAll(req, res, model);
		
		return "product/product_list";
	}
	
	// 상품 등록 화면
	@RequestMapping("/new")
	public String product_insertForm(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => product_insertForm >>>");
		
		return "product/product_insertForm";
	}
	
	// 상품 등록 처리
	@RequestMapping("/save")
	public String save(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => save >>>");
		
		service.insertProduct(req, res, model);
		
		return "redirect:/list";		// 1건이 마지막에 추가된 후 productList로 이동
	}
	
	// 상세 화면
	@RequestMapping("/edit")
	public String edit(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => edit >>>");
		
		service.selectProduct(req, res, model);
		
		return "product/product_updateForm";		// 1건이 마지막에 추가된 후 productList로 이동
	}
	
	// 상품 수정 처리
	@RequestMapping("/update")
	public String update(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => update >>>");
		
		service.updateProduct(req, res, model);
		
		return "redirect:/list";		// 수정된 1건이 마지막에 추가된 후 productList로 이동
	}
	
	// 상품 삭제 처리
	@RequestMapping("/delete")
	public String delete(HttpServletRequest req, HttpServletResponse res, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => delete >>>");
		
		service.deleteProduct(req, res, model);
		
		return "redirect:/list";		// 삭제 후 productList로 이동
	}
}
