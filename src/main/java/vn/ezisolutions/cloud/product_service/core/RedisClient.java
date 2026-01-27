package vn.ezisolutions.cloud.product_service.core;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RedisClient {

    @Autowired
    RedisTemplate<String, String> redisTemplate;
    @Autowired
    ObjectMapper mapper;


    public @Nullable String get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    public String get(String key, String defaultValue) {
        String value = redisTemplate.opsForValue().get(key);
        return value != null ? value : defaultValue;
    }

    public @Nullable <T> T getObject(String key, Class<T> objectType) throws JsonProcessingException {
        String value = get(key);
        if (value == null) {
            return null;
        }
        return mapper.readValue(value, objectType);
    }

    public void set(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }

    public void set(String key, String value, long seconds) {
        redisTemplate.opsForValue().set(key, value, Duration.ofSeconds(seconds));
    }


    public <T> void setObject(String key, T object) throws JsonProcessingException {
        redisTemplate.opsForValue().set(key, mapper.writeValueAsString(object));
    }

    public <T> void setObject(String key, T object, long seconds) throws JsonProcessingException {
        redisTemplate.opsForValue().set(key, mapper.writeValueAsString(object), Duration.ofSeconds(seconds));
    }
}
