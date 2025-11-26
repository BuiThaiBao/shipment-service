package vn.vti.dtn2504.shipmentservice.dto.request;

import lombok.Data;

@Data
public class OrderEventRequest {
    private String sendTo;
    private String message;
    private String title;
    private String templateCode;
    private OrderDataDto param;
}
