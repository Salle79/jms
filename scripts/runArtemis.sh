docker run -d --name mycontainer \
  -e ARTEMIS_USER=admin \
  -e ARTEMIS_PASSWORD=admin \
  -p 61616:61616 \
  -p 8161:8161 \
  apache/activemq-artemis:latest-alpine
