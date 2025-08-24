package com.jlcindia.hibernate;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

	static SessionFactory sessionfactory;
	
	static {
		try {
		
		Configuration cfg = new Configuration();
		
		Properties props = new Properties();
		props.put(Environment.DRIVER, "com.mysql.jdbc.Driver");
		props.put(Environment.URL, "jdbc:mysql://localhost:3306/myjlcdb");
		props.put(Environment.USER, "root");
		props.put(Environment.PASS, "Mysql@7683");
		props.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");
		props.put(Environment.SHOW_SQL, "true");
		props.put(Environment.CURRENT_SESSION_CONTEXT_CLASS,"thread");
		props.put(Environment.HBM2DDL_AUTO, "update");
		
		cfg.setProperties(props);
		
		cfg.addAnnotatedClass(Customer.class);
		cfg.addAnnotatedClass(SilverCustomer.class);
		cfg.addAnnotatedClass(GoldCustomer.class);
		cfg.addAnnotatedClass(ShippingAddress.class);
		cfg.addAnnotatedClass(CreditCard.class);
		cfg.addAnnotatedClass(Order.class);
		cfg.addAnnotatedClass(OrderItem.class);
		cfg.addAnnotatedClass(Book.class);
		cfg.addAnnotatedClass(Author.class);
		
		
			StandardServiceRegistryBuilder ssrbuilder=new StandardServiceRegistryBuilder();
			ServiceRegistry serviceReg=ssrbuilder.applySettings(cfg.getProperties()).build();
			
			sessionfactory = cfg.buildSessionFactory(serviceReg);
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	public static SessionFactory getsessionFactory() {
		return sessionfactory;
	}
}
