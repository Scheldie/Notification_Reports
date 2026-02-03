// package com.example.notification.controller;

// import com.example.notification.NotificationApplication;
// import com.example.notification.dto.request.EmailRequest;
// import com.example.notification.dto.request.SmsRequest;
// import com.example.notification.repository.EmailRepository;
// import com.example.notification.repository.SmsRepository;
// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.context.SpringBootTest;
// import org.springframework.boot.test.web.client.TestRestTemplate;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.test.context.ActiveProfiles;

// import static org.junit.jupiter.api.Assertions.assertEquals;

// @SpringBootTest(classes = NotificationApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
// @ActiveProfiles("test")
// class NotificationControllerIT {

//     @Autowired
//     private TestRestTemplate restTemplate;

//     @Autowired
//     private EmailRepository emailRepository;

//     @Autowired
//     private SmsRepository smsRepository;

//     @Test
//     void sendEmail_Success() {
//         EmailRequest request = new EmailRequest();
//         request.setTo("test@example.com");
//         request.setSubject("Test Subject");
//         request.setBody("Test Body");

//         ResponseEntity<Void> response = restTemplate.postForEntity(
//                 "/api/notifications/email", request, Void.class);

//         assertEquals(HttpStatus.OK, response.getStatusCode());
//         assertEquals(1, emailRepository.count());
//     }

//     @Test
//     void sendSms_Success() {
//         SmsRequest request = new SmsRequest();
//         request.setTo("+79123456789");
//         request.setMessage("Test SMS");

//         ResponseEntity<Void> response = restTemplate.postForEntity(
//                 "/api/notifications/sms", request, Void.class);

//         assertEquals(HttpStatus.OK, response.getStatusCode());
//         assertEquals(1, smsRepository.count());
//     }
// }
