package models;

import entities.Produto;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

public class ProdutoModel {

    private static final Logger logger = LogManager.getLogger(ProdutoModel.class);

    public void create(Produto p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        try {
            logger.info("Iniciando a transação - create");
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
            logger.info("Produto criado com sucesso !!!");
        } catch (Exception e) {
            em.close();
            logger.error("Erro ao criar o produto !!!" + e.getMessage());
        } finally {
            em.close();
            logger.info("Finalizando a transação - create");
        }
    }

    public void update(Produto p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        try {
            logger.info("Iniciando a transação - update");
            em.getTransaction().begin();
            em.merge(p);
            em.getTransaction().commit();
            logger.info("Produto atualizado com sucesso !!!");
        } catch (Exception e) {
            em.close();
            logger.error("Erro ao atualizar o produto !!!" + e.getMessage());
        } finally {
            em.close();
            logger.info("Finalizando a transação - update");
        }
    }

    public void delete(Produto p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        try {
            logger.info("Iniciando a transação - delete");
            em.getTransaction().begin();
            var entity = em.find(Produto.class, p.getId());
            if (entity != null) {
                logger.info("Removendo Produto: " + entity.getId());
                em.remove(entity);
            }
            em.getTransaction().commit();
            logger.info("Produto removido com sucesso !!!");
        } catch (Exception e) {
            em.close();
            logger.error("Erro ao remover o produto !!!" + e.getMessage());
        } finally {
            em.close();
            logger.info("Finalizando a transação - delete");
        }
    }

    public Produto findById(Produto p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        Produto entity = null;
        try {
            // Start a transaction if you are performing modifications,
            // but for a simple find operation, it's not strictly necessary.

            // em.getTransaction().begin();
            entity = em.find(Produto.class, p.getId());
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

    public List<Produto> findAll() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("admin-jpa");
        EntityManager em = emf.createEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produto> cq = cb.createQuery(Produto.class);
        Root<Produto> root = cq.from(Produto.class);
        cq.select(root); // Select all attributes of the MyEntity
        return em.createQuery(cq).getResultList();
    }
}
