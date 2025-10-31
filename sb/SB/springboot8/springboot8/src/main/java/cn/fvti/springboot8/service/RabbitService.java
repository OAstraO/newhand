package cn.fvti.springboot8.service;
import cn.fvti.springboot8.pojo.User;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitService {
    @RabbitListener(queues = "yjs3_queue_email")//监听邮件队列
    public  void pushConsumeEmail(Message message){
        byte[]body=message.getBody();//从消息中取得字节数组
        String str=new String(body);//用这个字节数组重新拼接成字符串
        System.out.println("从邮件队列中接收到消息"+str);
    }
    //监听短信队列yjs3_queue_sms,输出信息
    @RabbitListener(queues = "yjs3_queue_sms")//监听邮件队列
    public  void pushConsumeSms(Message message){
        byte[]body=message.getBody();//从消息中取得字节数组
        String str=new String(body);//用这个字节数组重新拼接成字符串
        System.out.println("从短信队列中接收到消息"+str);
    }
    @RabbitListener(queues = "hotel_queue_commom")//监听邮件队列
    public  void pushConsumeCommon(Message message){
        byte[]body=message.getBody();//从消息中取得字节数组
        String str=new String(body);//用这个字节数组重新拼接成字符串
        System.out.println("从common队列中接收到消息"+str);
    }
    @RabbitListener(queues = "hotel_queue_vip")//监听邮件队列
    public  void pushConsumeVip(Message message){
        byte[]body=message.getBody();//从消息中取得字节数组
        String str=new String(body);//用这个字节数组重新拼接成字符串
        System.out.println("从vip队列中接收到消息"+str);
    }
    @RabbitListener(bindings= @QueueBinding(
            value = @Queue("fvti_queue_info"),
            exchange = @Exchange(value = "fvti_exchange",type = "fanout")))
    public void psubComsumer(User user){
        System.out.println("接收到信息工程学院的信息"+user);
    }
//    具体发送某个队列
//    1班
    @RabbitListener(bindings= @QueueBinding(
        value = @Queue("one_class"),
        exchange = @Exchange(value = "23yjs_exchange",type = "direct"),
            key="one_key"))

    public void routingComsumer1(String message){
    System.out.println("接收到信息工程学院23yjs1班同学的信息"+message);
}
//2班
    @RabbitListener(bindings= @QueueBinding(
            value = @Queue("two_class"),
            exchange = @Exchange(value = "23yjs_exchange",type = "direct"),
            key="two_key"))

    public void routingComsumer2(String message){
        System.out.println("接收到信息工程学院23yjs2班同学的信息"+message);
    }
//    3班
    @RabbitListener(bindings= @QueueBinding(
            value = @Queue("three_class"),
            exchange = @Exchange(value = "23yjs_exchange",type = "direct"),
            key="three_key"))

    public void routingComsumer3(String message){
        System.out.println("接收到信息工程学院23yjs3班同学的信息"+message);
    }
}
