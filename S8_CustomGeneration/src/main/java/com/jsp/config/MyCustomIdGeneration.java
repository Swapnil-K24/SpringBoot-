package com.jsp.config;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyCustomIdGeneration implements IdentifierGenerator{

	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {
		
		String prefix = "IBM";
		
		try {
			Connection con = session.getJdbcConnectionAccess().obtainConnection();
			
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("select nextval('emp_id_seq')");
			
			while(rs.next()) {
				long suffix = rs.getLong(1);
				return prefix+suffix;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}

}

