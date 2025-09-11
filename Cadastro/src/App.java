
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class App {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Escolha o tipo de cadastro: \n 1 - Professor \n 2 - Aluno");
        String SelectTypeOfUser = br.readLine();
        String MinusSelectTypeOfUser = SelectTypeOfUser.toLowerCase();

        switch (MinusSelectTypeOfUser) {
            case  "professor", "1":
                System.out.println("Cadastro de Professor \nDigite seu nome: ");
                String nameTeacher = br.readLine();
                System.out.println("Digite sua data de nascimento: ");
                String birthDateTeacher = br.readLine();
                System.out.println("Digite seu Email: ");
                String emailTeacher = br.readLine();
                System.out.println("Digite seu Polo: ");
                String polo = br.readLine();
                break;
            case "aluno", "2":
                System.out.println("Cadastro de Aluno \nDigite seu nome: ");
                String nameStudant = br.readLine();
                System.out.println("Digite sua data de nascimento: ");
                String birthDateStudant = br.readLine();
                System.out.println("Digite seu Email: ");
                String emailStudant = br.readLine();
                System.out.println("Digite seu Curso: ");
                String course = br.readLine();
                System.out.println("Digite o seu Periodo: ");
                System.out.println("Digite o seu Polo");
                String placeStudant = br.readLine();
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }
    }
}
