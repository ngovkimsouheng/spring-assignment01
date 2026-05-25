package co.istad.souheng.springassignment01.assignment1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class CoffeeConfiguration {
    @Bean
    public MyCoffee coffee1() {
        MyCoffee myCoffee = new MyCoffee();
        myCoffee.setName("Coffee1");
        myCoffee.setPrice(1.99);
        myCoffee.setCode(1001);
        myCoffee.setIsAvailable(true);
        return myCoffee;
    }

    @Bean
    public MyCoffee coffee2() {
        MyCoffee myCoffee = new MyCoffee();
        myCoffee.setName("Coffee2");
        myCoffee.setPrice(2.99);
        myCoffee.setCode(1002);
        myCoffee.setIsAvailable(true);
        return myCoffee;
    }

    @Bean
    public MyCoffee coffee3() {
        MyCoffee myCoffee = new MyCoffee();
        myCoffee.setName("Coffee3");
        myCoffee.setPrice(4.99);
        myCoffee.setCode(1003);
        myCoffee.setIsAvailable(true);
        return myCoffee;
    }

    @Bean
    public List<MyCoffee> getMyCoffee(MyCoffee coffee1, MyCoffee coffee2, MyCoffee coffee3) {
        List<MyCoffee> myCoffeeList = new ArrayList<>();
        myCoffeeList.add(coffee1);
        myCoffeeList.add(coffee2);
        myCoffeeList.add(coffee3);
        return myCoffeeList;
    }


}
