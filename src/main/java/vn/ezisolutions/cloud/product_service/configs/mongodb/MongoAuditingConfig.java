package vn.ezisolutions.cloud.product_service.configs.mongodb;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;

@Configuration
@EnableMongoAuditing
public class MongoAuditingConfig {
}