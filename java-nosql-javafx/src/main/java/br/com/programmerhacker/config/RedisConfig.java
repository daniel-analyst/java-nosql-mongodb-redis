package br.com.programmerhacker.config;

import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

public class RedisConfig {

    private static final String HOST = "localhost";
    private static final int PORT = 6379;
    private static final int TIMEOUT = 1000;
    private static final int DATABASE = 0;

    private static JedisPool jedisPool;

    private RedisConfig() {}

    public static JedisPool getJedisPool() {
        if (jedisPool == null) {
            JedisPoolConfig jedisPoolConfig = new JedisPoolConfig();
            jedisPoolConfig.setTestOnBorrow(true);

            jedisPool = new JedisPool(jedisPoolConfig, HOST, PORT, TIMEOUT, null, DATABASE);
        }

        return jedisPool;
    }

}
