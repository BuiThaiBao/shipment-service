package vn.vti.dtn2504.shipmentservice.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class OrderDataDto {
    private String orderId;
    private Long userId;
    private String address;
    private String fullName;
    private String phoneNumber;
    private BigDecimal totalPrice;
    private String orderStatus;
    private List<OrderItemDto> orderItems;
}
