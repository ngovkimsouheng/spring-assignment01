package co.istad.souheng.springassignment01.assignment1;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class MyCoffee {
    private Integer code;
    private String name;
    private Double price;
    private Boolean isAvailable;
}
