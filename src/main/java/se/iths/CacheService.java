package se.iths;
// Hanterar cache, räknare och historik i Redis
import redis.clients.jedis.Jedis;
import redis.clients.jedis.params.SetParams;

public class CacheService {

    private final Jedis jedis;

    public CacheService(Jedis jedis) {
        this.jedis = jedis;
    }

    public void save(String key, String value) {

        jedis.set(key, value, SetParams.setParams().ex(300));
    }

    public String get(String key) {
        return jedis.get(key);
    }
}
