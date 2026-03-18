import java.util.Scanner;

////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//void main() {
//    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//    // to see how IntelliJ IDEA suggests fixing it.
//    IO.println(String.format("Hello and welcome!"));
//    System.out.println("Hello World!");
//
//    for (int i = 1; i <= 5; i++) {
//        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//        IO.println("i = " + i);
//    }
//    Scanner sc = new Scanner(System.in);
//    int i = sc.nextInt();
//    System.out.println(i);
//}

public class Main {
    int calcResult;
    int operator;
    int num1;
    int num2;

    Scanner input = new Scanner(System.in);

    public void DoOperation (){
        System.out.println("Ingresa el primer numero");
        num1=input.nextInt();

        System.out.println("Ingresa el segundo numero");
        num2=input.nextInt();

        System.out.println("Ingresa el operador");
        System.out.println("1 Sumar");
        operator=input.nextInt();

        if (operator==1){
            System.out.println("El resultado es "+ Sum(num1,num2));
        }

    }
    public int Sum(int num1,int num2){
        calcResult= num1+num2;
        return calcResult;

    }

    public void main (){
        DoOperation();

    }

}
