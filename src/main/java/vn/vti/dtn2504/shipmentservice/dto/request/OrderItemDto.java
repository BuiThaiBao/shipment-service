package vn.vti.dtn2504.shipmentservice.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemDto {
    private ProductDto products;
    private Integer quantity;
    private BigDecimal price;
}
