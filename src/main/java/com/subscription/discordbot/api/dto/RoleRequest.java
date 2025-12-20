package com.subscription.discordbot.api.dto;
import jakarta.validation.constraints.NotBlank;

public class RoleRequest {
    @NotBlank
    private String discord_id;

    @NotBlank
    private String action;

    public String getDiscord_id() {
        return discord_id;
    }
    public void setDiscord_id(String discord_id) {
        this.discord_id = discord_id;
    }
    public String getAction() {
        return action;
    }
    public void setAction(String action) {
        this.action = action;
    }
}
