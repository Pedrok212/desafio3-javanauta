import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean curriculoFeito = true;
        boolean linkedinFeito = true;

        System.out.println("Você fez seu curriculo voltado para essa área?");
        System.out.println("True - Se for sim");
        System.out.println("False - Se for não");
        curriculoFeito = scanner.nextBoolean();

        if(curriculoFeito){
            System.out.println("Isso aí, sempre se mantenha organizado!");
        } else {
            System.out.println("Tenha mais atenção nesse aspecto, um curriculo bem feito compensa até pouca experiência!");
        }

            System.out.println("E seu LinkedIn, tá bem feito?");
             System.out.println("True - Se for sim");
            System.out.println("False - Se for não");
        linkedinFeito = scanner.nextBoolean();
            if(linkedinFeito) {
                System.out.println("Parabéns! Você está cada vez mais perto de conseguir o que tanto almeja!");

            } else {
                System.out.println("Não esqueça que tem que cuidar do seu LinkedIn também!");
            }

    }
}