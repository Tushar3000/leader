package com.leaderboard.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {
    @Bean
    public RedisTemplate<String,String> redisTemplate(RedisConnectionFactory connectionFactory)
    {
        RedisTemplate<String,String> temp=new RedisTemplate<>();
        temp.setConnectionFactory(connectionFactory);
        temp.setKeySerializer(new StringRedisSerializer());
        temp.setValueSerializer(new StringRedisSerializer());
        return temp;
    }
    
}
