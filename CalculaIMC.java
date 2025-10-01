public class CalculaIMC {
    public static void main(String[] args) {
        double peso = 91.8;
        double altura = 1.68;
        boolean feminino = true;
        double imc = peso / (altura * altura);
        String classificacao = classificarIMC(imc, feminino);
        System.out.println(classificacao);

        }

        static String classificarIMC(double imc, boolean feminino){
            if (feminino) {
                if (imc < 19.1) {
                    return "Abaixo do peso!";
                } else if (imc < 25.8) {
                    return "No peso normal!";
                } else if (imc < 27.3) {
                    return "Marginalmente acima do peso!";
                } else if (imc < 32.3) {
                    return "Acima do peso ideal!";
                } else {
                    return "Obeso!";
                }
            } else {
                if (imc < 20.7) {
                    return "Abaixo do peso!";
                } else if (imc < 26.4) {
                    return "No peso normal!";
                } else if (imc < 27.8) {
                    return "Marginalmente acima do peso!";
                } else if (imc < 31.1) {
                    return "Acima do peso ideal!";
                } else {
                    return "Obeso!";
                }
            }

        }

    }

