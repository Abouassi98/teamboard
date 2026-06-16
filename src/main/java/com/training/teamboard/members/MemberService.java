package com.training.teamboard.members;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import com.training.teamboard.entities.Member;
import com.training.teamboard.members.requests.CreateMemberRequest;
import com.training.teamboard.members.response.MemberSummaryResponse;
import com.training.teamboard.projects.reponse.GenericResponse;
import com.training.teamboard.repos.MembersRepository;

import lombok.RequiredArgsConstructor;

@Service
@Validated
@RequiredArgsConstructor
public class MemberService {
    private final MembersRepository membersRepository;

    public ResponseEntity<?> createMember(CreateMemberRequest memberReq) {

        Member exitingEmail = membersRepository.findByEmail(memberReq.getEmail());

        if (exitingEmail != null) {
            String error = "Email already exists: " + exitingEmail.getEmail();
            GenericResponse genericResponse = GenericResponse.builder()
                    .error(error)
                    .status(HttpStatus.CONFLICT.toString())
                    .message("Error creating member")
                    .timestamp(LocalDateTime.now().toString())
                    .build();
            return ResponseEntity.status(HttpStatus.CONFLICT).body(genericResponse);
        }

        Member newMember = Member.builder()
                .name(memberReq.getName())
                .role(memberReq.getRole())
                .email(memberReq.getEmail())
                .build();
        membersRepository.save(newMember);
        return ResponseEntity.ok().body(newMember);

    }

    public ResponseEntity<List<MemberSummaryResponse>> getAllMembers() {
        List<MemberSummaryResponse> allMembersWithActiveTaskCount = membersRepository.findAllWithActiveTaskCount();
        return ResponseEntity.ok().body(allMembersWithActiveTaskCount);
    }
}
