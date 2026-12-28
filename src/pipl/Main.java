package pipl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Developer", 50000.00));
        people.add(new Student("Ringo", "Starr", 2.0));     // без стипендии
        people.add(new Student("Paul", "McCartney", 3.5));  // со стипендией

        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            // Locale.US - чтобы дробная часть печаталась через точку, а не запятую
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", person, person.getPaymentAmount());
        }
    }
}
