package app.oengus.domain.marathon;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
public class DiscordSettings {
    private String marathonId;
    private String guildName;
    private String guildId;
    private String infoLogChannelId;
    private String infoLogChannelName;
    private String auditLogChannelId;
    private String auditLogChannelName;

    private boolean notifNewSubmission;
    private boolean notifAcceptedSubmission;
    private boolean notifEditSubmission;
    private boolean notifDeleteSubmission;
}
