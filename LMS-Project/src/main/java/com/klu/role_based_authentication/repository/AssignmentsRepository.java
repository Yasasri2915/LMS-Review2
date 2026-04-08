package com.klu.role_based_authentication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.role_based_authentication.model.Assignments;

public interface AssignmentsRepository extends JpaRepository<Assignments, Long> {
}
