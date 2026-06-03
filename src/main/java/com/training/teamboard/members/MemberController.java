package com.training.teamboard.members;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.training.teamboard.members.requests.CreateMemberRequest;
import com.training.teamboard.members.response.MemberSummaryResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequiredArgsConstructor
@RequestMapping("/members")
public class MemberController { 

        private final MemberService memberService;

    @PostMapping("/createMember")
    public ResponseEntity<?> createMember(@RequestBody @Valid CreateMemberRequest memberReq) {
        return memberService.createMember(memberReq);
    }

    @GetMapping("/getAllMembers")
    public ResponseEntity<List<MemberSummaryResponse>> getAllMembers() {
        return memberService.getAllMembers();
    }
    
}
