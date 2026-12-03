package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Hospital;

@Repository
public interface HospitalDao extends JpaRepository<Hospital, String>{

}
