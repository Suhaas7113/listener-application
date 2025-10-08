package com.example.consumer.listener;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.example.consumer.model.Student;

@Component
public class Listener {
    @JmsListener(destination = "studentdemo-topic", containerFactory ="topicJmsListenerContainerFactory")
    public void receiveData(Student student){
        System.out.println("Hello World");
        System.out.println("Received Message from producer : "+ student.getName());
    }
}
