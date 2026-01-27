package vn.ezisolutions.cloud.product_service.configs.mongodb;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.mongodb.autoconfigure.MongoProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.ReactiveMongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;
import org.springframework.data.mongodb.core.convert.DefaultDbRefResolver;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@Configuration
@EnableMongoRepositories(
        basePackages = {"vn.ezisolutions.cloud.product_service.repositories.product"},
        mongoTemplateRef = ProductDbConfig.MONGO_TEMPLATE
)
public class ProductDbConfig {
    protected static final String MONGO_TEMPLATE = "productMongoTemplate";

    @Primary
    @Bean(name = "productDBProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb.product")
    public MongoProperties getProductProps() {
        return new MongoProperties();
    }


    @Primary
    @Bean(name = "productMongoTemplate")
    public MongoTemplate productMongoTemplate(@Qualifier("productMongoDatabaseFactory") MongoDatabaseFactory factory,
                                              MongoMappingContext mongoMappingContext) {
        MappingMongoConverter converter = new MappingMongoConverter(new DefaultDbRefResolver(factory), mongoMappingContext);
        converter.afterPropertiesSet();
        return new MongoTemplate(factory, converter);
    }

    @Primary
    @Bean
    public MongoDatabaseFactory productMongoDatabaseFactory(@Qualifier("productDBProperties") MongoProperties mongo) {
        return new SimpleMongoClientDatabaseFactory(
                mongo.getUri()
        );
    }
}
