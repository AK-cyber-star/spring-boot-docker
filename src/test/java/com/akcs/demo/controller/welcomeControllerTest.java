package com.akcs.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@SpringBootTest
@AutoConfigureMockMvc
public class welcomeControllerTest {

    @Autowired MockMvc mockMvc;

    @Test
    public void itShouldReturnWelcomeTest() throws Exception{
        mockMvc.perform(get("/api/v1/welcome"))
                .andExpect(status().isOk());
    }
}
