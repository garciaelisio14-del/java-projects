import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DT009 {
    //Parsing e Formating
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println(" Digite a data no formato (yyyy-MM-dd)");
        String in = entrada.nextLine();

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate date = LocalDate.parse(in,formatter);
            System.out.println(" Data digitada : " + date);
        }catch (DateTimeException exc){
            System.out.println(" Is not parsible! " + in);
            throw exc;

        }
        entrada.close();
    }
}
