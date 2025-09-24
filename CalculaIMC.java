public class CalculaIMC {
    public static void main(String[] args) {
        double peso = 91.8;
        double altura = 1.68;
        boolean feminino = true;
        double imc = peso / (altura * altura);
        System.out.printf("IMC: %.1f%n", imc);
        if (feminino) {
            if (imc < 19.1) {
                System.out.println("Abaixo do peso!");
            } else if (imc < 25.8) {
                System.out.println("No peso normal!");
            } else if (imc < 27.3) {
                System.out.println("Marginalmente acima do peso!");
            } else if (imc < 32.3) {
                System.out.println("Acima do peso ideal!");
            } else {
                System.out.println("Obeso!");
            }
        } else {
            if (imc < 20.7) {
                System.out.println("Abaixo do peso!");
            } else if (imc < 26.4) {
                System.out.println("No peso normal!");
            } else if (imc < 27.8) {
                System.out.println("Marginalmente acima do peso!");
            } else if (imc < 31.1) {
                System.out.println("Acima do peso ideal!");
            } else {
                System.out.println("Obeso!");
            }
        }
    }
}