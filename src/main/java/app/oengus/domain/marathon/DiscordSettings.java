package app.oengus.domain.marathon;

public record DiscordSettings(
    String guildName,
    String guildId,
    String infoLogChannelId,
    String auditLogChannelId,

    boolean notifNewSubmission,
    boolean notifAcceptedSubmission,
    boolean notifEditSubmission,
    boolean notifDeleteSubmission
) {
}
