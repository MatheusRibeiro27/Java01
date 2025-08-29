import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o sexo ");
        String sexo = sc.next();
        System.out.println("Informe a sua altura");
         double h = sc.nextDouble();
        double m = (72.7 * h) - 58;
        double f = (62.1 * h) - 44.7;



        switch (sexo){
            case "m":
                System.out.println("Seu peso ideal: "+ m); break;

            case "f":
                System.out.println("Seu peso ideal: " + f); break;
            default:
                System.out.println("Não existe");
        }



        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        sc.close();
        }
    }
