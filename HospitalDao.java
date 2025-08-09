package net.blood.jsp.jdbc.dao;

import net.blood.jsp.jdbc.model.Hospital;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import net.blood.jsp.jdbc.util.HibernateUtil;

import java.util.List;

public class HospitalDao {
    
    private static SessionFactory sessionFactory;
    
    public HospitalDao() {
        HospitalDao.sessionFactory = HibernateUtil.getSessionFactory();
    }
    
    // Register a new hospital
    public boolean registerHospital(Hospital hospital) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.save(hospital);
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
    
    // Find hospital by email (for login)
    public Hospital findHospitalByEmail(String email) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Hospital WHERE email = :email";
            Query<Hospital> query = session.createQuery(hql, Hospital.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Validate hospital login
    public Hospital validateLogin(String email, String password) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Hospital WHERE email = :email AND password = :password";
            Query<Hospital> query = session.createQuery(hql, Hospital.class);
            query.setParameter("email", email);
            query.setParameter("password", password);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Check if email already exists
    public boolean emailExists(String email) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT COUNT(*) FROM Hospital WHERE email = :email";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("email", email);
            Long count = query.uniqueResult();
            return count != null && count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Check if license number already exists
    public static boolean licenseExists(String licenseNumber) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT COUNT(*) FROM Hospital WHERE licenseNumber = :licenseNumber";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("licenseNumber", licenseNumber);
            Long count = query.uniqueResult();
            return count != null && count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Get hospital by ID
    public Hospital getHospitalById(Long long1) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Hospital.class, long1);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Update hospital details
    public boolean updateHospital(Hospital hospital) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.update(hospital);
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
    
    // Get all hospitals by district (for redistribution)
    public List<Hospital> getHospitalsByDistrict(String district) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Hospital WHERE district = :district AND status = 'APPROVED'";
            Query<Hospital> query = session.createQuery(hql, Hospital.class);
            query.setParameter("district", district);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Get nearby hospitals by state (for AI redistribution)
    public List<Hospital> getHospitalsByState(double d) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Hospital WHERE state = :state AND status = 'APPROVED' AND bloodBankAvailable = true";
            Query<Hospital> query = session.createQuery(hql, Hospital.class);
            query.setParameter("state", d);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Get all pending hospitals (for admin approval)
    public List<Hospital> getPendingHospitals() {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Hospital WHERE status = 'PENDING' ORDER BY registrationDate ASC";
            Query<Hospital> query = session.createQuery(hql, Hospital.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Update hospital status (APPROVED/REJECTED/SUSPENDED)
    public boolean updateHospitalStatus(int hospitalId, String status) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            String hql = "UPDATE Hospital SET status = :status WHERE hospitalId = :hospitalId";
            Query<?> query = session.createQuery(hql);
            query.setParameter("status", status);
            query.setParameter("hospitalId", hospitalId);
            int rowsUpdated = query.executeUpdate();
            transaction.commit();
            return rowsUpdated > 0;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    // Update trust score (for AI-based scoring)
    public boolean updateTrustScore(int hospitalId, double newTrustScore) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            String hql = "UPDATE Hospital SET trustScore = :trustScore WHERE hospitalId = :hospitalId";
            Query<?> query = session.createQuery(hql);
            query.setParameter("trustScore", newTrustScore);
            query.setParameter("hospitalId", hospitalId);
            int rowsUpdated = query.executeUpdate();
            transaction.commit();
            return rowsUpdated > 0;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    // Get hospitals with highest trust scores in a region (for AI recommendations)
    public List<Hospital> getTopTrustedHospitals(String district, int limit) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Hospital WHERE district = :district AND status = 'APPROVED' " +
                        "ORDER BY trustScore DESC";
            Query<Hospital> query = session.createQuery(hql, Hospital.class);
            query.setParameter("district", district);
            query.setMaxResults(limit);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public List<Hospital> getAllHospitals(int page, int size) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Hospital h ORDER BY h.name ASC";
            Query<Hospital> query = session.createQuery(hql, Hospital.class)
                .setFirstResult((page - 1) * size)
                .setMaxResults(size);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to retrieve hospitals", e);
        }
    }
    // Delete hospital (admin function)
    public boolean deleteHospital(Long id) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Hospital hospital = session.get(Hospital.class, id);
            if (hospital != null) {
                session.delete(hospital);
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
    
    // Get total hospital count (for dashboard stats)
    public long getTotalHospitalCount() {
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT COUNT(*) FROM Hospital WHERE status = 'APPROVED'";
            Query<Long> query = session.createQuery(hql, Long.class);
            Long count = query.uniqueResult();
            return count != null ? count : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

	

	
}