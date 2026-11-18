package com.tartsaigon.dao;

import com.tartsaigon.model.ChiTietHoaDon;
import com.tartsaigon.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ChiTietHoaDonDAO {

    public List<ChiTietHoaDon> getByHoaDon(int maHoaDon) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ChiTietHoaDon> query = session.createQuery(
                "FROM ChiTietHoaDon WHERE hoaDon.maHoaDon = :maHD", ChiTietHoaDon.class);
            query.setParameter("maHD", maHoaDon);
            return query.list();
        }
    }

    public void save(ChiTietHoaDon ct) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(ct);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(ChiTietHoaDon ct) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(ct);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(int maChiTiet) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            ChiTietHoaDon ct = session.get(ChiTietHoaDon.class, maChiTiet);
            if (ct != null) session.remove(ct);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
