import java.util.Random;

public class IguaisAleatorios {

    public static void main(String[] args) {
        Random numeroAleatorioGerado = new Random();
        int tentativas = 0;
        int numeroSorteado = 0;
        boolean saoIguais = false;

        while(saoIguais == false){
            int numeroAleatorioInteiro1 = numeroAleatorioGerado.nextInt(1, 1000);
            int numeroAleatorioInteiro2 = numeroAleatorioGerado.nextInt(1, 1000);

            if(numeroAleatorioInteiro1 == numeroAleatorioInteiro2){
                saoIguais = true;
                numeroSorteado = numeroAleatorioInteiro1;
            }
            tentativas++;
        }

        System.out.println("Após " + tentativas + " tentativas, os dois números gerados são iguais a " + numeroSorteado);
        System.out.println("Criado por Gabriel Giovanini");
    }
}
