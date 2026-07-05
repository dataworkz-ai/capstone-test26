package com.dw.agentapp;

import com.dw.agentapp.config.EmbeddedSQL;
import com.dw.agentapp.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(classes = { CapstoneTest26App.class, JacksonConfiguration.class })
@EmbeddedSQL
public @interface IntegrationTest {
}
