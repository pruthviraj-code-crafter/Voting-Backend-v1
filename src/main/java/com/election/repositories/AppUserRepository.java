package com.election.repositories;

import com.election.modals.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);

    List<AppUser> getAppUsersByAdmin_Id(Long adminId);

    List<AppUser> findByAdmin_Id(Long adminId);
}
