package com.sai.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.sai.entity.Product;
import com.sai.util.HibernateUtil;

public class MainTest {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // ========================
        // 1️⃣ Pagination (First 3 Records)
        // ========================
        Query<Product> pageQuery = session.createQuery("FROM Product", Product.class);
        pageQuery.setFirstResult(0);
        pageQuery.setMaxResults(3);

        List<Product> pageList = pageQuery.list();

        System.out.println("=== First 3 Products (Pagination) ===");
        for (Product p : pageList) {
            System.out.println(p);
        }

        // ========================
        // 2️⃣ Count Total Products
        // ========================
        Long count = session.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class)
                .uniqueResult();

        System.out.println("\nTotal Products: " + count);

        // ========================
        // 3️⃣ Min and Max Price
        // ========================
        Object result = session.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p")
                .uniqueResult();

        Object[] minMax = (Object[]) result;

        System.out.println("\nMinimum Price: " + minMax[0]);
        System.out.println("Maximum Price: " + minMax[1]);


        System.out.println("\nMinimum Price: " + minMax[0]);
        System.out.println("Maximum Price: " + minMax[1]);

        // ========================
        // 4️⃣ GROUP BY Description
        // ========================
        List<Object[]> groupList = session.createQuery(
                "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description")
                .list();

        System.out.println("\n=== Products Grouped by Category ===");
        for (Object[] row : groupList) {
            System.out.println(row[0] + " : " + row[1]);
        }

        // ========================
        // 5️⃣ Price Range Filter
        // ========================
        List<Product> rangeList = session.createQuery(
                "FROM Product p WHERE p.price BETWEEN :min AND :max", Product.class)
                .setParameter("min", 20.0)
                .setParameter("max", 100.0)
                .list();

        System.out.println("\n=== Products Between 20 and 100 ===");
        for (Product p : rangeList) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

        // ========================
        // 6️⃣ LIKE Query
        // ========================
        List<Product> likeList = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern", Product.class)
                .setParameter("pattern", "D%")
                .list();

        System.out.println("\n=== Products Starting With D ===");
        for (Product p : likeList) {
            System.out.println(p.getName());
        }

        session.close();
        factory.close();
    }
}
