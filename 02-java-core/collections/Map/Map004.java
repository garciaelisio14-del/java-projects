import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Map004 {
    public static void main(String[] args) {
        Name nameArray[] = { new Name("Elisio","Garcia"), new Name("Anilsa", "Juliana")};
        List<Name> nomes = Arrays.asList(nameArray);

        Collections.sort(nomes);
        System.out.println(nomes);
    }

}
