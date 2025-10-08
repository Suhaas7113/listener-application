package com.example.producer.service;

import org.springframework.context.annotation.Configuration;
import org.springframework.jms.core.JmsTemplate;

import com.example.producer.exception.RequestNotFoundException;
import com.example.producer.model.Student;
import com.example.producer.repository.StudentRepository;

@Configuration
public class StudentProducerService {
    public final JmsTemplate jmsTemplate;
    public final StudentRepository studentRepository;
    
    public StudentProducerService(JmsTemplate jmsTemplate, StudentRepository studentRepository){
        this.jmsTemplate = jmsTemplate;
        this.studentRepository = studentRepository;
    }

    public void sendMessagetoTopic(int id){
        Student result = studentRepository.findById(id)
                            .orElseThrow(() -> new RequestNotFoundException("Id not found"));
        jmsTemplate.convertAndSend("studentdemo-topic",result);
        System.out.println("Message received to producer : "+result);
    }
}
