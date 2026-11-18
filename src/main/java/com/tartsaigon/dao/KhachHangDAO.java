package com.tartsaigon.dao;

import com.tartsaigon.model.KhachHang;
import com.tartsaigon.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class KhachHangDAO {

    public List<KhachHang> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM KhachHang", KhachHang.class).list();
        }
    }

    public KhachHang getById(int maKhachHang) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(KhachHang.class, maKhachHang);
        }
    }

    public KhachHang findBySoDienThoai(String soDienThoai) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<KhachHang> query = session.createQuery(
                "FROM KhachHang WHERE soDienThoai = :sdt", KhachHang.class);
            query.setParameter("sdt", soDienThoai);
            return query.uniqueResult();
        }
    }

    public void save(KhachHang kh) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(kh);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(KhachHang kh) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(kh);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(int maKhachHang) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            KhachHang kh = session.get(KhachHang.class, maKhachHang);
            if (kh != null) session.remove(kh);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
