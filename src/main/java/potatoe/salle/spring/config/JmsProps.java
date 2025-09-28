package potatoe.salle.spring.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.jms")
public class JmsProps {

    private String queueName;
    private String topicName;        // 👈 add this
    private Long receiveTimeoutMs;

    public String queueName() { return queueName; }
    public void setQueueName(String queueName) { this.queueName = queueName; }

    public String topicName() { return topicName; }   // 👈 add this
    public void setTopicName(String topicName) { this.topicName = topicName; }

    public Long receiveTimeoutMs() { return receiveTimeoutMs; }
    public void setReceiveTimeoutMs(Long receiveTimeoutMs) { this.receiveTimeoutMs = receiveTimeoutMs; }
}
