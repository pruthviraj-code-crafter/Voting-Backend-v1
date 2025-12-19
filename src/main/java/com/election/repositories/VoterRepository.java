package com.election.repositories;

import com.election.modals.AppAdmin;
import com.election.modals.Voter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VoterRepository extends JpaRepository<Voter, Long> {

    List<Voter> findAll(Specification<Voter> spec);

    List<Voter> findByIsDeadFalseOrderByHouseNumberAsc();

    Page<Voter> findAllByAdmin_Id(Long userId, Pageable pageable);

    Page<Voter> findByIsVotedTrueAndAdmin_Id(Long userId, Pageable pageable);

    Page<Voter> findByIsVotedFalseAndAdmin_Id(Long userId, Pageable pageable);

    Page<Voter> findAllByAdmin_IdAndNumberIsNotNullAndNumberNot(Long userId, String empty, Pageable pageable);

    // Without mobile number (null or empty)
    @Query("SELECT v FROM Voter v WHERE v.admin.id = :userId AND (v.number IS NULL OR v.number = '')")
    Page<Voter> findAllByUser_IdAndNumberIsNullOrEmpty(@Param("userId") Long userId, Pageable pageable);

    Page<Voter> findByIsDeadTrueAndAdmin_Id(Long userId, Pageable pageable);

    List<Voter> findAllByAdmin_IdAndIsDeadFalse(Long userId);

    List<Voter> findByVoterNumberBetween(Integer start, Integer end);

    List<Voter> findByIdBetween(Long from, Long to);

    @Query("SELECT v.id FROM Voter v WHERE v.isAssigned = false AND v.admin.id = :adminId")
    List<Long> findUnassignedVoterIdsByAdmin(@Param("adminId") Long adminId);

    @Query("SELECT v.id FROM Voter v WHERE v.isAssigned = true AND v.admin.id = :adminId ORDER BY v.id DESC LIMIT 1")
    Long findLastAssignedVoterIdByAdmin(@Param("adminId") Long adminId);


    @Query(
            value = "SELECT v.id FROM Voter v WHERE v.admin.id = :adminId ORDER BY v.id DESC LIMIT 1"
    )
    Long findLastVoterByAdmin_Id(@Param("adminId") Long adminId);




}
