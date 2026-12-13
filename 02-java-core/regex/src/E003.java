import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class E003 {
    private static final String REGEX = "\\bdog\\b";
    private static final String INPUT = "dog dogs doggs doggie doggies";

    public static void main(String[] args) {
        Pattern pat = Pattern.compile(REGEX);
        Matcher mat = pat.matcher(INPUT);

        int cont = 0;
        while(mat.find()){
            cont ++;
            System.out.println(" Match number " + cont + " sort(): " + mat.start() + " end() : " + mat.end() + " . ");
        }
    }


}
