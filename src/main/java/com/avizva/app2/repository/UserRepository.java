package com.avizva.app2.repository;

import com.avizva.app2.dao.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users,String> {
    Users findByUsername(String username);
}
