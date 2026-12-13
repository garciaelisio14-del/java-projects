import java.util.regex.Pattern;

public class E002 {
    private static final String REGEX = ":";
    private static final String INPUT = "ONE:TWO:THREES";

    public static void main(String[] args) {

        Pattern pat = Pattern.compile(REGEX);
        String[] itens = pat.split(INPUT);

        for ( String it : itens){
            System.out.println(it);
        }
    }
}
