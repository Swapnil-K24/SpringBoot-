package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Jobs;

@Repository
public interface JobsDao extends JpaRepository<Jobs, Integer>{

}
