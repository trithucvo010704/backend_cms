package vn.ezisolutions.cloud.product_service.configs.mongodb;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.mongodb.autoconfigure.MongoProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;
import org.springframework.data.mongodb.core.convert.DefaultDbRefResolver;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
        basePackages = {"vn.ezisolutions.cloud.product_service.repositories.hey_culi"},
        mongoTemplateRef = HeyCuliDbConfig.MONGO_TEMPLATE
)
public class HeyCuliDbConfig {

    protected static final String MONGO_TEMPLATE = "heyCuliMongoTemplate";

    @Bean(name = "heyCuliDBProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb.heyculi")
    public MongoProperties getHeyCuliProps() {
        return new MongoProperties();
    }

    @Bean(name = "heyCuliMongoTemplate")
    public MongoTemplate heyCuliMongoTemplate(@Qualifier("heyCuliMongoDatabaseFactory") MongoDatabaseFactory factory,
                                              MongoMappingContext mongoMappingContext) {
        MappingMongoConverter converter = new MappingMongoConverter(new DefaultDbRefResolver(factory), mongoMappingContext);
        converter.afterPropertiesSet();
        return new MongoTemplate(factory, converter);
    }

    @Bean(name = "heyCuliMongoDatabaseFactory")
    public MongoDatabaseFactory heyCuliMongoDatabaseFactory(@Qualifier("heyCuliDBProperties") MongoProperties mongo) throws Exception {
        return new SimpleMongoClientDatabaseFactory(
                mongo.getUri()
        );
    }

}