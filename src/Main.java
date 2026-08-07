public class Calculadora{
    public static double somar(double a, double b){
        double soma = a + b;
        System.out.println("O resultado da soma é " + soma);

        return soma;
    }

    public static double subtrair(double a, double b){
        double sub = a - b;
        System.out.println("O resultado da subtração é " + sub);

        return sub;
    }

    public static double multiplicar(double a, double b){
        double mult = a * b;
        System.out.println("O resultado da multiplicação é " + mult);

        return mult;
    }

    public static double dividir(double a, double b){
        if(b == 0){
            System.out.println("Você está tentando realizar uma divisão por 0");

            return 0;
            // Não sabia exatamente o que retornar
        }

        double div = a / b;
        System.out.println("O resultado da divisão é " + div);

        return div;
    }
}

void main() {
    System.out.println(Calculadora.somar(3, 4));

    System.out.println(Calculadora.subtrair(3, 4));

    System.out.println(Calculadora.multiplicar(3, 4));

    System.out.println(Calculadora.dividir(3, 4));
    System.out.println(Calculadora.dividir(3, 0));
}
