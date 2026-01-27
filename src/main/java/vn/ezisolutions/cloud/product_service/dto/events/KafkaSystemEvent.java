package vn.ezisolutions.cloud.product_service.dto.events;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class KafkaSystemEvent<T> {
    protected String name;
    protected T payload;
}
