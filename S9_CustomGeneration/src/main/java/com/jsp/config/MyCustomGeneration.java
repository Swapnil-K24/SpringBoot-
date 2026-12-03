package com.jsp.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyCustomGeneration implements IdentifierGenerator{

	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {

		String pre = "TCS";
		
		try {
			Connection con = session.getJdbcConnectionAccess().obtainConnection();
			
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("select nextval('tcs_emp_seq')");
			
			while(rs.next()) {
				long suff = rs.getLong(1);
				return pre+suff;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

}
