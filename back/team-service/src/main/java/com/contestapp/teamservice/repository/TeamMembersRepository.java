package com.contestapp.teamservice.repository;

import com.contestapp.teamservice.entity.TeamMembers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TeamMembersRepository extends JpaRepository<TeamMembers, UUID> {
    
    // 특정 팀에 특정 사용자가 멤버로 존재하는지 확인하는 메서드 추가
    boolean existsByTeamIdAndUserId(UUID teamId, UUID userId);
}