package com.example.firstproject.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor // 5장: 기본 생성자 추가
@ToString
@Entity // 엔티티 선언
@Getter // 6장: getId() 대신 롬복으로 게터 추가
public class Article {
    @Id // 대표키
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 9장: DB가 id 자동 생성
    private Long id;
    @Column // title 필드 선언, DB 테이블의 title 열과 연결됨
    private String title;
    @Column // content 필드 선언, DB 테이블의 content 열과 연결됨
    private String content;

    public void patch(Article article) { // 11장: 수정할 내용이 있는 필드만 갱신
        if (article.title != null)
            this.title = article.title;
        if (article.content != null)
            this.content = article.content;
    }
}
