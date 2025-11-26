package vn.vti.dtn2504.shipmentservice.service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.vti.dtn2504.shipmentservice.dto.request.OrderDataDto;
import vn.vti.dtn2504.shipmentservice.dto.request.OrderEventRequest;
import vn.vti.dtn2504.shipmentservice.dto.request.OrderItemDto;
import vn.vti.dtn2504.shipmentservice.entity.Shipment;
import vn.vti.dtn2504.shipmentservice.entity.ShipmentItem;
import vn.vti.dtn2504.shipmentservice.repository.ShipmentItemRepository;
import vn.vti.dtn2504.shipmentservice.repository.ShipmentRepository;
import vn.vti.dtn2504.shipmentservice.service.GetOrderService;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class GetOrderServiceImpl implements GetOrderService {

    private final ShipmentRepository shipmentRepository;
    private final ShipmentItemRepository shipmentItemRepository;

    @Override
    @Transactional
    public void getOrderEvent(OrderEventRequest request) {
        log.info("Received order event: {}", request);

        OrderDataDto data = request.getParam();

        if (data == null) {
            log.error("Critical Error: Received request but 'param' is NULL. Check Mall Service or DTO field name.");
            log.error("Received request content: {}", request);
            return;
        }

        log.info("Processing order data: {}", data);

        Shipment shipment = Shipment.builder()
                .orderId(data.getOrderId())
                .userId(data.getUserId())
                .address(data.getAddress())
                .fullName(data.getFullName())
                .phoneNumber(data.getPhoneNumber())
                .totalPrice(data.getTotalPrice())
                .status(data.getOrderStatus())
                .build();

        Shipment savedShipment = shipmentRepository.saveAndFlush(shipment);
        log.info("Saved shipment with ID: {}", savedShipment.getId());

        List<OrderItemDto> items = data.getOrderItems();

        if (items != null && !items.isEmpty()) {
            List<ShipmentItem> shipmentItems = new ArrayList<>();

            for (OrderItemDto itemDto : items) {
                log.debug("Processing order item: {}", itemDto);
                ShipmentItem shipmentItem = ShipmentItem.builder()
                        .shipment(savedShipment)
                        .productName(itemDto.getProducts().getName())
                        .quantity(itemDto.getQuantity())
                        .price(itemDto.getPrice())
                        .note(itemDto.getProducts().getNote())
                        .build();
                shipmentItems.add(shipmentItem);
            }

            shipmentItemRepository.saveAll(shipmentItems);
            log.info("Saved {} shipment items for shipment ID: {}", shipmentItems.size(), savedShipment.getId());
        } else {
            log.warn("No order items found for shipment ID: {}", savedShipment.getId());
        }
    }
}
