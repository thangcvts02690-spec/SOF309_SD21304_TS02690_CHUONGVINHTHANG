package com.tartsaigon.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tartsaigon.model.ChiTietHoaDon;
import com.tartsaigon.model.DanhMuc;
import com.tartsaigon.model.HoaDon;
import com.tartsaigon.model.KhachHang;
import com.tartsaigon.model.SanPham;
import com.tartsaigon.model.Users;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            Configuration configuration = new Configuration().configure();
            configuration.addAnnotatedClass(DanhMuc.class);
            configuration.addAnnotatedClass(SanPham.class);
            configuration.addAnnotatedClass(KhachHang.class);
            configuration.addAnnotatedClass(HoaDon.class);
            configuration.addAnnotatedClass(ChiTietHoaDon.class);
            configuration.addAnnotatedClass(Users.class);
            sessionFactory = configuration.buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}
