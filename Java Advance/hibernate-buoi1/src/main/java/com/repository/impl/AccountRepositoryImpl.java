package com.repository.impl;

import com.entity.Account;
import com.entity.Department;
import com.repository.IAccountRepository;
import com.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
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
            query.setFirstResult(20);//  (số trang -1 ) * số phần tử max của 1 trang
            query.setMaxResults(10);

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
    public void createHQL(Account account) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            String hql = "INSERT INTO Account (username, fullName, email, department) values (:username, :fullName, :email, :department)";
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter("username", account.getUsername());
            query.setParameter("email", account.getEmail());
            query.setParameter("fullName", account.getFullName());
            query.setParameter("department", account.getDepartment());

            int c = query.executeUpdate();
            if (c > 0) {
                System.out.println("Tạo thành công");
            } else {
                System.out.println("Tạo thất bại");
            }
            session.beginTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public void update(Account account, int id) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            // tìm account cần update theo id
            Account accUpate = session.find(Account.class, id);
            if (accUpate != null) {
                accUpate.setEmail(account.getEmail());
                accUpate.setFullName(account.getFullName());
                accUpate.setUsername(account.getUsername());
                accUpate.setDepartment(account.getDepartment());
            }
            session.beginTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public void updateHQL(Account account, int id) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            String hql = "Update Account SET username = :username, email = :email where id = :id";
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter("username", account.getUsername());
            query.setParameter("email", account.getEmail());
            query.setParameter("id", id);

            int c = query.executeUpdate();
            if (c > 0) {
                System.out.println("Update thành công");
            } else {
                System.out.println("Update thất bại");
            }
            session.beginTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public void delete(int id) {

    }

    @Override
    public void deleteHQL(int id) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            String hql = "Delete Account where id = :id";
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter("id", id);

            int c = query.executeUpdate();
            if (c > 0) {
                System.out.println("Xóa thành công");
            } else {
                System.out.println("Xóa thất bại");
            }
            session.beginTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }
}
