package ser.service;


import employee.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import repo.repositary.Repositary;

@Component
public class Service implements MyService{

//    @Autowired
//    @Qualifier("repo2")     // field injection
    private Repositary repositary;

//    @Autowired
//    @Qualifier("repo1")
    public void setRepositary(Repositary repositary) {                // setter injection
        System.out.println("***************************");
        this.repositary = repositary;
    }

    @Autowired                   // constructor injection
    public Service(@Qualifier("repo1")  Repositary repositary){
        super();
        System.out.println("#################");
        this.repositary=repositary;
    }


    @Override
    public String add(Employee empbean) {
        return  repositary.add(empbean);

    }
}
