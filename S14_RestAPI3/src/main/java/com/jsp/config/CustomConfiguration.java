package com.jsp.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomConfiguration implements IdentifierGenerator{

	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {
		String pre = "org";
		try {
			Connection con = session.getJdbcConnectionAccess().obtainConnection();
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("select nextval('organization_id')");
			while(rs.next()) {
				long suf = rs.getLong(1);
				return pre+suf;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
}
