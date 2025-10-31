package cn.fvti.springboot8.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration//配置类
public class RabbitConfig {
    @Bean //准备生成一个转换器对象，注入到spring框架中
    public MessageConverter messageConverter(){
        return new Jackson2JsonMessageConverter();
    }
    @Bean//生成对象，并且注入到spring框架中
    public Exchange createExchange(){
        return ExchangeBuilder.fanoutExchange("hotel_exchange").build();
    }
    @Bean
    public Queue hotel_queue_commom(){
        return new Queue("hotel_queue_commom");
    }
    @Bean
    public Queue hotel_queue_vip(){
        return new Queue("hotel_queue_vip");
    }
    @Bean
    public Binding bindingCommom(){
        return BindingBuilder.bind(hotel_queue_vip()).to(createExchange()).with("").noargs();
    }
}
