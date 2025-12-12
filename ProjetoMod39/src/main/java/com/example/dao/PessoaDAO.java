package com.example.dao;
import com.example.model.Pessoa;
import jakarta.persistence.*;
import java.util.List;

public class PessoaDAO {
    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("mod39PU");

    public void salvar(Pessoa p){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }

    public List<Pessoa> listar(){
        EntityManager em = emf.createEntityManager();
        List<Pessoa> list = em.createQuery("from Pessoa", Pessoa.class).getResultList();
        em.close();
        return list;
    }
}
