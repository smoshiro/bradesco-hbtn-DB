package models;

import entities.Pessoa;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

public class PessoaModel {

    private static final Logger logger = LogManager.getLogger(PessoaModel.class);

    public void create(Pessoa p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        try {
            logger.info("Iniciando a transação - create");
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
            logger.info("Pessoa criado com sucesso !!!");
        } catch (Exception e) {
            em.close();
            logger.error("Erro ao criar o Pessoa !!!" + e.getMessage());
        } finally {
            em.close();
            logger.info("Finalizando a transação - create");
        }
    }

    public void update(Pessoa p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        try {
            logger.info("Iniciando a transação - update");
            em.getTransaction().begin();
            em.merge(p);
            em.getTransaction().commit();
            logger.info("Pessoa atualizado com sucesso !!!");
        } catch (Exception e) {
            em.close();
            logger.error("Erro ao atualizar o Pessoa !!!" + e.getMessage());
        } finally {
            em.close();
            logger.info("Finalizando a transação - update");
        }
    }

    public void delete(Pessoa p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        try {
            logger.info("Iniciando a transação - delete");
            em.getTransaction().begin();
            var entity = em.find(Pessoa.class, p.getId());
            if (entity != null) {
                logger.info("Removendo Pessoa: " + entity.getId());
                em.remove(entity);
            }
            em.getTransaction().commit();
            logger.info("Pessoa removido com sucesso !!!");
        } catch (Exception e) {
            em.close();
            logger.error("Erro ao remover o Pessoa !!!" + e.getMessage());
        } finally {
            em.close();
            logger.info("Finalizando a transação - delete");
        }
    }

    public Pessoa findById(Pessoa p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        Pessoa entity = null;
        try {
            // Start a transaction if you are performing modifications,
            // but for a simple find operation, it's not strictly necessary.

            // em.getTransaction().begin();
            entity = em.find(Pessoa.class, p.getId());
            // em.getTransaction().commit();

        } catch (Exception e) {
            // em.getTransaction().rollback();
            logger.error(e);
        } finally {
            em.close();
            emf.close();
        }
        return entity;
    }

    public List<Pessoa> findAll() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Pessoa> cq = cb.createQuery(Pessoa.class);
        Root<Pessoa> root = cq.from(Pessoa.class);
        cq.select(root); // Select all attributes of the MyEntity
        return em.createQuery(cq).getResultList();
    }

}
