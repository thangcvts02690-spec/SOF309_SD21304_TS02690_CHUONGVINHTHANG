package com.tartsaigon.dao;

import com.tartsaigon.model.SanPham;
import com.tartsaigon.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class SanPhamDAO {

    public List<SanPham> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM SanPham", SanPham.class).list();
        }
    }

    public SanPham getById(int maSanPham) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(SanPham.class, maSanPham);
        }
    }

    public List<SanPham> getByDanhMuc(int maDanhMuc) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<SanPham> query = session.createQuery(
                "FROM SanPham WHERE danhMuc.maDanhMuc = :maDanhMuc", SanPham.class);
            query.setParameter("maDanhMuc", maDanhMuc);
            return query.list();
        }
    }

    public List<SanPham> search(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<SanPham> query = session.createQuery(
                "FROM SanPham WHERE tenSanPham LIKE :kw OR moTa LIKE :kw", SanPham.class);
            query.setParameter("kw", "%" + keyword + "%");
            return query.list();
        }
    }

    public void save(SanPham sp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(sp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(SanPham sp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(sp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(int maSanPham) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            SanPham sp = session.get(SanPham.class, maSanPham);
            if (sp != null) session.remove(sp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
