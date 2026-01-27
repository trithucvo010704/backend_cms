package vn.ezisolutions.cloud.product_service.configs.mongodb;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.mongodb.autoconfigure.MongoProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;
import org.springframework.data.mongodb.core.convert.DefaultDbRefResolver;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
        basePackages = {"vn.ezisolutions.cloud.product_service.repositories.chat_server"},
        mongoTemplateRef = ChatServerDbConfig.MONGO_TEMPLATE
)
public class ChatServerDbConfig {
    protected static final String MONGO_TEMPLATE = "chatServerMongoTemplate";

    @Bean(name = "chatServerDBProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb.chatserver")
    public MongoProperties getChatServerProps() {
        return new MongoProperties();
    }


    @Bean(name = "chatServerMongoTemplate")
    public MongoTemplate chatServerMongoTemplate(@Qualifier("chatServerMongoDatabaseFactory") MongoDatabaseFactory factory,
                                                 MongoMappingContext mongoMappingContext) {
        MappingMongoConverter converter = new MappingMongoConverter(new DefaultDbRefResolver(factory), mongoMappingContext);
        converter.afterPropertiesSet();
        return new MongoTemplate(factory, converter);
    }

    @Bean
    public MongoDatabaseFactory chatServerMongoDatabaseFactory(@Qualifier("chatServerDBProperties") MongoProperties mongo) {
        return new SimpleMongoClientDatabaseFactory(
                mongo.getUri()
        );
    }
}