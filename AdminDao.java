package net.blood.jsp.jdbc.dao;

import net.blood.jsp.jdbc.model.AdminUser;
import net.blood.jsp.jdbc.util.HibernateUtil;
import net.blood.jsp.jdbc.util.PasswordUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDateTime;
import java.util.List;

public class AdminDao {
    
    public boolean saveAdmin(AdminUser admin) {
        Transaction transaction = null ;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            String salt = PasswordUtil.generateSalt();
            String hashedPassword = PasswordUtil.hashPassword(admin.getPassword(), salt);

            admin.setSalt(salt);
            admin.setPassword(hashedPassword);
            admin.setCreatedAt(LocalDateTime.now());
            admin.setActive(true);

            session.save(admin);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public AdminUser validateAdmin(String username, String password) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM admin_user WHERE username = :username AND isActive = true";
            Query<AdminUser> query = session.createQuery(hql, AdminUser.class);
            query.setParameter("username", username);
            
            AdminUser admin = query.uniqueResult();
            
            if (admin != null && PasswordUtil.verifyPassword(password, admin.getPassword(), admin.getSalt())) {
                admin.setLastLogin(LocalDateTime.now());
                updateAdmin(admin);
                return admin;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public AdminUser getAdminById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(AdminUser.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<AdminUser> getAllAdmins() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM admin_user ORDER BY createdAt DESC";
            Query<AdminUser> query = session.createQuery(hql, AdminUser.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public boolean updateAdmin(AdminUser admin) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(admin);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteAdmin(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            AdminUser admin = session.get(AdminUser.class, id);
            if (admin != null) {
                session.delete(admin);
                transaction.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean isUsernameExists(String username) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT COUNT(*) FROM admin_user WHERE username = :username";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("username", username);
            Long count = query.uniqueResult();
            return count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean isEmailExists(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT COUNT(*) FROM admin_user WHERE email = :email";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("email", email);
            Long count = query.uniqueResult();
            return count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
