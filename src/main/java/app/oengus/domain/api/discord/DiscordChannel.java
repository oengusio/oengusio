package app.oengus.domain.api.discord;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DiscordChannel {
    private final String id;

    private String name;
    private final ChannelType type;

    @Getter
    public enum ChannelType {
        GUILD_TEXT(0),
        DM(1),
        GUILD_VOICE(2),
        GROUP_DM(3),
        GUILD_CATEGORY(4),
        GUILD_ANNOUNCEMENT(5),
        ANNOUNCEMENT_THREAD(10),
        PUBLIC_THREAD(11),
        PRIVATE_THREAD(12),
        GUILD_STAGE_VOICE(13),
        GUILD_DIRECTORY(14),
        GUILD_FORUM(15),
        GUILD_MEDIA(16),
        // Fallback in case we have not written a new type
        UNKNOWN(-1);

        private final int type;

        ChannelType(int type) {
            this.type = type;
        }

        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public static ChannelType fromType(final int type) {
            for (var val : values()) {
                if (val.type == type) {
                    return val;
                }
            }

            return UNKNOWN;
        }
    }
}
