package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.HashMap;
import java.util.Map;

@SpringBootTest
@RunWith(SpringRunner.class)
public class RabbitmqTest {

    @Autowired
    private RabbitTemplate rabbitmqListener;

    @Test
    public void test() {
        rabbitmqListener.convertAndSend("simple", "hello world");
    }

    @Test
    public void testWorkQueue() throws InterruptedException {
        String queue = "work.queue";
        String message = "hello world";
        for (int i = 0; i < 50; i++) {
            rabbitmqListener.convertAndSend(queue, message + i);
            Thread.sleep(50);
        }
    }

    @Test
    public void testFanoutQueue() throws InterruptedException {
        String exchange = "fanoutExchange";
        String message = "hello everyone";

            rabbitmqListener.convertAndSend(exchange,"",message);

    }


    @Test
    public void testDirectExchangeRed(){
        rabbitmqListener.convertAndSend("directExchange","red","redmessage");
    }

    @Test
    public void testDirectExchangeBlue(){
        rabbitmqListener.convertAndSend("directExchange","blue","bluemessage");
    }

    @Test
    public void testDirectExchangeYellow(){
        rabbitmqListener.convertAndSend("directExchange","yellow","Yellowmessage");
    }

    @Test
    public void testDirectExchange1(){
        rabbitmqListener.convertAndSend("directExchange","red","redmessage");
    }

    @Test
    public void testDirectExchange2(){
        rabbitmqListener.convertAndSend("directExchange","blue","bluemessage");
    }

    @Test
    public void testDirectExchange3(){
        rabbitmqListener.convertAndSend("directExchange","yellow","Yellowmessage");
    }

    @Test
    public void testTopicExchange1(){
        rabbitmqListener.convertAndSend("topicExchage","chain.news","china.news.wmessage");
    }

    @Test
    public void testTopicExchange2(){
        rabbitmqListener.convertAndSend("topicExchage","chain.yel","Yellowmessage");
    }

    @Test
    public void testTopicExchange3(){
        Map<Integer,String> map = new HashMap<>();
        map.put(0,"历史");
        rabbitmqListener.convertAndSend("simple",map);
    }
}
