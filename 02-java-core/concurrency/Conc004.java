public class Conc004 {

    // Classe de tarefa que implementa Runnable
    static class FileProcessor implements Runnable {

        @Override
        public void run() {
            try {
                for (int i = 1; i <= 10; i++) {
                    // Verifica se a thread foi interrompida
                    if (Thread.currentThread().isInterrupted()) {
                        System.out.println("Thread foi sinalizada para interrupção. Encerrando de forma segura...");
                        return; // Encerra a execução da thread
                    }

                    // Simula o processamento de um arquivo
                    System.out.println("Processando arquivo " + i + "...");
                    Thread.sleep(1000); // Pausa por 1 segundo (simula tempo de processamento)
                }

                System.out.println("Processamento concluído com sucesso!");

            } catch (InterruptedException e) {
                // Captura interrupção enquanto dorme
                System.out.println("Thread foi interrompida durante o sono. Encerrando imediatamente...");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread processingThread = new Thread(new FileProcessor());
        processingThread.start(); // Inicia a thread

        // Simula o programa principal rodando por 4 segundos
        Thread.sleep(4000);

        // Interrompe a thread após 4 segundos
        System.out.println("Tempo esgotado! Solicitando interrupção da thread...");
        processingThread.interrupt();

        // Aguarda a thread terminar
        processingThread.join();
        System.out.println("Programa finalizado.");
    }
}
