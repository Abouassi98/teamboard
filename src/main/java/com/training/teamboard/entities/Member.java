package com.training.teamboard.entities;

import jakarta.persistence.*;
import lombok.*; 

@Getter
@Setter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "members", schema = "teamboard")
public class Member {
    @Id
    @Column(name = "member_id")
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer memberId;
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;
    @Column(name = "name")
    private String name;
    @Column(name="email")
    private String email;
}
