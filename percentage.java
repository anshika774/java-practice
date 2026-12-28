import java.util.Scanner;
class percentage {
    public static void main(String args[]) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter marks of 5 subjects");
        int marks1 = sc.nextInt();
        int marks2 = sc.nextInt();
        int marks3 = sc.nextInt();
        int marks4 = sc.nextInt();
        int marks5 = sc.nextInt();
        int totalmarks = marks1  + marks2 + marks3 + marks4 + marks5;
        float percentage = (totalmarks / 500.0f) * 100;
        System.out.println("Percentage: " + percentage);
    }
}
