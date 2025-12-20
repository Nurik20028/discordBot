//DTO ответа
package com.subscription.discordbot.api.dto;

public class StartOAuthResponse {
    private String auth_url;// Ссылка на страницу входа Discord, которую должен открыть пользователь
    private String state;// Секретный код безопасности, который мы сгенерировали для этой попытки входа

    public StartOAuthResponse(String auth_url, String state) {
        this.auth_url = auth_url;
        this.state = state;
    }

    public String getAuth_url() { return auth_url; }
    public String getState() { return state; }
}