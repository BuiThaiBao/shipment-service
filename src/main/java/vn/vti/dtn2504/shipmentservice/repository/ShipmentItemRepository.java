package vn.vti.dtn2504.shipmentservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.vti.dtn2504.shipmentservice.entity.ShipmentItem;

public interface ShipmentItemRepository extends JpaRepository<ShipmentItem,Long> {
}
