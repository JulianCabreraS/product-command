package com.jcabrera.course.springcloud.kafka.command.handlers;

import com.jcabrera.course.springcloud.kafka.command.models.Command;
import com.jcabrera.course.springcloud.kafka.command.models.dto.ProductDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class ProductCommandConsumer {

    private static final Logger log = LoggerFactory.getLogger(ProductCommandConsumer.class);
    @Bean
    public Consumer<Command<ProductDto>> handlerCommands() {
        return cmd ->{
            log.info("Received command: type={},body={}", cmd.type(), cmd.body());
        };
    }
}
