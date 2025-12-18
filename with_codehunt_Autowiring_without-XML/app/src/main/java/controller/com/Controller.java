package controller.com;

import employee.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ser.service.MyService;

@Component
public class Controller {
    // field injectiom
    @Autowired
    private MyService myservice;

    public String dopost(Employee empbean) {

        return myservice.add(empbean);

    }
}
