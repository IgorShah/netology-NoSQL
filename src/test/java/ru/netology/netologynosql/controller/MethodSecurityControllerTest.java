package ru.netology.netologynosql.controller;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class MethodSecurityControllerTest {

    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext context;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(springSecurity())
                .build();
    }

    @Test
    void readEndpointShouldAllowReadRole() throws Exception {
        mockMvc.perform(get("/api/method-security/read")
                        .with(user("reader").roles("READ")))
                .andExpect(status().isOk())
                .andExpect(content().string("Available for READ role"));
    }

    @Test
    void writeEndpointShouldAllowWriteRole() throws Exception {
        mockMvc.perform(get("/api/method-security/write")
                        .with(user("writer").roles("WRITE")))
                .andExpect(status().isOk())
                .andExpect(content().string("Available for WRITE role"));
    }

    @Test
    void manageEndpointShouldAllowDeleteRole() throws Exception {
        mockMvc.perform(get("/api/method-security/manage")
                        .with(user("deleter").roles("DELETE")))
                .andExpect(status().isOk())
                .andExpect(content().string("Available for WRITE or DELETE role"));
    }

    @Test
    void profileEndpointShouldAllowOnlyMatchingUsername() throws Exception {
        mockMvc.perform(get("/api/method-security/profile")
                        .param("username", "reader")
                        .with(user("reader").roles("READ")))
                .andExpect(status().isOk())
                .andExpect(content().string("Access granted for reader as authenticated user reader"));
    }

    @Test
    void profileEndpointShouldForbidDifferentUsername() throws Exception {
        mockMvc.perform(get("/api/method-security/profile")
                        .param("username", "writer")
                        .with(user("reader").roles("READ")))
                .andExpect(status().isForbidden());
    }
}
