package potatoe.salle.spring.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import potatoe.salle.spring.dto.ReceiveResponse;
import potatoe.salle.spring.service.QueueMessagingServiceClassic;

@RestController
@RequestMapping("/api/queue")
public class ReceiveController {

    private final QueueMessagingServiceClassic svc;

    public ReceiveController(QueueMessagingServiceClassic svc) {
        this.svc = svc;
    }

    @GetMapping("/receive")
    public ResponseEntity<ReceiveResponse> receive() throws Exception {
        String payload = svc.receiveOne();
        if (payload == null) {
            return ResponseEntity.ok(new ReceiveResponse("empty", null));
        }
        return ResponseEntity.ok(new ReceiveResponse("ok", payload));
    }
}
