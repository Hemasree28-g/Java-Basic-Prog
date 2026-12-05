import java.util.Scanner;
public class Switch {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a:");
        int a = sc.nextInt();
        System.out.println("enter b:");
        int b = sc.nextInt();
        System.out.println("enter the choice:");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Addition="+(a+b));
                break;
            case 2:
                System.out.println("Subtraction="+(a-b));
                break;
            case 3:
                System.out.println("Multiplication="+(a*b));
                break;
              case 4:
                if (b != 0) {
                    System.out.println("Division = " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;
            
            default:
                System.out.println("Invalid choice");
            
        }
    }
    
}
