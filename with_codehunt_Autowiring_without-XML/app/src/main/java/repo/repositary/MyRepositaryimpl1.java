package repo.repositary;

import employee.Employee;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("repo1")

//here repositary have two child so spring cant inject the object beacuse it dose not whuch one we have to inject

// to solve this problem we have to solution

// use @Primary in any one child

// or

// @Qualifier("myRepositaryimpl1") // exact bean name (case-sensitive)
// write this code where we have to inject the object in this case we want to inject the object service class
//@Primary

public class MyRepositaryimpl1 implements Repositary{

//    @Value("667")               //    if we want to add privitive data then we use @Value

    @Value("#{100*5}")            //SPEL   #{}             //    for mathematical expression

    private int testid;


    @Value("ABCS")                 //    for any string
    private String testname;


//    @Value("#{list}")             //    for adding any collection
      @Value("#{list[0]}")          // for specific index
    private List<String> testlist;

    @Override
    public String add(Employee empbean) {
        System.out.println(empbean+"saved succesfully  "+testid+" || "+testname+" || "+testlist);
        return "success1";
    }
}
