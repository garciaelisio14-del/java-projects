import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Map001 {
    public static void main(String[] args) {
        Map<String, Morador> mapa = new LinkedHashMap<>();

        Morador.adicionarMorador(mapa);
        Morador.imprimirMoradores(mapa);

        mapa.entrySet()
                .stream()
                .collect(Collectors.partitioningBy( s -> s.getValue().getCodigoPostal() > 1000));

    }
}
