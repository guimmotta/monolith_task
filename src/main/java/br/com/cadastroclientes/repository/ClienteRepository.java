package br.com.cadastroclientes.repository;

import br.com.cadastroclientes.entity.Cliente;
import br.com.cadastroclientes.util.JPAUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ClienteRepository {

    public Cliente salvar(Cliente cliente) {
        EntityManager entityManager = JPAUtil.getEntityManager();

        try {
            entityManager.getTransaction().begin();

            if (cliente.getId() == null) {
                entityManager.persist(cliente);
            } else {
                cliente = entityManager.merge(cliente);
            }

            entityManager.getTransaction().commit();
            return cliente;
        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }

    public List<Cliente> listarTodos() {
        EntityManager entityManager = JPAUtil.getEntityManager();

        try {
            return entityManager
                    .createQuery("SELECT c FROM Cliente c ORDER BY c.id DESC", Cliente.class)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    public Optional<Cliente> buscarPorEmail(String email) {
        EntityManager entityManager = JPAUtil.getEntityManager();

        try {
            Cliente cliente = entityManager
                    .createQuery("SELECT c FROM Cliente c WHERE LOWER(c.email) = LOWER(:email)", Cliente.class)
                    .setParameter("email", email)
                    .getSingleResult();

            return Optional.of(cliente);
        } catch (NoResultException exception) {
            return Optional.empty();
        } finally {
            entityManager.close();
        }
    }

    public void remover(Long id) {
        EntityManager entityManager = JPAUtil.getEntityManager();

        try {
            entityManager.getTransaction().begin();
            Cliente cliente = entityManager.find(Cliente.class, id);

            if (cliente != null) {
                entityManager.remove(cliente);
            }

            entityManager.getTransaction().commit();
        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }
}
