package com.training.teamboard.members.response;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor 
public class MemberSummaryResponse {
    private Long memberId;
    private String name;
    private String email;
    private String role;
    private Long activeTasksCount;
}
