import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("첫번째 숫자 입력: ");
       int num1 = sc.nextInt();

       System.out.println("연산사 입력 (+,-,*,/): ");
       char op = sc.next().charAt(0); // 문자열 중 첫 글자만 읽기


       System.out.print("두 번째 숫자를 입력하세요: ");
       double num2 = sc.nextDouble();

       double result = 0; // 결과 변수

       switch (op) {
           case '+':
               result = num1 + num2;
               break;
           case '-':
               result = num1 - num2;
               break;
           case '*':
               result = num1 * num2;
               break;
           case '/':
               if (num2 != 0)
                   result = num1 / num2;
               else {
                   System.out.println("0으로 나눌 수 없습니다!");
                   return; // 프로그램 종료
               }
               break;
           default:
               System.out.println("잘못된 연산자입니다.");
               return;
       }


       System.out.println("결과: " + result);



   }
}
