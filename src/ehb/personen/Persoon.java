package ehb.personen;

import java.time.LocalDate;

//Dient voor documentaitie van een classe
/**
 * @author Yass1
 * @version 1.0.0
 * This class represents a person, you can use this class to add a person
 *
 *
 **/

public class Persoon {

    private String name, surname;
    private LocalDate birthdate;

    /**
     * Create a person object
     * @param name the person's name as stated on his ID
     * @param surname The person's last name as stated on his ID
     * @param birthdate a LOCAL DATE containing the date of birth
     */

    public Persoon(String name, String surname, LocalDate birthdate) {
        this.name = name;
        this.surname = surname;
        this.birthdate = birthdate;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }


    /**
     *Calculate the age of the person, from the current year
     *@return the age
     **/
    public int getAge() {
        return LocalDate.now().getYear() - this.birthdate.getYear();
    }


    @Override
    public String toString() {
        return "Persoon{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", birthdate=" + birthdate +
                '}';
    }
}