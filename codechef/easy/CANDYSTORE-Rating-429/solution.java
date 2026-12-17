import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            if(x<y){
                int p=x*1;
                int q=((y-x)*2);
                System.out.println(p+q);
            }
            else{
                System.out.println(y*1);
            }
        }
    }
}
