package com.dw.agentapp;

import com.dw.agentapp.config.CRLFLogConverter;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Optional;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class CapstoneTest26App {

  private static final Logger LOG = LoggerFactory.getLogger(CapstoneTest26App.class);

  public static void main(String[] args) {
    Environment env = SpringApplication.run(CapstoneTest26App.class, args).getEnvironment();
    logApplicationStartup(env);
  }

  private static void logApplicationStartup(Environment env) {
    String protocol = Optional.ofNullable(env.getProperty("server.ssl.key-store")).map(key -> "https").orElse("http");
    String applicationName = env.getProperty("spring.application.name");
    String serverPort = Optional.ofNullable(env.getProperty("local.server.port"))
      .orElse(Optional.ofNullable(env.getProperty("server.port")).orElse("8080"));
    String contextPath = Optional.ofNullable(env.getProperty("server.servlet.context-path"))
      .filter(StringUtils::isNotBlank)
      .orElse("/");
    String hostAddress = "localhost";
    try {
      hostAddress = InetAddress.getLocalHost().getHostAddress();
    } catch (UnknownHostException e) {
      LOG.warn("The host name could not be determined, using `localhost` as fallback");
    }
    LOG.info(
      CRLFLogConverter.CRLF_SAFE_MARKER,
      """

      ----------------------------------------------------------
      	Application '{}' is running! Access URLs:
      	Local: 		{}://localhost:{}{}
      	External: 	{}://{}:{}{}
      	Profile(s): 	{}
      ----------------------------------------------------------""",
      applicationName,
      protocol,
      serverPort,
      contextPath,
      protocol,
      hostAddress,
      serverPort,
      contextPath,
      env.getActiveProfiles().length == 0 ? env.getDefaultProfiles() : env.getActiveProfiles()
    );
  }
}
