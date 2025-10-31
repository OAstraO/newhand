package cn.fvti.springboot8.controller;

import cn.fvti.springboot8.pojo.User;
import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//控制器返回json数据
public class RabbitmqController {
    @Autowired
    private AmqpAdmin amqpAdmin;//自动注入ampq管理者对象
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @RequestMapping("/createExchange")//自定义接口用于生成交换器和队列
    public String createExchange() {
        amqpAdmin.declareExchange(new FanoutExchange("yjs3_exchange"));//生成交换器
        amqpAdmin.declareQueue(new Queue("yjs3_queue_email"));//生成一个邮件队列
        amqpAdmin.declareQueue(new Queue("yjs3_queue_sms"));//生成一个消息队列
        amqpAdmin.declareBinding(new Binding("yjs3_queue_email",Binding.DestinationType.QUEUE,"yjs3_exchange","",null));
        amqpAdmin.declareBinding(new Binding("yjs3_queue_sms",Binding.DestinationType.QUEUE,"yjs3_exchange","",null));
        return "成功生成一个fanout交换器和两个队列" ;

    }
    @RequestMapping("/publishMessage")//定义一个发送消息的接口
    public String publishMessage(){
        User user=new User();
        user.setId(1);
        user.setUsername("ll");
        rabbitTemplate.convertAndSend("yjs3_exchange","",user);
        return "成功发送一位同学的信息到交换器中";
    }
    @RequestMapping("/publishMessage2")//定义一个发送消息的接口
    public String publishMessage2(){
        User user=new User();
        user.setId(2);
        user.setUsername("yjh");
        rabbitTemplate.convertAndSend("hotel_exchange","",user);
        return "成功发送一位同学的信息到交换器中";
    }
    @RequestMapping("/publishMessage3")//定义一个发送消息的接口
    public String publishMessage3(){
        User user=new User();
        user.setId(3);
        user.setUsername("zxt");
        rabbitTemplate.convertAndSend("fvti_exchange","",user);
        return "成功发送一位同学的信息到交换器中";
    }
    @RequestMapping("/routingMessage")//定义一个发送消息的接口
    public String routingMessage3(){
        User user=new User();
        user.setId(8);
        user.setUsername("wwl");
        rabbitTemplate.convertAndSend("23yjs_exchange","three_key",user.toString());
        return "成功发送一位同学的信息到交换器中";
    }
}
