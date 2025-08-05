package com.app.HealthNest_UI_1_2.repository;

import com.app.HealthNest_UI_1_2.model.PrescribedItem;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class PrescribedItemRepository extends SimpleJpaRepository<PrescribedItem, String> {
    private final EntityManager em;
    public PrescribedItemRepository(EntityManager em) {
        super(PrescribedItem.class, em);
        this.em = em;
    }
    @Override
    public List<PrescribedItem> findAll() {
        return em.createNativeQuery("Select * from \"healthnest_ui_1_2_151\".\"PrescribedItem\"", PrescribedItem.class).getResultList();
    }
}