package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        
        SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        
        int insertedId = insertRecord(sessionFactory);
        
        
        if (insertedId != -1) {
            deleteRecord(sessionFactory, insertedId);
        }
        
        sessionFactory.close();
    }
    
    public static int insertRecord(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        int generatedId = -1;
        
        try {
            Inventory item = new Inventory();
            item.setName("Laptop");
            item.setDescription("Dell XPS 15");
            item.setDate(new Date());
            item.setStatus("Available");
            
            session.persist(item);
            
            transaction.commit();
            generatedId = item.getId();
            System.out.println("Record inserted successfully with ID: " + generatedId);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
        
        return generatedId;
    }
    
    public static void deleteRecord(SessionFactory sessionFactory, int id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
        try {
            Inventory item = session.get(Inventory.class, id);
            if (item != null) {
                session.remove(item);
                transaction.commit();
                System.out.println("Record with ID " + id + " deleted successfully.");
            } else {
                System.out.println("Record with ID " + id + " not found.");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
