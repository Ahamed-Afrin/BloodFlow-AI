package net.blood.jsp.jdbc.dao;

import net.blood.jsp.jdbc.model.Alert;
import net.blood.jsp.jdbc.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDateTime;
import java.util.List;

public class AlertDao {
    
    public boolean saveAlert(Alert alert) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(alert);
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
    
    public Alert getAlertById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Alert.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Alert> getAlertsByHospital(Long hospitalId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM alerts WHERE hospitalId = :hospitalId ORDER BY createdAt DESC";
            Query<Alert> query = session.createQuery(hql, Alert.class);
            query.setParameter("hospitalId", hospitalId);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Alert> getActiveAlerts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM alerts WHERE status = 'ACTIVE' ORDER BY createdAt DESC";
            Query<Alert> query = session.createQuery(hql, Alert.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Alert> getAlertsByBloodType(String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM alerts WHERE bloodType = :bloodType AND status = 'ACTIVE' ORDER BY createdAt DESC";
            Query<Alert> query = session.createQuery(hql, Alert.class);
            query.setParameter("bloodType", bloodType);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Alert> getUrgentAlerts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM alerts WHERE urgencyLevel IN ('CRITICAL', 'HIGH') AND status = 'ACTIVE' ORDER BY createdAt DESC";
            Query<Alert> query = session.createQuery(hql, Alert.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Alert> getAllAlerts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM alerts ORDER BY createdAt DESC";
            Query<Alert> query = session.createQuery(hql, Alert.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public boolean updateAlert(Alert alert) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(alert);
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
    
    public boolean resolveAlert(Long alertId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Alert alert = session.get(Alert.class, alertId);
            if (alert != null) {
                alert.setStatus(Alert.AlertStatus.RESOLVED);
                alert.setResolvedAt(LocalDateTime.now());
                session.update(alert);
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
    
    public boolean cancelAlert(Long alertId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Alert alert = session.get(Alert.class, alertId);
            if (alert != null) {
                alert.setStatus(Alert.AlertStatus.CANCELLED);
                session.update(alert);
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
    
    public boolean deleteAlert(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Alert alert = session.get(Alert.class, id);
            if (alert != null) {
                session.delete(alert);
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
    
    public Long getActiveAlertsCount() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT COUNT(*) FROM Alert WHERE status = 'ACTIVE'";
            Query<Long> query = session.createQuery(hql, Long.class);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
    
    public Long getAlertsCountByHospital(Long hospitalId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT COUNT(*) FROM Alert WHERE hospitalId = :hospitalId AND status = 'ACTIVE'";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("hospitalId", hospitalId);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
}