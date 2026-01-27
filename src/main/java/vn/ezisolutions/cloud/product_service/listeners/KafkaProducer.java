package vn.ezisolutions.cloud.product_service.listeners;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducer.class);

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    @Autowired
    private ObjectMapper mapper;

    public void sendMessage(String topic, String key, Object message) throws JsonProcessingException {
        String msgStr = this.mapper.writeValueAsString(message);
        logger.info(String.format("Send key %s to topic %s message: %s", key, topic, msgStr));
        this.kafkaTemplate.send(topic, key, msgStr);
    }
}
