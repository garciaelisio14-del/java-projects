package Number.OperacoesBasicas;

public class Wrapper {
    public static void main(String[] args) {
        Double numeroDouble = 45.67;

        byte numeroByte = numeroDouble.byteValue();        // Converte para byte
        short numeroShort = numeroDouble.shortValue();      // Converte para short
        int numeroInt = numeroDouble.intValue();            // Converte para int
        long numeroLong = numeroDouble.longValue();         // Converte para long
        float numeroFloat = numeroDouble.floatValue();      // Converte para float
        double numeroDoubleConvertido = numeroDouble.doubleValue(); // Converte para double

        System.out.println("Byte: " + numeroByte);
        System.out.println("Short: " + numeroShort);
        System.out.println("Int: " + numeroInt);
        System.out.println("Long: " + numeroLong);
        System.out.println("Float: " + numeroFloat);
        System.out.println("Double: " + numeroDoubleConvertido);

    }
}
