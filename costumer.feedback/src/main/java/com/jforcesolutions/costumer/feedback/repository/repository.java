package com.jforcesolutions.costumer.feedback.repository;

import com.jforcesolutions.costumer.feedback.entity.entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repository extends JpaRepository<entity,Integer> {

}
