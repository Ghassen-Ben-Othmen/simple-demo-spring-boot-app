package com.gbo.demo;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(CacheController.class)
public class CacheControllerTest {

    @MockitoBean
    CacheService cacheService;

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void testGetValue() throws Exception {
        when(cacheService.get("testkey")).thenReturn("testvalue");

        mockMvc.perform(get("/cache/testkey"))
                .andExpect(status().isOk())
                .andExpect(content().string("testvalue"));
    }

    @Test
    void testAddValue() throws Exception {
        CacheEntry entry = new CacheEntry();
        entry.setKey("testkey");
        entry.setValue("testvalue");

        String content = objectMapper.writeValueAsString(entry);

        mockMvc.perform(post("/cache").contentType(MediaType.APPLICATION_JSON).content(content))
                .andExpect(status().isCreated());

        verify(cacheService, times(1)).put("testkey", "testvalue");
    }

}
