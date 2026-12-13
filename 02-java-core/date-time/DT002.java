import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DT002 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define o formato esperado
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.print("Digite a data de nascimento (formato yyyy-MM-dd): ");
        String input = scanner.nextLine();

        // Converte a string para LocalDate
        LocalDate dateBirth = LocalDate.parse(input, formatter);
        LocalDate firstBirth = dateBirth.plusYears(18);

        System.out.println("Data de maioridade: " + firstBirth);

        scanner.close();
    }
}

