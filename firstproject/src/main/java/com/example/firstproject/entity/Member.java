package com.example.firstproject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

// 3장 셀프체크. 6장 셀프체크 정답처럼 롬복 적용(5장 조회에 기본 생성자가 필요해서 미리 바꿈)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter // 6장 셀프체크
public class Member {
    @Id
    @GeneratedValue
    Long id;
    @Column
    String email;
    @Column
    String password;
}
