package com.eujan.eujan.controller;

import com.eujan.eujan.dto.CommentRequest;
import com.eujan.eujan.dto.CommentResponse;
import com.eujan.eujan.service.CommentService;
import com.eujan.eujan.entity.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts/{postId}/comments")
public class CommentController {
    
    private final CommentService commentService;
    
    //등록
    @PostMapping
    public ResponseEntity<?> create(
            @AuthenticationPrincipal String email,
            @PathVariable Long postId,
            @RequestBody @Valid CommentRequest request){
        Comment comment = commentService.create(email, postId, request.getContent());
        return ResponseEntity.ok(new CommentResponse(comment));
    }

    //수정
    @PutMapping("/{commentId}")
    public ResponseEntity<?> update(
            @AuthenticationPrincipal String email, 
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestBody @Valid CommentRequest request){
        Comment comment = commentService.update(email, commentId, request.getContent());
        return ResponseEntity.ok(new CommentResponse(comment));
    }

    //조회
    @GetMapping
    public ResponseEntity<?> getList(@PathVariable Long postId){
        List<CommentResponse> comments = commentService.getList(postId)
            .stream()
            .map(CommentResponse::new)
            .toList();
        return ResponseEntity.ok(comments);
    }

    //삭제
    @DeleteMapping
    public ResponseEntity<?> delete(
            @AuthenticationPrincipal String email,
            @PathVariable Long commentId){
        commentService.delete(email, commentId);
        return ResponseEntity.ok(Map.of("message", "삭제 완료"));
    }
    
}
