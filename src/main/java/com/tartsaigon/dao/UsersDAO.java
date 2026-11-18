package com.tartsaigon.dao;

import com.tartsaigon.model.Users;
import com.tartsaigon.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class UsersDAO {

    public List<Users> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Users", Users.class).list();
        }
    }

    public Users getById(int maUser) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Users.class, maUser);
        }
    }

    public Users findByUsername(String tenDangNhap) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Users> query = session.createQuery(
                "FROM Users WHERE tenDangNhap = :username", Users.class);
            query.setParameter("username", tenDangNhap);
            return query.uniqueResult();
        }
    }

    public Users login(String tenDangNhap, String matKhau) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Users> query = session.createQuery(
                "FROM Users WHERE tenDangNhap = :username AND matKhau = :password", Users.class);
            query.setParameter("username", tenDangNhap);
            query.setParameter("password", matKhau);
            return query.uniqueResult();
        }
    }

    public void save(Users user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(Users user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(int maUser) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Users user = session.get(Users.class, maUser);
            if (user != null) session.remove(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
