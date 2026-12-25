package app.oengus.adapter.jpa.mapper;

import app.oengus.adapter.jpa.entity.MarathonDiscordSettings;
import app.oengus.domain.marathon.DiscordSettings;
import org.mapstruct.*;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedSourcePolicy = ReportingPolicy.ERROR,
    unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface MarathonDiscordSettingsJPAMapper {
    @Mapping(target = "marathonId", source = "id")
    @BeanMapping(ignoreUnmappedSourceProperties = { "marathon" })
    DiscordSettings toDomain(MarathonDiscordSettings entity);

    @Mapping(target = "marathon", ignore = true)
    @InheritInverseConfiguration(name = "toDomain")
    MarathonDiscordSettings fromDomain(DiscordSettings settings);

}
