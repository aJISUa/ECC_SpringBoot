package com.example.firstproject.dto;

import com.example.firstproject.entity.Member;
import lombok.AllArgsConstructor;
import lombok.ToString;

// 3장 셀프체크, 4장 셀프체크에서 롬복으로 리팩터링
@AllArgsConstructor
@ToString
public class MemberForm {
    private Long id; // 7장 셀프체크
    private String email;
    private String password;

    public Member toEntity() {
        return new Member(id, email, password);
    }
}
