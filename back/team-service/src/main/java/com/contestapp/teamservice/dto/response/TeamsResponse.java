package com.contestapp.teamservice.dto.response;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import com.contestapp.teamservice.entity.Teams;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TeamsResponse {

    private UUID id;
    private String name;
    private String description;
    private UUID leaderId;
    private UUID contestId;
    private Boolean isRecruiting;
    private Boolean isPublic;
    private Integer maxMembers;
    private UUID createdByUserId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 🌟🌟🌟 필드 이름 변경: eligibility -> neededRoles, tags -> skills 🌟🌟🌟
    private List<String> neededRoles;
    private List<String> skills;
    // 🌟🌟🌟 추가: categoryIds 필드 🌟🌟🌟
    private List<UUID> categoryIds; // JSON 문자열에서 파싱될 예정

    private String location;
    private String requirements;
    private String contactMethod;
    private String contactInfo;

    private Boolean allowDirectApply;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Teams 엔티티를 TeamsResponse DTO로 변환하는 정적 팩토리 메서드.
     * Teams 엔티티의 모든 필드를 TeamsResponse DTO로 매핑합니다.
     * 특히, JSONB 형태로 저장될 수 있는 neededRoles, skills, categoryIds 필드를 파싱하여 매핑합니다.
     *
     * @param teams 변환할 Teams 엔티티
     * @return Teams 엔티티의 정보가 담긴 TeamsResponse DTO 객체
     */
    public static TeamsResponse from(Teams teams) {
        List<String> neededRolesList = Collections.emptyList();
        List<String> skillsList = Collections.emptyList();
        List<UUID> categoryIdsList = Collections.emptyList(); // categoryIdsList 초기화

        // 🌟🌟🌟 파싱 로직 변경: getEligibilityJson -> getNeededRolesJson 🌟🌟🌟
        if (teams.getNeededRolesJson() != null && !teams.getNeededRolesJson().isEmpty()) {
            try {
                neededRolesList = objectMapper.readValue(teams.getNeededRolesJson(), new TypeReference<List<String>>() {});
            } catch (JsonProcessingException e) {
                System.err.println("Error parsing neededRoles JSON for Team ID " + teams.getId() + ": " + e.getMessage());
                // 실제 서비스에서는 로깅 프레임워크를 사용하고, 사용자에게 노출되지 않도록 처리하는 것이 좋습니다.
            }
        }

        // 🌟🌟🌟 파싱 로직 변경: getTagsJson -> getSkillsJson 🌟🌟🌟
        if (teams.getSkillsJson() != null && !teams.getSkillsJson().isEmpty()) {
            try {
                skillsList = objectMapper.readValue(teams.getSkillsJson(), new TypeReference<List<String>>() {});
            } catch (JsonProcessingException e) {
                System.err.println("Error parsing skills JSON for Team ID " + teams.getId() + ": " + e.getMessage());
            }
        }

        // 🌟🌟🌟 categoryIds 파싱 로직 추가 🌟🌟🌟
        if (teams.getCategoryIdsJson() != null && !teams.getCategoryIdsJson().isEmpty()) {
            try {
                categoryIdsList = objectMapper.readValue(teams.getCategoryIdsJson(), new TypeReference<List<UUID>>() {});
            } catch (JsonProcessingException e) {
                System.err.println("Error parsing categoryIds JSON for Team ID " + teams.getId() + ": " + e.getMessage());
            }
        }

        return new TeamsResponse(
                teams.getId(),
                teams.getName(),
                teams.getDescription(),
                teams.getLeaderId(),
                teams.getContestId(),
                teams.getIsRecruiting(),
                teams.getIsPublic(),
                teams.getMaxMembers(),
                teams.getCreatedByUserId(),
                teams.getCreatedAt(),
                teams.getUpdatedAt(),
                neededRolesList, // 변경된 필드 이름 사용
                skillsList,      // 변경된 필드 이름 사용
                categoryIdsList, // 추가된 categoryIds 필드 매핑
                teams.getLocation(),
                teams.getRequirements(),
                teams.getContactMethod(),
                teams.getContactInfo(),
                teams.getAllowDirectApply()
        );
    }
}