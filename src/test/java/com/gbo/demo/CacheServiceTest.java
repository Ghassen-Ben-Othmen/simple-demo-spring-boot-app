package com.gbo.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class CacheServiceTest {

  @Test
  void testPutAndGetValue() throws Exception {
    CacheService cacheService = new   CacheService();
    cacheService.put("key1", "value1");

    String value = cacheService.get("key1");
    assertEquals("value1", value);
  }

  @Test
  void thrwsErrorWhenKeyNotFound() {
    CacheService cacheService = new CacheService();

    Exception ex =
        assertThrows(
            Exception.class,
            () -> {
              cacheService.get("nonExistingKey");
            });

    assertEquals(ex.getMessage(), "Key not found in cache");
  }
}
