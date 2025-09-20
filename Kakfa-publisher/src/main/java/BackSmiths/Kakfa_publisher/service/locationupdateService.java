package BackSmiths.Kakfa_publisher.service;

import BackSmiths.Kakfa_publisher.model.DriverLocation;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class locationupdateService {

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${kafka.topic.driver-location}")
    private String topic;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void updateLocation(DriverLocation location) {
      try{
          String key =location.getDriverId();
          String value=objectMapper.writeValueAsString(location);
          kafkaTemplate.send(topic,key,value);
      }
      catch (Exception e){
          e.printStackTrace();
      }
    }
}
