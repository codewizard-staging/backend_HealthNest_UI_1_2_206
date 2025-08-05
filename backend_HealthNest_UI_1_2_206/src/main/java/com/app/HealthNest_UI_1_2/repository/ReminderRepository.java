package com.app.HealthNest_UI_1_2.repository;

import com.app.HealthNest_UI_1_2.model.Reminder;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class ReminderRepository extends SimpleJpaRepository<Reminder, String> {
    private final EntityManager em;
    public ReminderRepository(EntityManager em) {
        super(Reminder.class, em);
        this.em = em;
    }
    @Override
    public List<Reminder> findAll() {
        return em.createNativeQuery("Select * from \"healthnest_ui_1_2_151\".\"Reminder\"", Reminder.class).getResultList();
    }
}