//удаляет роль или меняет ее на viр
package com.subscription.discordbot.service;

import com.subscription.discordbot.discord.DiscordRoleManager;
import org.springframework.stereotype.Service;
@Service
public class DiscordAccessService {

    private final DiscordRoleManager roleManager;
    public DiscordAccessService(DiscordRoleManager roleManager) {
        this.roleManager = roleManager;
    }
    //discordId — Кого обрабатывать
    //action — Что с ним сделать (строка-команда)
    public void handleRoleAction(String discordId, String action) {
        if("add_role".equals(action)) {
            roleManager.addPremiumRole(discordId);
        }else if("remove_role".equals(action)) {
            roleManager.removePremiumRole(discordId);
        }else {
            throw new IllegalArgumentException("Unknown action" + action);
        }
    }
}
