package com.example.listener;

import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class RabbitmqListener {


    @RabbitListener(queues = "simple")
    public void listenerSimpleQueue(String message){
        System.out.println("监听到的消息：" + message);
    }

    @RabbitListener(queues = "work.queue")
    public void listenerWorkQueue1(String message) throws InterruptedException {
        System.out.println("监听到的消息：" + message);
        Thread.sleep(20);
    }

    @RabbitListener(queues = "work.queue")
    public void listenerWorkQueue2(String message) throws InterruptedException {
        System.err.println("监听到的消息---------：" + message);
        Thread.sleep(200);
    }


    @RabbitListener(queues = "fanoutQueue1")
    public void listenerFanoutExchange1(String message){
        System.out.println("监听到的消息 fanoutQueue1消费：" + message);
    }

    @RabbitListener(queues = "fanoutQueue2")
    public void listenerFanoutExchange2(String message){
        System.out.println("监听到的消息 fanoutQueue2消费：" + message);
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @org.springframework.amqp.rabbit.annotation.Queue(name = "directqueue1"),
            exchange = @Exchange(name ="directExchange"),
            key = {"red","blue"}
            ))
    public void listenerDirectExchage1(String message){
        System.out.println("direct交换机 消费queue1消息"+message);
    }

    @RabbitListener(bindings = @QueueBinding(
            exchange = @Exchange(name ="directExchange"),
            value = @org.springframework.amqp.rabbit.annotation.Queue(name = "directqueue2"),
            key = {"red","yellow"}
    ))
    public void listenerDirectExchage2(String message){
        System.out.println("direct交换机 消费queue2消息"+message);
    }

    @RabbitListener( bindings = @QueueBinding(
            value = @Queue("topicqueue1"),
            exchange = @Exchange(name = "topicExchage",type = ExchangeTypes.TOPIC),
            key = "chain.#"
    ))
    public void listenerTopicExchange1(String message){
        System.out.println("topic交换机，消费queue1消息");
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue("topicqueue2"),
            exchange = @Exchange(name = "topicExchage",type = ExchangeTypes.TOPIC),
            key = "#.news"
    ))
    public void listenerTopicExchange2(String message){
        System.out.println("topic交换机，消费queue2消息");
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue("topicqueue2"),
            exchange = @Exchange(name = "topicExchage",type = ExchangeTypes.TOPIC),
            key = "#.news"
    ))

    @RabbitListener(queues = "simple")
    public void listenerSimpleQueue2(Map<Integer,String> message){
        System.out.println("监听到的对象消息：" + message);
    }

}
