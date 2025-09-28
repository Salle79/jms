package potatoe.salle.spring.controller;

import jakarta.jms.JMSException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import potatoe.salle.spring.dto.SendRequest;
import potatoe.salle.spring.dto.SendResponse;
import potatoe.salle.spring.service.QueueMessagingServiceClassic;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/send")
public class SendController {

    private final QueueMessagingServiceClassic svc;

    public SendController(QueueMessagingServiceClassic svc) {
        this.svc = svc;
    }

    @PostMapping("/message")
    public ResponseEntity<SendResponse> send(@RequestBody @Valid SendRequest req) throws JMSException {
        svc.send(req.body());
        return ResponseEntity.ok(new SendResponse("queued"));
    }
}
