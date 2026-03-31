import java.util.Scanner;

public class ReverseAlgorithmTest {
    public static final int EXIT = 0;
    public static final int REVERSE_INTEGER = 1;
    public static final int REVERSE_STRING = 2;
    static Scanner scanner = new Scanner(System.in);
    static int choice;
    public static void main(String[] args){
        while (true){
            System.out.println("=========== Menu ===========");
            System.out.println("1. Nhập số");
            System.out.println("2. Nhập chuỗi");
            System.out.println("0. Thoát");
            System.out.print("=> ");
            choice = scanner.nextInt();
            switch (choice){
                case REVERSE_INTEGER:
                    reverseInteger();
                    break;
                case REVERSE_STRING:
                    reverseString();
                    break;
                case EXIT:
                    System.exit(0);
                    break;
                default:
                    System.out.printf("Lựa chọn không khả dụng");
                    break;
            }
            System.out.println();
        }
    }

    private static void reverseInteger(){
        System.out.println("============================");
        System.out.print("Nhập số lượng phần tử: ");
        int numberOfElements = scanner.nextInt();
        Integer arrayNumber[] = new Integer[numberOfElements];
        for (int i=0; i < numberOfElements; i++){
            System.out.print("Phần tử " + (i + 1) + ": ");
            arrayNumber[i] = scanner.nextInt();
        }
        ReverseAlgorithmStack.reverse(arrayNumber);
        System.out.println("Dãy sau khi đảo ngược");
        for (int i : arrayNumber){
            System.out.print(i + " ");
        }
    }

    private static void reverseString(){
        System.out.println("============================");
        scanner.nextLine();
        System.out.print("Nhập chuỗi: ");
        String string = scanner.nextLine();
        String stringArray[] = string.split("");
        ReverseAlgorithmStack.reverse(stringArray);
        System.out.println("Chuỗi sau khi đảo ngược");
        System.out.print(String.join("",stringArray));
    }
}
