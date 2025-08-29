package br.com.example.email_service.consumers;

import br.com.example.email_service.dtos.EmailDto;
import br.com.example.email_service.services.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {
    @Autowired
    private EmailService emailService;

    @RabbitListener(queues = "${broker.queue.email.name}")
    public void listenEmailQueue(@Payload EmailDto emailDto) {
        System.out.println("Received email: " + emailDto.emailTo());
        emailService.sendEmail(emailDto.emailTo(), emailDto.subject(), emailDto.text());
        System.out.println("Email sent successfully");
    }
}
