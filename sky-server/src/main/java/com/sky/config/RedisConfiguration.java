package com.sky.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.sky.json.JacksonObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnSingleCandidate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
@Slf4j
public class RedisConfiguration {
    @Bean
    @ConditionalOnSingleCandidate(RedisConnectionFactory.class)
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        log.info("RedisTemplate初始化");
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
        // 设置连接工厂
        redisTemplate.setConnectionFactory(redisConnectionFactory);

        // 字符串序列化器：用于 key 和 hashKey，保证 Redis 中的键是可读的字符串
        StringRedisSerializer stringSer = new StringRedisSerializer();

        // JSON序列化器：复用项目统一的 JacksonObjectMapper，支持 LocalDateTime/LocalDate/LocalTime
        JacksonObjectMapper objectMapper = new JacksonObjectMapper();
        // 开启默认类型信息（序列化时写入 @class 字段），反序列化时才能还原成原来的类型
        objectMapper.activateDefaultTyping(LaissezFaireSubTypeValidator.instance,
                ObjectMapper.DefaultTyping.NON_FINAL, JsonTypeInfo.As.PROPERTY);
        GenericJackson2JsonRedisSerializer jsonSer = new GenericJackson2JsonRedisSerializer(objectMapper);

        // 设置键的序列化器
        redisTemplate.setKeySerializer(stringSer);
        // 设置哈希键的序列化器
        redisTemplate.setHashKeySerializer(stringSer);
        // 设置值和哈希值的序列化器（均使用JSON）
        redisTemplate.setValueSerializer(jsonSer);
        redisTemplate.setHashValueSerializer(jsonSer);
        // 初始化RedisTemplate
        redisTemplate.afterPropertiesSet();
        return redisTemplate;
    }
}
