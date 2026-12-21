package org.example.courtcircuit.controller;

import org.example.courtcircuit.configuration.MainConfiguration;
import org.example.courtcircuit.configuration.WebSecurityConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(HelloWorldController.class)
@Import({MainConfiguration.class, WebSecurityConfiguration.class})
class HelloWorldControllerTests {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloDisplaysMessageInsideLayout() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(view().name("hello"))
                .andExpect(content().string(containsString("<title>Hello World</title>")))
                .andExpect(content().string(containsString("Hello World!")))
                .andExpect(content().string(containsString("Log in")));
    }

    @Test
    void helloIsTranslatedInFrench() throws Exception {
        mockMvc.perform(get("/hello").param("lang", "fr"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Bonjour le monde !")));
    }
}
