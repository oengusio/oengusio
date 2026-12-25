package app.oengus.adapter.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "marathon_discord_settings")
public class MarathonDiscordSettings {

    @Id
    @Column(name = "marathon_id")
    private String id;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marathon_id")
    private MarathonEntity marathon;

    @Column(name = "guild_name")
    private String guildName;

    @Column(name = "guild_id")
    private String guildId;

    @Column(name = "info_log_channel_id")
    private String infoLogChannelId;

    @Column(name = "info_log_channel_name")
    private String infoLogChannelName;

    @Column(name = "audit_log_channel_id")
    private String auditLogChannelId;

    @Column(name = "audit_log_channel_name")
    private String auditLogChannelName;

    @Column(name = "notif_new_submission")
    private boolean notifNewSubmission;

    @Column(name = "notif_accepted_submission")
    private boolean notifAcceptedSubmission;

    @Column(name = "notif_edit_submission")
    private boolean notifEditSubmission;

    @Column(name = "notif_delete_submission")
    private boolean notifDeleteSubmission;
}
