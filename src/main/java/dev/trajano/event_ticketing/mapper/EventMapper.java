package dev.trajano.event_ticketing.mapper;


import dev.trajano.event_ticketing_platform.database.model.Event;
import dev.trajano.event_ticketing_platform.database.model.User;
import dev.trajano.event_ticketing_platform.dto.event.EventRequest;
import dev.trajano.event_ticketing_platform.dto.event.EventResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = TicketSectorMapper.class)
public interface EventMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dateCreated", ignore = true)
    @Mapping(target = "sectors", ignore = true)
    @Mapping(target = "organizer", source = "organizer")
    @Mapping(target = "name", source = "request.name")
    @Mapping(target = "description", source = "request.description")
    @Mapping(target = "local", source = "request.local")
    @Mapping(target = "startDateTime", source = "request.startDateTime")
    @Mapping(target = "endDateTime", source = "request.endDateTime")
    @Mapping(target = "capacityTotal", source = "request.capacityTotal")
    Event toEntity(User organizer, EventRequest request);

    @Mapping(target = "organizer", source = "event.organizer.name")
    @Mapping(target = "sectors", source = "event.sectors")
    EventResponse toResponse(Event event);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "organizer", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dateCreated", ignore = true)
    @Mapping(target = "sectors", ignore = true)
    void updateEntityFromRequest(EventRequest request, @MappingTarget Event event);
}