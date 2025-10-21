import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice = 1;
        while (choice != 0){
            System.out.println("1-question One " +
                    "\n-----------------------" +
                    "\n2-questione Two " +
                    "\n-----------------------" +
                    "\n3-question three" +
                    "\n-----------------------" +
                    " \n4-question four" +
                    "\n-----------------------" +
                    " \n5-question five " +
                    "\n-----------------------" +
                    "\n6-question six " +
                    "\n-----------------------" +
                    "\n7-question seven " +
                    "\n-----------------------" +
                    "\n8-question eight" +
                    "\n-----------------------");

            System.out.print("What your choice :");
         choice = input.nextInt();
        switch (choice) {
            case 1:
                questionOne();
                break;
            case 2:
                questionTwo();
                break;
            case 3:
                questionThree();
                break;
            case 4:
                questionFour();
                break;
            case 5:
                questionFive();
                break;
            case 6:
                questionSix();
                break;
            case 7:
                questionSeven();
                break;
            case 8:
                questionEight();
                break;
            case 0:
                choice = 0;
                break;
            default:
                System.out.println("Invalid choice");
        }
        }
    }




    public static ArrayList<String> questionOne() {
        String[] arr = {"cat", "dog", "red", "is", "am"};
        for (String n : arr) {
            if (n.length() >= 3) {
                System.out.println(n);
            }
        }
        return null;
    }

    public static void questionTwo() {
        int[] arr = {1, 3, 1, 1, 3, 5};
        boolean[] visited = new boolean[arr.length];


        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) continue;

            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            if (count > 1) {
                System.out.println(arr[i] + "occurs" + count + "items");
            } else {
                System.out.println(arr[i] + "occurs 0 items");
            }
        }
    }

    public static void questionThree() {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> s = new ArrayList<>();
        System.out.println("how many number inside array:");
        int t = input.nextInt();
        for (int i = 0; i < t; i++) {
            System.out.println("Enter a " + (i + 1) + " :");
            int inf = input.nextInt();
            s.add(inf);
        }
        for (int show : s) {
            System.out.println("What the number you want see largest from that: ");
            int ratio = input.nextInt();
            if (show > ratio) {
                System.out.println(show);
            }

        }

    }

    public static void questionFour() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter number :");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }

        System.out.println("reversed array :");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

    }

    public static void questionFive() {

        Scanner input = new Scanner(System.in);
        ArrayList<String> inputuser = new ArrayList<>();
        int choiceFlag = 1;
        while (choiceFlag != 0) {
            System.out.println("\n1 - Accept elements of an array\n" +
                    "2 - Display elements of an array\n" +
                    "3 - Search the element within array\n" +
                    "(To Stop the size of the array should be entered by the user)");

            int userChoice = input.nextInt();
            switch (userChoice) {
                case 1:
                    input.nextLine();
                    System.out.println("what do you want add to array?");
                    String add = input.nextLine();
                    inputuser.add(add);

                    break;
                case 2:
                    for (String a : inputuser) {
                        System.out.print(a + " ");
                    }
                    break;
                case 3:
                    input.nextLine();
                    System.out.println("what do you want to search for?");
                    String userSerched = input.nextLine().toLowerCase();
                    for (String a : inputuser) {
                        if (a.equals(userSerched.toLowerCase())) {
                            System.out.println(userSerched);
                        }
                    }
                    break;
                default:
                    choiceFlag = 0;

            }
        }
    }

    public static void questionSix() {
        Random random = new Random();
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the minimum value of the range:");
        int min = input.nextInt();
        System.out.println("Enter the maximum value of the range:");
        int max = input.nextInt();
        System.out.println("how many number's?");
        int num = input.nextInt();

        for (int i = 0; i <= num; i++) {
            int rand = random.nextInt(max - min + 1) + min;
            System.out.println(rand);
        }
    }

    public static void questionSeven() {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your password : ");
        String password = input.nextLine();

        int score = 0;
        if (password.length() >= 8) {
            score += 3;
        } else if (password.length() >= 6) {
            score += 2;
        }

        boolean checkSpecial = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                checkSpecial = true;
                break;
            }
        }
        if (checkSpecial) {
            score += 2;
        }

        boolean UpperCase = false;
        boolean lowerCase = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                UpperCase = true;
            }
            if (Character.isLowerCase(c)) {
                lowerCase = true;
            }
        }
        if (lowerCase && UpperCase) {
            score += 3;
        }

        if (score >= 8) {
            System.out.println("password is strong");
        } else if (score >= 6) {
            System.out.println("password not bad");
        } else {
            System.out.println("password is week");
        }
    }

    public static void questionEight() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of Fibonacci terms to generate:");
        int result = input.nextInt();
        int first = 0;
        int second = 1;
        for (int i = 2; i < result; i++) {
            int next = first + second;
            System.out.print(" " + next);
            first = second;
            second = next;
        }

    }



}


