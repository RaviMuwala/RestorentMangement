package com.infobeans.First;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        StandardServiceRegistry registry=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionfactory=new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session=sessionfactory.openSession();
        Transaction tx=session.beginTransaction();
        Employee e=new Employee(112,"rashi","Indore");
        session.persist(e);
        tx.commit(); 
//        session.close();
//        sessionfactory.close();  //isko close kiya to nahi chaleg iske baad ka code
        
//        session=sessionfactory.openSession();
        Employee obj=session.get(Employee.class, 104);
        System.out.println("Aa gaya data");
        System.out.println(obj);
        //session.close();
//        sessionfactory.close();  
        
//        session=sessionfactory.openSession();
        Transaction tr=session.beginTransaction();
        Employee obj2=session.get(Employee.class, 110);
        if(obj2!=null) {
        	
        	session.remove(obj2);
        	System.out.println("Data removed");
        	
        }
        else {
        	System.out.println("Data not found");
        }
        tr.commit();
        
        Transaction tu=session.beginTransaction();
        Employee e1=session.get(Employee.class, 104);
        if(e!=null) {
        	e1.setAddress("dehli");
        	session.merge(e1);
        }
        else {
        	System.out.println("Data not Found");
        }
        tu.commit();
        
        
       
        
        
        
        session.close();
        sessionfactory.close();
        
        
        System.out.println("done ho gya");
        
        
    
    
    }
}