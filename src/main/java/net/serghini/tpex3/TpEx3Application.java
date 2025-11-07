package net.serghini.tpex3;

import net.serghini.tpex3.configuration.RsaKeys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(RsaKeys.class)
public class TpEx3Application {

    public static void main(String[] args) {
        SpringApplication.run(TpEx3Application.class, args);
    }

}
