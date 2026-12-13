import java.io.Console;
import java.util.regex.Pattern;

public class E001 {
    public static void main(String[] args) {
        Console console = System.console();
        if( console == null ){
            System.out.println(" No console ");
            System.exit(1);
        }
        Pattern pat = Pattern.compile(console.readLine(" %n Enter your regex :"), Pattern.CASE_INSENSITIVE);
        pat = Pattern.compile(" [az]&", Pattern.MULTILINE | Pattern.UNIX_LINES);
        final int flags = Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
        pat = Pattern.compile(" aaa ", flags);

    }
}
