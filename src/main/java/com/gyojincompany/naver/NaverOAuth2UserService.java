package com.gyojincompany.naver;

import java.util.Collections;
import java.util.Map;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class NaverOAuth2UserService extends DefaultOAuth2UserService{
	
	@Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User user = super.loadUser(userRequest);
        Map<String, Object> response = (Map<String, Object>) user.getAttribute("response");

        return new DefaultOAuth2User(
                Collections.singleton(() -> "ROLE_USER"),
                response,
                "id" // 네이버 고유 ID
        );
    }

}
