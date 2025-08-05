package com.app.HealthNest_UI_1_2.repository;

import com.app.HealthNest_UI_1_2.model.Weekday;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;


@Component
public class WeekdayRepository extends SimpleJpaRepository<Weekday, String> {
    private final EntityManager em;
    public WeekdayRepository(EntityManager em) {
        super(Weekday.class, em);
        this.em = em;
    }
    @Override
    public List<Weekday> findAll() {
        return em.createNativeQuery("Select * from \"healthnest_ui_1_2_151\".\"Weekday\"", Weekday.class).getResultList();
    }
}