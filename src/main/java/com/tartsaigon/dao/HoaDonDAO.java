package com.tartsaigon.dao;

import com.tartsaigon.model.HoaDon;
import com.tartsaigon.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class HoaDonDAO {

    public List<HoaDon> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM HoaDon ORDER BY ngayDat DESC", HoaDon.class).list();
        }
    }

    public HoaDon getById(int maHoaDon) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(HoaDon.class, maHoaDon);
        }
    }

    public List<HoaDon> getByKhachHang(int maKhachHang) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<HoaDon> query = session.createQuery(
                "FROM HoaDon WHERE khachHang.maKhachHang = :maKH ORDER BY ngayDat DESC", HoaDon.class);
            query.setParameter("maKH", maKhachHang);
            return query.list();
        }
    }

    public List<HoaDon> getByTrangThai(String trangThai) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<HoaDon> query = session.createQuery(
                "FROM HoaDon WHERE trangThai = :tt ORDER BY ngayDat DESC", HoaDon.class);
            query.setParameter("tt", trangThai);
            return query.list();
        }
    }

    public void save(HoaDon hd) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(hd);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(HoaDon hd) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(hd);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(int maHoaDon) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            HoaDon hd = session.get(HoaDon.class, maHoaDon);
            if (hd != null) session.remove(hd);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
