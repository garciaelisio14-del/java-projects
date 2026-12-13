import java.io.Console;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {
        Console console = System.console();
        if( console == null ){
            System.out.println(" No console ");
            System.exit(1);
        }
        while(true){
            Pattern pat = Pattern.compile(console.readLine(" Entrar seu regex  : "));
            Matcher mat = pat.matcher(console.readLine(" Entrar com a string de pesquisa :"));
            boolean found = false;

            while (mat.find()){
                console.format("I found the text" + " \"%s\" starting at " + "index %d and ending at index %d.%n",mat.group(),mat.start(),mat.end());
                found = true;
            }
            if ( !found ){
                console.format(" No match found.%n");
            }
        }
    }
}