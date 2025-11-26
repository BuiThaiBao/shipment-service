package vn.vti.dtn2504.shipmentservice.listener;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import vn.vti.dtn2504.shipmentservice.dto.request.OrderEventRequest;
import vn.vti.dtn2504.shipmentservice.entity.Shipment;
import vn.vti.dtn2504.shipmentservice.repository.ShipmentRepository;
import vn.vti.dtn2504.shipmentservice.service.GetOrderService;

import java.math.BigDecimal;
import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class ShipmentListener {
    private final GetOrderService getOrderService;

    @RabbitListener(
            queues = "${queue.shipment.queue}"
    )
    public void receiveShipment(OrderEventRequest request){
        log.info("📦 Shipment Service nhận được đơn hàng mới!");
        getOrderService.getOrderEvent(request);

    }
}


