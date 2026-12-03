package com.jsp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.dao.OrganizationDao;
import com.jsp.entity.Organization;

@Service
public class OrgService {
	@Autowired
	OrganizationDao dao;
	
	public Organization save(Organization o) {
		Organization s = dao.save(o);
		return s;
	}
	
	public List<Organization> saveAll(List<Organization> o) {
		List<Organization> l = dao.saveAll(o);
		return l;
	}
	
	public Organization read(String id) {
		Optional<Organization> op = dao.findById(id);
		if(op.isPresent()) {
			return op.get();
		}
		return null;
	}

	public List<Organization> readall() {
		List<Organization> all = dao.findAll();
		return all;
	}

	public Organization update(Organization o, String id) {
		Optional<Organization> op = dao.findById(id);
		if(op.isPresent()) {
			Organization org = op.get();
			org.setName(o.getName());
			org.setIndustry(o.getIndustry());
			org.setEstYear(o.getEstYear());
			org.setEmpCount(o.getEmpCount());
			
			dao.save(org);
			return org;
		}
		return null;
	}
	
	public Organization delete(Organization o, String id) {
		Optional<Organization> op = dao.findById(id);
		if(op.isPresent()) {
			dao.deleteById(id);
		}
		return op.get();
	}
	
	public void deleteAll() {
		dao.deleteAll();
	}
}



