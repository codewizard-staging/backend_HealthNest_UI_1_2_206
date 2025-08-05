package com.app.HealthNest_UI_1_2.repository;

import com.app.HealthNest_UI_1_2.model.LabTest;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class LabTestRepository extends SimpleJpaRepository<LabTest, String> {
    private final EntityManager em;
    public LabTestRepository(EntityManager em) {
        super(LabTest.class, em);
        this.em = em;
    }
    @Override
    public List<LabTest> findAll() {
        return em.createNativeQuery("Select * from \"healthnest_ui_1_2_151\".\"LabTest\"", LabTest.class).getResultList();
    }
}