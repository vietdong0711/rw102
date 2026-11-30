package com.repository.impl;

import com.entity.Account;
import com.entity.Department;
import com.repository.IAccountRepository;
import com.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class AccountRepositoryImpl implements IAccountRepository {

    private SessionFactory factory = HibernateUtils.getSessionFactory();
    private Session session;

    @Override
    public List<Account> findAll() {
        session = factory.openSession();
        try {
            String hql = "From Account";
            Query<Account> query = session.createQuery(hql, Account.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public List<Account> findByName(String name) {
        try {
            String hql = "From Account where username like :search ";
            Query<Account> query = session.createQuery(hql, Account.class);
            query.setParameter("search", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public Account findById(int id) {
        return null;
    }

    @Override
    public void create(Account account) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            session.persist(account);
            session.beginTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public void update(Account department, int id) {

    }

    @Override
    public void delete(int id) {

    }
}
