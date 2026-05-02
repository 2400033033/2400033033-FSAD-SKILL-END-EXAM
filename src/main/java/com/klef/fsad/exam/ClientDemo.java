package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        
        Transport transport = new Transport();
        transport.setId(102);
        transport.setName("Internet Transport");
        transport.setDate("2026-05-02");
        transport.setStatus("Pending");

        session.save(transport);

        tx.commit();

        System.out.println("Transport record inserted successfully.");

        
        Transaction tx2 = session.beginTransaction();

        Query query = session.createQuery(
            "update Transport s set s.name = :newName, s.status = :newStatus where s.id = :sid"
        );

        query.setParameter("newName", "CAR");
        query.setParameter("newStatus", "Completed");
        query.setParameter("sid", 102);

        int result = query.executeUpdate();

        tx2.commit();

        System.out.println(result + " record updated successfully using HQL.");

        session.close();
        sf.close();
    }
}