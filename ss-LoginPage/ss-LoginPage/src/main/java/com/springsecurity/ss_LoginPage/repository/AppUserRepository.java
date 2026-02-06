package com.springsecurity.ss_LoginPage.repository;

import com.springsecurity.ss_LoginPage.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Integer> {

    AppUser findByEmailIgnoreCase(String email);

    AppUser findByEmail(String email);
}
