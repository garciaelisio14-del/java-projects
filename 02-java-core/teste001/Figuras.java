public class Figuras {

    // Classe interna para círculo
    public class Circulo implements Operacoes {
        private float raio;
        private final static double PI = Math.PI;

        public Circulo(float raio) {
            this.raio = raio;
        }

        public void setRaio(float raio) {
            this.raio = raio;
        }

        public float getRaio() {
            return raio;
        }

        @Override
        public float calcularArea() {
            return (float) (raio * raio * PI);
        }

        @Override
        public float calcularPerimetro() {
            return (float) (2 * PI * raio);
        }
    }

    // Classe interna para triângulo
    public class Triangulo implements Operacoes {
        private float lado1;
        private float lado2;

        public Triangulo(float lado1, float lado2) {
            this.lado1 = lado1;
            this.lado2 = lado2;
        }

        public void setLado1(float lado1) {
            this.lado1 = lado1;
        }

        public void setLado2(float lado2) {
            this.lado2 = lado2;
        }

        @Override
        public float calcularArea() {
            return lado1 * lado2 / 2;
        }

        @Override
        public float calcularPerimetro() {
            return 2 * (lado1 + lado2);
        }
    }
}

