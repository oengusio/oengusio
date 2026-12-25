package app.oengus.adapter.rest.controller.v2;

import app.oengus.application.DiscordService;
import app.oengus.application.MarathonService;
import app.oengus.domain.exception.MarathonNotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DiscordApiController implements DiscordApi {
    private final DiscordService discordService;
    private final MarathonService marathonService;

    @Override
    public ResponseEntity<?> fetchChannels(String marathonId) {
        final var marathon = this.marathonService.findById(marathonId)
            .orElseThrow(MarathonNotFoundException::new);

        if (marathon.getDiscordSettings() == null || StringUtils.isBlank(marathon.getDiscordSettings().getGuildId())) {
            throw new MarathonNotFoundException();
        }

        return ResponseEntity.ok(
            this.discordService.listChannelsByGuildId(marathon.getDiscordSettings().getGuildId())
        );
    }
}
