package BackSmiths.Kakfa_consumer.consumer;

import BackSmiths.Kakfa_consumer.model.DriverLocation;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class RiderLocationUpdate {


    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(topics = "${kafka.topic.driver-location}",groupId = "${spring.kafka.consumer.group-id}")
    public void consumeService(ConsumerRecord<String,String> record){

        try{
            String key= record.key();
            String value= record.value();
            DriverLocation location = objectMapper.readValue(value, DriverLocation.class);
            System.out.println("Got this uber id :" +location.getDriverId());
            System.out.println("Got this longitutude : "+location.getLongitude());

        } catch (JsonMappingException e) {
            throw new RuntimeException(e);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
