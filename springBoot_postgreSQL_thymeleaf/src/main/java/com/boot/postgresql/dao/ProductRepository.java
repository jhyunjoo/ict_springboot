package com.boot.postgresql.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boot.postgresql.dto.ProductDTO;

// pom.xml에 Jpa 추가하고, Jpa를 반드시 extends 한다.
// JpaRepository<DTO type, id type(클래스형)>
public interface ProductRepository extends JpaRepository<ProductDTO, Integer>{

	
}
