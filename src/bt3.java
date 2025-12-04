import java.util.Scanner;

public class bt3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < a.length - 1; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] < a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        System.out.print("Mảng giảm dần: ");
        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.print("Nhập số cần tìm trong mảng: ");
        int m = sc.nextInt();
        for (int i = 0; i < a.length; i++) {
            if (a[i] == m) {
                System.out.print(m + " nằm ở vị trí thứ " + i + " trong mảng");
            }
        }
    }
}
