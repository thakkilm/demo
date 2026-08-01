package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @Test
    void homeReturnsHelloWorld() {
        assertThat(mvc.get().uri("/"))
                .hasStatusOk()
                .hasBodyTextEqualTo("Hello World!");
    }

    @Test
    void helloWithNameReturnsGreeting() {
        assertThat(mvc.get().uri("/hello").param("name", "Mahesh"))
                .hasStatusOk()
                .hasBodyTextEqualTo("Hello, Mahesh!");
    }

}
