package app.oengus.adapter.rest.dto.v2.marathon;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

@Schema
@Getter
@Setter
public class MarathonDiscordSettingsDto {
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

    @JsonIgnore
    @AssertTrue(message = "Must have a valid guild id when any of the channel ids are set.")
    public boolean guildIdSetWhenChannelSelected() {
        return (StringUtils.isBlank(this.infoLogChannelId) && StringUtils.isBlank(this.auditLogChannelId))
            || StringUtils.isNotBlank(this.guildId);
    }
}
