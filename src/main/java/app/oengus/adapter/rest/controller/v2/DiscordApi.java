package app.oengus.adapter.rest.controller.v2;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(name = "discord")
@CrossOrigin(maxAge = 3600)
@RequestMapping("/v2/marathons/{marathonId}/discord")
public interface DiscordApi {

    @GetMapping("/channels")
    @Operation(
        summary = "Get a list of channels that the Oengus discord bot can write in for the configured discord server."
    )
    ResponseEntity<?> fetchChannels(@PathVariable("marathonId") final String marathonId);
}
