package com.skill3.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;

public class HQLExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert Products
        session.save(new Product("Laptop","Electronics",75000,5));
        session.save(new Product("Phone","Electronics",25000,10));
        session.save(new Product("Shoes","Fashion",3000,15));
        session.save(new Product("Watch","Accessories",5000,8));
        session.save(new Product("Bag","Fashion",2000,12));
        session.save(new Product("Tablet","Electronics",30000,4));

        tx.commit();

        // Sorting by price ASC
        Query<Product> q1 = session.createQuery("from Product order by price asc",Product.class);
        List<Product> list1 = q1.list();

        System.out.println("Price Ascending:");
        list1.forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

        // Sorting by price DESC
        Query<Product> q2 = session.createQuery("from Product order by price desc",Product.class);
        List<Product> list2 = q2.list();

        System.out.println("Price Descending:");
        list2.forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

        // Sort by quantity
        Query<Product> q3 = session.createQuery("from Product order by quantity desc",Product.class);
        List<Product> list3 = q3.list();

        System.out.println("Quantity Highest:");
        list3.forEach(p->System.out.println(p.getName()+" "+p.getQuantity()));

        // Pagination First 3
        Query<Product> q4 = session.createQuery("from Product",Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);

        System.out.println("First 3 Products:");
        q4.list().forEach(p->System.out.println(p.getName()));

        // Pagination Next 3
        Query<Product> q5 = session.createQuery("from Product",Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);

        System.out.println("Next 3 Products:");
        q5.list().forEach(p->System.out.println(p.getName()));

        // Count total products
        Query<Long> q6 = session.createQuery("select count(*) from Product",Long.class);
        System.out.println("Total Products: "+q6.uniqueResult());

        // Count quantity >0
        Query<Long> q7 = session.createQuery("select count(*) from Product where quantity>0",Long.class);
        System.out.println("Products with quantity>0: "+q7.uniqueResult());

        // Min and Max price
        Query<Object[]> q8 = session.createQuery("select min(price),max(price) from Product",Object[].class);
        Object[] result = q8.uniqueResult();

        System.out.println("Min Price: "+result[0]);
        System.out.println("Max Price: "+result[1]);

        // Price range
        Query<Product> q9 = session.createQuery("from Product where price between 2000 and 30000",Product.class);
        q9.list().forEach(p->System.out.println("Price Range Product: "+p.getName()));

        // LIKE query
        Query<Product> q10 = session.createQuery("from Product where name like 'L%'",Product.class);
        q10.list().forEach(p->System.out.println("Starts with L: "+p.getName()));

        session.close();

    }
}