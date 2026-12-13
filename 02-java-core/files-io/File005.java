import java.io.*;

public class File005 {

    static final String dataFile = "ElisioGarcia";
    static final double[] prices = {192.5, 122.4, 200.0, 223.90};
    static final int[] units = {23, 45, 90, 345};
    static final String[] descs = {
            "java dev",
            "java desktop",
            "java t-shirt",
            "java key chain"
    };

    public static void main(String[] args) throws IOException {

        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(dataFile)))) {
            for (int i = 0; i < prices.length; i++) {
                out.writeDouble(prices[i]);
                out.writeInt(units[i]);
                out.writeUTF(descs[i]);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao escrever no arquivo: " + e.getMessage());
        }


        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(dataFile)))) {
            System.out.println("Dados lidos do arquivo:");

            while (in.available() > 0) {
                double price = in.readDouble();
                int unit = in.readInt();
                String desc = in.readUTF();

                System.out.printf("Preço: %.2f, Unidades: %d, Descrição: %s%n", price, unit, desc);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler do arquivo: " + e.getMessage());
        }
    }
}
