package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Organization;

@Repository
public interface OrganizationDao extends JpaRepository<Organization, String>{

}
