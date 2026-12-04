package com.repository.impl;

import com.entity.Department;
import com.repository.IDepartmentRepository;
import com.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class DepartmentRepositoryImpl implements IDepartmentRepository {

    private SessionFactory factory = HibernateUtils.getSessionFactory();
    private Session session;

    @Override
    public List<Department> findAll() {
        session = factory.openSession();
        try {
//            String hql = "From Department";
//            Query<Department> query = session.createQuery(hql, Department.class);
//            return query.list();

            Query<Department> query = session.createNamedQuery("Department.findAll", Department.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public List<Department> findByName(String name) {
        session = factory.openSession();
        try {
            String hql = "From Department where name like :search ";
            Query<Department> query = session.createQuery(hql, Department.class);
            query.setParameter("search", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public Department findById(int id) {
        session = factory.openSession();
        try {
            return session.find(Department.class, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            session.close();// đóng session
        }
    }

    @Override
    public void create(Department department) {

    }

    @Override
    public void update(Department department, int id) {

    }

    @Override
    public void delete(int id) {

    }
}
