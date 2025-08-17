package hibernate_Config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.User;


public class HibernateConfiguration {
	public static final SessionFactory getSessionFactory(){
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(User.class);
		SessionFactory factory = cfg.buildSessionFactory();
		return factory;	
		}

}
