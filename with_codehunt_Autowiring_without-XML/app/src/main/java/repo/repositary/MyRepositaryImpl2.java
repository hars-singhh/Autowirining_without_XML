package repo.repositary;

import employee.Employee;
import org.springframework.stereotype.Component;

@Component("repo2")
public class MyRepositaryImpl2 implements Repositary{

    @Override
    public String add(Employee empbean) {
        return null;
    }
}
