package com.dao;

import java.time.LocalDateTime;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;
import org.hibernate.SessionFactory ;
import com.entity.User;

import hibernate_Config.HibernateConfiguration;


public class UserDao {

	public boolean saveUser(User user) {
		SessionFactory factory = HibernateConfiguration.getSessionFactory();
        Session session = factory.openSession();
        session.save(user);
        session.beginTransaction().commit();
        return true;
	}

	public boolean isEmailExit(String email) {
		SessionFactory factory = HibernateConfiguration.getSessionFactory();
        Session session = factory.openSession();
        Criteria criteria = session.createCriteria(User.class);
        criteria.add(Restrictions.eq("email", email));
        User user = (User) criteria.uniqueResult();
        session.close();
        return user != null;
    
	}

	public User getUserByEmail(String email) {
	    SessionFactory factory = HibernateConfiguration.getSessionFactory();
	    Session session = factory.openSession();

	    Criteria criteria = session.createCriteria(User.class);
	    criteria.add(Restrictions.eq("email", email));
	    User user = (User) criteria.uniqueResult();

	    session.close();
	    return user;
	}

	public boolean updatePasswordByEmail(String email, String newEncryptedPassword) {
	    SessionFactory factory = HibernateConfiguration.getSessionFactory();
	    Session session = factory.openSession();

	    try {
	        session.beginTransaction();
	        Criteria criteria = session.createCriteria(User.class);
	        criteria.add(Restrictions.eq("email", email));
	        User user = (User) criteria.uniqueResult();

	        if (user != null) {
	            user.setPassword(newEncryptedPassword);
	            user.setDateOfModification(LocalDateTime.now());
	            session.update(user);
	            session.getTransaction().commit();
	            return true;
	        } else {
	            return false;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    } finally {
	        session.close();
	    }
	}

}
