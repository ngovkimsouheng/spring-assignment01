package co.istad.souheng.springassignment01.assignment1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CoffeeController {
    private final List<MyCoffee> myCoffeeList;

    public CoffeeController(List<MyCoffee> myCoffeeList) {
        this.myCoffeeList = myCoffeeList;
    }

    @GetMapping("/api/coffees")
    public List<MyCoffee>   getMyCoffee() {
   return  myCoffeeList;
    }

}
