package dev.trajano.event_ticketing.mapper;

import dev.trajano.event_ticketing_platform.database.model.Order;
import dev.trajano.event_ticketing_platform.database.model.Ticket;
import dev.trajano.event_ticketing_platform.database.model.User;
import dev.trajano.event_ticketing_platform.dto.order.OrderRequest;
import dev.trajano.event_ticketing_platform.dto.order.OrderResponse;
import dev.trajano.event_ticketing_platform.dto.order.TicketResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "buyer", source = "buyer")
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdDateTime", ignore = true)
    @Mapping(target = "expirationDateTime", ignore = true)
    @Mapping(target = "tickets", ignore = true)
    Order toEntity(User buyer, OrderRequest request);

    OrderResponse toResponse(Order order);

    @Mapping(target = "sectorId", source = "sector.id")
    @Mapping(target = "sectorName", source = "sector.name")
    TicketResponse toTicketResponse(Ticket ticket);
}