package com.subscription.discordbot.api;

import com.subscription.discordbot.api.dto.RoleRequest;
import com.subscription.discordbot.service.DiscordAccessService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/discord")
public class DiscordController {

    private final DiscordAccessService accessService;

    public DiscordController(DiscordAccessService accessService) {
        this.accessService = accessService;
    }

    @PostMapping("/role")
    public ResponseEntity<String> role(@Valid @RequestBody RoleRequest req) {
        accessService.handleRoleAction(req.getDiscord_id(), req.getAction());
        return ResponseEntity.ok("{\"status\":\"success\"}");
    }
}
