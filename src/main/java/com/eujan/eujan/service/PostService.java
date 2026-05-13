package com.eujan.eujan.service;

import com.eujan.eujan.entity.Member;
import com.eujan.eujan.entity.Post;
import com.eujan.eujan.repository.MemberRepository;
import com.eujan.eujan.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final MemberRepository memberRepository;

    //게시글 작성
    public Post create(String email, String title, String content){
        Member member = memberRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 이메일입니다."));
        
        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setAuthor(member);
        return postRepository.save(post);
    }
    //게시글 수정
    public Post update(String email, String title, String content, Long id){
        Post post = getOne(id);
        if(!post.getAuthor().getEmail().equals(email)){
            throw new RuntimeException("수정 권한이 없습니다.");
        }
        post.setTitle(title);
        post.setContent(content);
        return postRepository.save(post);
    }

    //게시글 목록
    public Page<Post> getList(String keyword, int page){
        PageRequest pageable = PageRequest.of(page,10, Sort.by(Sort.Direction.DESC,"createdAt"));
        if(keyword != null && !keyword.isEmpty()){
            return postRepository.findByTitleContaining(keyword, pageable);
        }
        return postRepository.findAll(pageable);
    }

    //게시글 상세
    public Post getOne(Long id){
        return postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 게시글입니다."));
    }

    //게시글 삭제
    public void delete(String email, Long id){
        Post post = getOne(id);
        if(!post.getAuthor().getEmail().equals(email)){
            throw new RuntimeException("삭제 권한이 없습니다.");
        }
        postRepository.delete(post);  
    }

    
}
