package vn.vti.dtn2504.shipmentservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.vti.dtn2504.shipmentservice.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
}
