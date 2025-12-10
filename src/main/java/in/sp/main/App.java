package in.sp.main;


import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;

import in.sp.entities.User;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class App 
{
    public static void main( String[] args )
    {
    	User user1 = new User();
     	user1.setId(1);
    	user1.setName("Sailaja");
    	user1.setEmail("sailu@gmail.com");
    	user1.setPassword("sailu123");
    	user1.setGender("female");
    	user1.setCity("kadapa");
    	
    	
    	User user2 = new User();
    	user2.setId(2);
    	user2.setName("Nageswari");
    	user2.setEmail("nageshwari@gmail.com");
    	user2.setPassword("potti123");
    	user2.setGender("female");
    	user2.setCity("badvel YSR");
    	
        Configuration cfg = new Configuration();
        cfg.configure("/in/sp/config/hibernate.cfg.xml");
        
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
        //-----------insertion----------------
   //     try {
   //     session.save(user2);
   //     transaction.commit();
        
   //    System.out.println("USER DETAILS ADDED SUCESSFULLY.");
   //    }
   //    catch(Exception e) {
   //   	e.printStackTrace();
    //    	System.out.println("USER DETAILS NOT ADDED SUCESSFULLY.");
    //   }
    


	//---------------select operation---------
 	try {
 		session.get(User.class, 2L);
 		System.out.println(user2.getId());
 		System.out.println(user2.getName());
 		System.out.println(user2.getEmail());
 		System.out.println(user2.getPassword());
 		System.out.println(user2.getGender());
 		System.out.println(user2.getCity());
 		
 	}
 	catch(Exception e) {
 		e.printStackTrace();
 	}
}
}