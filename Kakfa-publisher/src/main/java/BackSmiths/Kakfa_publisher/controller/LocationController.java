package BackSmiths.Kakfa_publisher.controller;


import BackSmiths.Kakfa_publisher.model.DriverLocation;
import BackSmiths.Kakfa_publisher.service.locationupdateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LocationController {

    @Autowired
    private locationupdateService locationupdateService;

    @PostMapping("/updateLocation")
    public String updateLocation(@RequestBody  DriverLocation location){
        locationupdateService.updateLocation(location);
        return "location update published successfully";
    }

}
