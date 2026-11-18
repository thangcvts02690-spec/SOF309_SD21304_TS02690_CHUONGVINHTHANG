package com.tartsaigon.dao;

import com.tartsaigon.model.GioHang;
import com.tartsaigon.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class GioHangDAO {

    public GioHang getByKhachHang(int maKhachHang) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<GioHang> query = session.createQuery(
                "FROM GioHang WHERE khachHang.maKhachHang = :maKH", GioHang.class);
            query.setParameter("maKH", maKhachHang);
            return query.uniqueResult();
        }
    }

    public GioHang getById(int maGioHang) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(GioHang.class, maGioHang);
        }
    }

    public void save(GioHang gh) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(gh);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(int maGioHang) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            GioHang gh = session.get(GioHang.class, maGioHang);
            if (gh != null) session.remove(gh);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
