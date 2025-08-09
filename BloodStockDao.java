package net.blood.jsp.jdbc.dao;

import net.blood.jsp.jdbc.model.BloodStock;
import net.blood.jsp.jdbc.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class BloodStockDao {
    
    public boolean saveBloodStock(BloodStock bloodStock) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(bloodStock);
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
    
    public BloodStock getBloodStockById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(BloodStock.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<BloodStock> getBloodStockByHospital(Long hospitalId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM blood_stock WHERE hospitalId = :hospitalId AND status = 'AVAILABLE' ORDER BY expiryDate ASC";
            Query<BloodStock> query = session.createQuery(hql, BloodStock.class);
            query.setParameter("hospitalId", hospitalId);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<BloodStock> getBloodStockByType(String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM  blood_stock WHERE bloodType = :bloodType AND status = 'AVAILABLE' ORDER BY expiryDate ASC";
            Query<BloodStock> query = session.createQuery(hql, BloodStock.class);
            query.setParameter("bloodType", bloodType);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<BloodStock> getBloodStockByHospitalAndType(Long hospitalId, String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM  blood_stock WHERE hospitalId = :hospitalId AND bloodType = :bloodType AND status = 'AVAILABLE' ORDER BY expiryDate ASC";
            Query<BloodStock> query = session.createQuery(hql, BloodStock.class);
            query.setParameter("hospitalId", hospitalId);
            query.setParameter("bloodType", bloodType);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<BloodStock> getAllBloodStock() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM  blood_stock ORDER BY lastUpdated DESC";
            Query<BloodStock> query = session.createQuery(hql, BloodStock.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public boolean updateBloodStock(BloodStock bloodStock) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(bloodStock);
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
    
    public boolean deleteBloodStock(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            BloodStock bloodStock = session.get(BloodStock.class, id);
            if (bloodStock != null) {
                session.delete(bloodStock);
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
    
    public List<BloodStock> getExpiringStock(int daysFromNow) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            LocalDate cutoffDate = LocalDate.now().plusDays(daysFromNow);
            String hql = "FROM  blood_stock WHERE expiryDate <= :cutoffDate AND status = 'AVAILABLE' ORDER BY expiryDate ASC";
            Query<BloodStock> query = session.createQuery(hql, BloodStock.class);
            query.setParameter("cutoffDate", cutoffDate);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Integer getTotalQuantityByType(String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT SUM(quantity) FROM  blood_stock WHERE bloodType = :bloodType AND status = 'AVAILABLE'";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("bloodType", bloodType);
            Long result = query.uniqueResult();
            return result != null ? result.intValue() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public Integer getTotalQuantityByHospitalAndType(Long hospitalId, String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT SUM(quantity) FROM  blood_stock WHERE hospitalId = :hospitalId AND bloodType = :bloodType AND status = 'AVAILABLE'";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("hospitalId", hospitalId);
            query.setParameter("bloodType", bloodType);
            Long result = query.uniqueResult();
            return result != null ? result.intValue() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public boolean updateStockQuantity(Long stockId, Integer newQuantity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            BloodStock bloodStock = session.get(BloodStock.class, stockId);
            if (bloodStock != null) {
                bloodStock.setQuantity(newQuantity);
                if (newQuantity <= 0) {
                    bloodStock.setStatus(BloodStock.StockStatus.USED);
                }
                session.update(bloodStock);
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
}
