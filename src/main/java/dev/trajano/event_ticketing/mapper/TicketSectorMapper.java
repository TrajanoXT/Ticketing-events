package dev.trajano.event_ticketing.mapper;

import dev.trajano.event_ticketing_platform.database.model.Event;
import dev.trajano.event_ticketing_platform.database.model.TicketSector;
import dev.trajano.event_ticketing_platform.dto.ticket_sector.TicketSectorRequest;
import dev.trajano.event_ticketing_platform.dto.ticket_sector.TicketSectorResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TicketSectorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "quantityAvailable", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "event", source = "event")
    @Mapping(target = "batchNumber", ignore = true)
    @Mapping(target = "name", source = "request.name")
    @Mapping(target = "price", source = "request.price")
    @Mapping(target = "quantityTotal", source = "request.quantityTotal")
    @Mapping(target = "discountType", source = "request.discountType")
    TicketSector toEntity(Event event, TicketSectorRequest request);

    @Mapping(target = "eventId", source = "event.id")
    TicketSectorResponse toResponse(TicketSector sector);
}