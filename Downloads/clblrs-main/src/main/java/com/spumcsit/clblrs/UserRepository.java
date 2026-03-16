package com.spumcsit.clblrs;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    // You can leave this completely empty! 
    // JpaRepository already provides findById(Long id) and deleteById(Long id).
}