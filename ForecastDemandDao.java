package net.blood.jsp.jdbc.dao;
import net.blood.jsp.jdbc.model.ForecastDemand;
import net.blood.jsp.jdbc.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ForecastDemandDao {
    
    public boolean saveForecastDemand(ForecastDemand forecastDemand) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(forecastDemand);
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
    
    public ForecastDemand getForecastDemandById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(ForecastDemand.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<ForecastDemand> getForecastsByHospital(Long hospitalId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM forecast_demand WHERE hospitalId = :hospitalId ORDER BY forecastDate DESC";
            Query<ForecastDemand> query = session.createQuery(hql, ForecastDemand.class);
            query.setParameter("hospitalId", hospitalId);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<ForecastDemand> getForecastsByBloodType(String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM forecast_demand WHERE bloodType = :bloodType ORDER BY forecastDate DESC";
            Query<ForecastDemand> query = session.createQuery(hql, ForecastDemand.class);
            query.setParameter("bloodType", bloodType);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<ForecastDemand> getForecastsByHospitalAndType(Long hospitalId, String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM forecast_demand WHERE hospitalId = :hospitalId AND bloodType = :bloodType ORDER BY forecastDate DESC";
            Query<ForecastDemand> query = session.createQuery(hql, ForecastDemand.class);
            query.setParameter("hospitalId", hospitalId);
            query.setParameter("bloodType", bloodType);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<ForecastDemand> getForecastsByDateRange(LocalDate startDate, LocalDate endDate) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM forecast_demand WHERE forecastDate BETWEEN :startDate AND :endDate ORDER BY forecastDate ASC";
            Query<ForecastDemand> query = session.createQuery(hql, ForecastDemand.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<ForecastDemand> getAllForecasts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM forecast_demand ORDER BY createdAt DESC";
            Query<ForecastDemand> query = session.createQuery(hql, ForecastDemand.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public boolean updateForecastDemand(ForecastDemand forecastDemand) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(forecastDemand);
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
    
    public boolean deleteForecastDemand(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            ForecastDemand forecastDemand = session.get(ForecastDemand.class, id);
            if (forecastDemand != null) {
                session.delete(forecastDemand);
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
    
    public ForecastDemand getLatestForecast(Long hospitalId, String bloodType) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM forecast_demand WHERE hospitalId = :hospitalId AND bloodType = :bloodType ORDER BY forecastDate DESC";
            Query<ForecastDemand> query = session.createQuery(hql, ForecastDemand.class);
            query.setParameter("hospitalId", hospitalId);
            query.setParameter("bloodType", bloodType);
            query.setMaxResults(1);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<ForecastDemand> getHighConfidenceForecasts(double minConfidence) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM forecast_demand WHERE confidenceLevel >= :minConfidence ORDER BY confidenceLevel DESC";
            Query<ForecastDemand> query = session.createQuery(hql, ForecastDemand.class);
            query.setParameter("minConfidence", minConfidence);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Double getAverageConfidenceByHospital(Long hospitalId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT AVG(confidenceLevel) FROM forecast_demand WHERE hospitalId = :hospitalId";
            Query<Double> query = session.createQuery(hql, Double.class);
            query.setParameter("hospitalId", hospitalId);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }
}
