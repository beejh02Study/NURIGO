package com.nurigo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.jdbc.core.JdbcTemplate;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class BackendApplicationTests {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private RedisConnectionFactory redisConnectionFactory;

    @Test
    void contextLoads() {
    }

    @Test
    void postgisCalculatesDistance() {
        Double distance = jdbcTemplate.queryForObject(
                """
                SELECT ST_Distance(
                    ST_MakePoint(0, 0),
                    ST_MakePoint(3, 4)
                )
                """,
                Double.class
        );

        assertEquals(5.0, distance);
    }

    @Test
    void redisRespondsToPing() {
        try (RedisConnection connection
                = redisConnectionFactory.getConnection()) {

            assertEquals("PONG", connection.ping());
        }
    }
}
