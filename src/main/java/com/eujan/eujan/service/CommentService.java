package com.eujan.eujan.service;

import com.eujan.eujan.entity.Comment;
import com.eujan.eujan.entity.Member;
import com.eujan.eujan.entity.Post;
import com.eujan.eujan.repository.CommentRepository;
import com.eujan.eujan.repository.MemberRepository;
import com.eujan.eujan.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    
    private final CommentRepository commentRepository;
    private final MemberRepository memberRepository;
    private final PostRepository postRepository;

    //댓글 작성
    public Comment create(String email, Long postId, String content){
        Member member = memberRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 이메일입니다."));
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 게시글입니다."));

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setAuthor(member);
        comment.setPost(post);
        return commentRepository.save(comment);
    }

    //댓글 목록
    public List<Comment> getList(Long postId){
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 게시글입니다."));
        return commentRepository.findByPostOrderByCreatedAtAsc(post);
    }

    //댓글 삭제
    public void delete(String email, Long commentId){
        Comment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 댓글입니다."));
        if(!comment.getAuthor().getEmail().equals(email)){
            throw new RuntimeException("삭제 권한이 없습니다.");
        }
        commentRepository.delete(comment);
    }

    // 댓글 수정
    public Comment update(String email, Long commentId, String content){
        Comment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 댓글입니다."));
        if(!comment.getAuthor().getEmail().equals(email)){
            throw new RuntimeException("수정 권한이 없습니다.");
        }
        comment.setContent(content);
        return commentRepository.save(comment);
    }
}
