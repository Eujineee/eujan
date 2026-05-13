package com.eujan.eujan.controller;

import com.eujan.eujan.dto.PostResponse;
import com.eujan.eujan.entity.Post;
import com.eujan.eujan.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.Map;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {
    
    private final PostService postService;

    @PostMapping
    public ResponseEntity<?> create(@AuthenticationPrincipal String email, @RequestBody Map<String, String> body){
        Post post = postService.create(email, body.get("title"), body.get("content"));
        return ResponseEntity.ok(new PostResponse(post));
    }

    @GetMapping
    public ResponseEntity<?> getList(@RequestParam(required = false) String keyword, @RequestParam(defaultValue = "0") int page){
        Page<PostResponse> posts = postService.getList(keyword, page).map(PostResponse::new);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id){
        return ResponseEntity.ok(postService.getOne(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@AuthenticationPrincipal String email, @PathVariable Long id, @RequestBody Map<String, String> body){
        Post post = postService.update(email, body.get("title"), body.get("content"), id);
        return ResponseEntity.ok(new PostResponse(post));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
        @AuthenticationPrincipal String email,
        @PathVariable Long id){
            postService.delete(email, id);
            return ResponseEntity.ok(Map.of("message", "삭제 완료"));
        }
}
