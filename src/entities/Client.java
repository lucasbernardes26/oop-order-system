package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Client {
    private String name;
    private String email;
    private LocalDate birthDate;

    public Client(){

    }

    public Client(String name, String email, LocalDate birthDate) {
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getBirthDateFormatted(){
        return birthDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Client name: ").append(name);
        sb.append(" (").append(getBirthDateFormatted()).append(")");
        sb.append(" - ").append(email);
        return sb.toString();
    }
}
