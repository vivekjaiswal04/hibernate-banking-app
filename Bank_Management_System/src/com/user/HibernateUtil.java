package com.user;

import java.util.HashMap;
import java.util.Map;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Environment;

import com.model.Account;



public class HibernateUtil {
	private static SessionFactory sf;
	private static StandardServiceRegistry registry;
	public static SessionFactory getSessionFactory()
	{
		try {
			if(sf==null)
			{
				
				Map<String, Object> map=new HashMap<>();
				

				map.put(Environment.JAKARTA_JDBC_DRIVER, "com.mysql.cj.jdbc.Driver");
				map.put(Environment.JAKARTA_JDBC_URL, "jdbc:mysql://localhost:3306/Bank");
				map.put(Environment.JAKARTA_JDBC_USER, "root");
				map.put(Environment.JAKARTA_JDBC_PASSWORD, "root");

				map.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");
				map.put(Environment.HBM2DDL_AUTO, "update");
				map.put(Environment.SHOW_SQL,"true");

				map.put(Environment.USE_SECOND_LEVEL_CACHE,"true");

				map.put(Environment.CACHE_REGION_FACTORY,"org.hibernate.cache.jcache.JCacheRegionFactory");
				map.put("hibernate.javax.cache.provider","org.ehcache.jsr107.EhcacheCachingProvider");
				

				registry=new StandardServiceRegistryBuilder().applySettings(map).build();

				MetadataSources mds=new MetadataSources(registry);
				mds.addAnnotatedClass(Account.class);

				Metadata md  =  mds.getMetadataBuilder().build();

				sf=md.getSessionFactoryBuilder().build();
			}
		}
			catch (Exception e) {
				e.printStackTrace();
			}
		
		return sf;
	}

}
