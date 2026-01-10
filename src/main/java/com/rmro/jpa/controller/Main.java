package com.rmro.jpa.controller;

import com.rmro.jpa.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class Main {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa_db")) {
            EntityManager entityManager = emf.createEntityManager();

//            Student student = new Student();
//            student.setName("RMRO");
//            student.setEmail("rmro.wj@gmail.com");
//
//            entityManager.getTransaction().begin();
//            entityManager.persist(student);
//            entityManager.getTransaction().commit();
//            Student student = entityManager.find(Student.class, 1);
            TypedQuery<Student> studentTypedQuery = entityManager.createQuery("SELECT s FROM Student s WHERE s.email = :email", Student.class).
                    setParameter("email", "rmro.wj@gmail.com");
            System.out.println(studentTypedQuery.getResultList().get(0).getEmail());
        }
    }
}
