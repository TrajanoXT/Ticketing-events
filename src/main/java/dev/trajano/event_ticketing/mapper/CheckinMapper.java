package dev.trajano.event_ticketing.mapper;

import dev.trajano.event_ticketing_platform.database.model.Checkin;
import dev.trajano.event_ticketing_platform.dto.checkin.CheckinResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CheckinMapper {

    @Mapping(target = "ticketId", source = "ticket.id")
    @Mapping(target = "holderName", source = "ticket.holderName")
    @Mapping(target = "sectorName", source = "ticket.sector.name")
    @Mapping(target = "entryGate", source = "entryGate")
    @Mapping(target = "checkinDateTime", source = "dateTime")
    CheckinResponse toResponse(Checkin checkin);
}