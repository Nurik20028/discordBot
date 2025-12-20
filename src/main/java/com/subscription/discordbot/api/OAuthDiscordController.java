package com.subscription.discordbot.api;
//Собрать правильную ссылку-приглашение в Discord для получения кода
import com.subscription.discordbot.api.dto.StartOAuthResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@RestController
@RequestMapping("/oauth/discord")
public class OAuthDiscordController {

    @Value("${discord.oauth.clientId}")
    private String clientId;

    @Value("${discord.oauth.redirectUri}")
    private String redirectUri;

    //принимаем ID пользователя с сайта
    @GetMapping("/start")
    public StartOAuthResponse start(@RequestParam("web_user_id") long webUserId) {
        // state: связываем попытку OAuth с юзером (позже сделаем хранение state)
        String nonce = UUID.randomUUID().toString();
        String state = "web_user_id=" + webUserId + "&nonce=" + nonce; //проверочный код

        String authUrl = "https://discord.com/api/oauth2/authorize" +
                "?client_id=" + enc(clientId) +         // Кто спрашивает? (ID твоего бота)
                "&redirect_uri=" + enc(redirectUri) +   // Куда вернуть юзера?
                "&response_type=code" +                 // Что нам нужно? (Нам нужен CODE)
                "&scope=" + enc("identify") +        // Что мы хотим знать? (Только ID и ник)
                "&state=" + enc(state);                 // Наша секретная записка

        return new StartOAuthResponse(authUrl, state);
    }

    private String enc(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }

    //принимает code от Discord
    @GetMapping("/callback")
    public String callback(@RequestParam("code") String code,
                           @RequestParam("state") String state) {
        return "OK\ncode=" + code + "\nstate=" + state;
    }
}
