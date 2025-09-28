package potatoe.salle.spring.service;

import jakarta.jms.*;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import potatoe.salle.spring.config.JmsProps;

@Service
public class QueueMessagingServiceClassic {

    private final ConnectionFactory cf; // provided by spring-boot-starter-artemis
    private final JmsProps props;

    public QueueMessagingServiceClassic(ConnectionFactory cf, JmsProps props) {
        this.cf = cf;
        this.props = props;
    }

    /** Send one TextMessage using classic JMS (manual connection/session/producer). */
    public void send(String body) throws JMSException {
        try (Connection conn = cf.createConnection();
             Session session = conn.createSession(false, Session.AUTO_ACKNOWLEDGE)) {

            // createQueue/createTopic produces a *client-side reference* to a destination name.
            // It does NOT provision on the broker; the queue/topic must exist or auto-create must be enabled.
            Queue queue = session.createQueue(props.queueName());
            MessageProducer producer = session.createProducer(queue);

            TextMessage msg = session.createTextMessage(body);
            producer.send(msg);
        }
    }

    /** Pull one message from the queue (blocking up to configured timeout). */
    public String receiveOne() throws JMSException {
        try (Connection conn = cf.createConnection();
             Session session = conn.createSession(false, Session.AUTO_ACKNOWLEDGE)) {

            Queue queue = session.createQueue(props.queueName());
            MessageConsumer consumer = session.createConsumer(queue);
            conn.start(); // required before receive()

            long timeout = props.receiveTimeoutMs() != null ? props.receiveTimeoutMs() : 20000L;
            Message m = consumer.receive(timeout);

            if (m == null) return null;
            if (m instanceof TextMessage tm) return tm.getText();
            return m.toString();
        }
    }

    /** Example for topics (publish). */
    public void publishToTopic(String body) throws JMSException {
        try (Connection conn = cf.createConnection();
             Session session = conn.createSession(false, Session.AUTO_ACKNOWLEDGE)) {

            Topic topic = session.createTopic(props.topicName());
            MessageProducer producer = session.createProducer(topic);

            TextMessage msg = session.createTextMessage(body);
            producer.send(msg);
        }
    }

    /** Example for topics (pull once). For real use, prefer a durable async listener. */
    public String receiveFromTopicOnce() throws JMSException {
        try (Connection conn = cf.createConnection()) {
            // For durable, set a clientID before creating session/subscriber
            // conn.setClientID("MyClientId");

            Session session = conn.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Topic topic = session.createTopic(props.topicName());
            MessageConsumer consumer = session.createConsumer(topic);
            conn.start();

            long timeout = props.receiveTimeoutMs() != null ? props.receiveTimeoutMs() : 20000L;
            Message m = consumer.receive(timeout);

            session.close();
            if (m == null) return null;
            if (m instanceof TextMessage tm) return tm.getText();
            return m.toString();
        }
    }
}
