package com.espe.dao;

import com.espe.model.Nota;
import com.espe.model.Usuario;
import com.espe.model.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class NotaDAO {

    // Guardar una nota
    public void guardar(Nota nota) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            em.persist(nota);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // Listar todas las notas
    public List<Nota> listar() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Nota> notas = em.createQuery("SELECT n FROM Nota n", Nota.class).getResultList();
        em.close();
        return notas;
    }

    // Buscar nota por ID
    public Nota buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Nota nota = em.find(Nota.class, id);
        em.close();
        return nota;
    }

    // Listar notas de un usuario específico
    public List<Nota> listarPorUsuario(Usuario usuario) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Nota> notas = em.createQuery("SELECT n FROM Nota n WHERE n.usuario = :usuario", Nota.class)
                .setParameter("usuario", usuario)
                .getResultList();
        em.close();
        return notas;
    }

    // Actualizar nota
    public void actualizar(Nota nota) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            em.merge(nota);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // Eliminar nota por ID
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            Nota nota = em.find(Nota.class, id);
            if (nota != null) {
                em.remove(nota);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
