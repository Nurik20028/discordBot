//забирает и возврощает vip
package com.subscription.discordbot.discord;

import net.dv8tion.jda.api.entities.Guild; // Сервера в Discord
import net.dv8tion.jda.api.entities.Role; // сама Роль
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DiscordRoleManager {

    private final DiscordClient client;

    @Value("${discord.guildId}")
    private String guildId;

    @Value("${discord.premiumRoleId}")
    private String premiumRoleId;

    public DiscordRoleManager(DiscordClient client) {
        this.client = client;
    }

    public void addPremiumRole(String discordUserId) {
        Guild guild = requireGuild();
        Role role = requireRole(guild);

        var member = guild.retrieveMemberById(discordUserId).complete(); // тут может упасть
        guild.addRoleToMember(member, role).complete();
    }


    public void removePremiumRole(String discordUserId) {
        Guild guild = requireGuild();
        Role role = requireRole(guild);

        guild.retrieveMemberById(discordUserId).queue(
                member -> guild.removeRoleFromMember(member, role).queue(),
                error -> { throw new RuntimeException("Cannot remove role: " + error.getMessage(), error); }
        );
    }

    //проверка наличия такого сервера
    private Guild requireGuild() {
        Guild guild = client.getJda().getGuildById(guildId);
        if (guild == null) throw new IllegalStateException("Guild not found: " + guildId);
        return guild;
    }

    //проверка наличия роли
    private Role requireRole(Guild guild) {
        Role role = guild.getRoleById(premiumRoleId);
        if (role == null) throw new IllegalStateException("Role not found: " + premiumRoleId);
        return role;
    }
}
