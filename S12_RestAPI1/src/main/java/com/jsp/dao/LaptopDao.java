package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Laptop;


@Repository
public interface LaptopDao extends JpaRepository<Laptop, String>{

}
