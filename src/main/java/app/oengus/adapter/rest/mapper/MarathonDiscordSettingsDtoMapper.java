package app.oengus.adapter.rest.mapper;

import app.oengus.adapter.rest.dto.v2.marathon.MarathonDiscordSettingsDto;
import app.oengus.domain.marathon.DiscordSettings;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    uses = {
        //
    }
)
public interface MarathonDiscordSettingsDtoMapper {
    MarathonDiscordSettingsDto fromDomain(DiscordSettings settings);

    DiscordSettings toDomain(MarathonDiscordSettingsDto dto);
}
