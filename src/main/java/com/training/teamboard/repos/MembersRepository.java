package com.training.teamboard.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.training.teamboard.entities.Member;
import com.training.teamboard.members.response.MemberSummaryResponse;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MembersRepository extends JpaRepository<Member, Integer> {

    @Query(value = "SELECT * FROM teamboard.members WHERE email = :email", nativeQuery = true)
    Member findByEmail(@Param("email") String email);

    @Query(value = """
            SELECT m.member_id, m.name, m.email, m.role,
                   COUNT(t.task_id) AS active_task_count
            FROM teamboard.members m
            LEFT JOIN teamboard.task_assignment ta ON m.member_id = ta.member_id
            LEFT JOIN teamboard.tasks t ON ta.task_id = t.task_id
                 AND t.status IN ('TODO', 'IN_PROGRESS')
            GROUP BY m.member_id, m.name, m.email, m.role
            """, nativeQuery = true)
    List<MemberSummaryResponse> findAllWithActiveTaskCount();
}
