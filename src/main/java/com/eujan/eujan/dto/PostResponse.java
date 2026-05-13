package com.eujan.eujan.dto;

import com.eujan.eujan.entity.Post;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class PostResponse {
    
    private Long id;
    private String title;
    private String content;
    private String authorNickname;
    private LocalDateTime createdAt;

    public PostResponse(Post post){
        this.id = post.getId();
        this.title = post.getTitle();
        this.content = post.getContent();
        this.authorNickname = post.getAuthor().getNickname();
        this.createdAt = post.getCreatedAt();
    }
}
