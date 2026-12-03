package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Fruit;

@Repository
public interface FruitDao extends JpaRepository<Fruit, String>{

}
