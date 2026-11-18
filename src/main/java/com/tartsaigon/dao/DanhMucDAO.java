package com.tartsaigon.dao;

import com.tartsaigon.model.DanhMuc;
import com.tartsaigon.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DanhMucDAO {

    public List<DanhMuc> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM DanhMuc", DanhMuc.class).list();
        }
    }

    public DanhMuc getById(int maDanhMuc) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(DanhMuc.class, maDanhMuc);
        }
    }

    public void save(DanhMuc dm) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(dm);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(DanhMuc dm) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(dm);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(int maDanhMuc) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            DanhMuc dm = session.get(DanhMuc.class, maDanhMuc);
            if (dm != null) session.remove(dm);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
