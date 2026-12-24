package app.oengus.adapter.jpa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "marathon_discord_settings")
public class MarathonDiscordSettings {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marathon_id")
    private MarathonEntity marathon;

    private String guildName;
    private String guildId;
    private String infoLogChannelId;
    private String auditLogChannelId;

    private boolean notifNewSubmission;
    private boolean notifAcceptedSubmission;
    private boolean notifEditSubmission;
    private boolean notifDeleteSubmission;
}
