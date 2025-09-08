import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        prima diapositiva
        System.out.println("Scrivi il primo numero da moltiplicare");
        int userNum1= Integer.parseInt(scanner.nextLine());
        System.out.println("Scrivi il secondo numero da moltiplicare");
        int userNum2= Integer.parseInt(scanner.nextLine());
        int result = multiply(userNum1, userNum2);
        System.out.println("Il resultato è: "+result);
        System.out.println("Inserisci una stringa");
        String userString1= scanner.nextLine();
        System.out.println("Inserisci un numero");
        int userNum3= Integer.parseInt(scanner.nextLine());
        String concatResult = concat(userString1, userNum3);
        System.out.println(concatResult);
        System.out.println(Arrays.toString(createArray("Ciao ", "questo è ", "un array ", "creato con un ", "metodo")));

//        seconda diapositiva
        System.out.println("Ciao inserisci il tuo gusto di gelato preferito");
        String iceCream1=scanner.nextLine();
        System.out.println("Ora inserisci il tuo secondo gusto di gelato preferito");
        String iceCream2=scanner.nextLine();
        System.out.println("Ora inserisci il tuo terzo gusto di gelato preferito");
        String iceCream3=scanner.nextLine();
        System.out.println("I tuoi gelati in ordine di preferenza crescente sono: "+iceCream1+iceCream2+iceCream3);
        System.out.println("I tuoi gelati in ordine di preferenza decrescente sono: "+iceCream3+iceCream2+iceCream1);
//        terza diapositiva
        System.out.println("Scrivi il valore del primo lato del rettangolo");
        int userNum4= Integer.parseInt(scanner.nextLine());
        System.out.println("Scrivi il valore del secondo lato del rettangolo");
        int userNum5= Integer.parseInt(scanner.nextLine());
        int perimeterResult = rectanglePerimeter(userNum4, userNum5);
        System.out.println("Il perimetro del rettangolo è: "+ perimeterResult);
        System.out.println("Scrivi un numero intero di cui vuoi verificare se è pari");
        int userNum6= Integer.parseInt(scanner.nextLine());
        int evenResult = isItEven(userNum6);
        System.out.println("Il numero è: (0= pari, 1=dispari) "+evenResult);
        System.out.println("Scrivi il valore del primo lato del triangolo");
        int userNum7= Integer.parseInt(scanner.nextLine());
        System.out.println("Scrivi il valore del secondo lato del triangolo");
        int userNum8= Integer.parseInt(scanner.nextLine());
        System.out.println("Scrivi il valore del terzo lato del triangolo");
        int userNum9= Integer.parseInt(scanner.nextLine());
        double triangleA = triangleArea(userNum7, userNum8, userNum9);
        System.out.println("L'area del triangolo è: "+triangleA);
        scanner.close();
    }
    public static int multiply(int num1, int num2){
        return num1*num2;
    }
    public static String concat(String phrase, int num){
        return phrase + " " + num;
    }
    public static String[] createArray(String firstString, String secondString, String thirdString, String fourtString, String fifthString) {
        return new String[]{firstString, secondString, thirdString, fourtString, fifthString};
    }
    public static int rectanglePerimeter (int num1, int num2){
        return (num1*2)+(num2*2);
    }
    public static int isItEven (int num1){
        return num1%2;
    }
    public static double triangleArea (double num1, double num2, double num3){
        double p = (num1 + num2+ num3)/2;
        return Math.sqrt((p*(p-num1)*(p-num2)*(p-num3)));
    }
}