package com.eujan.eujan.service;

import com.eujan.eujan.entity.Member;
import com.eujan.eujan.jwt.JwtUtil;
import com.eujan.eujan.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public void register(String email, String password, String nickname){
        if(memberRepository.existsByEmail(email)){
            throw new RuntimeException("이미 사용중인 이메일입니다.");
        }
        Member member = new Member();
        member.setEmail(email);
        member.setPassword(passwordEncoder.encode(password));
        member.setNickname(nickname);
        memberRepository.save(member);

    }

    public String login(String email, String password){
        Member member = memberRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("존재하지 않는 이메일입니다."));

        if(!passwordEncoder.matches(password, member.getPassword())){
            throw new RuntimeException("비밀번호가 일치하지 않습니다.");
        }

        return jwtUtil.generateToken(email);
    }
}
