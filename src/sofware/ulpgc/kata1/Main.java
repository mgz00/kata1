package sofware.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person jose = new Person("Jose", LocalDate.of(2005, 4, 4));
        System.out.println(jose);
    }
}
