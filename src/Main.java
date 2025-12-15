import ehb.personen.Persoon;

import java.time.LocalDate;

public  class Main {
    public static void main(String[] args) {

        System.out.println("Hello Worlllld");

        Persoon p1 = new Persoon("Yassine", "Schwetteger", LocalDate.parse("2005-10-06"));
        System.out.println(p1.getAge());

        p1.setSurname("Ozil");
        System.out.println("hey " + p1.getSurname());

        System.out.println(p1.getBirthdate());

    }
}
