import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class GopMang {
    public static void main(String[] args){
        int size1, size2, size3;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập độ dài mảng thứ 1: ");
        size1 = scanner.nextInt();
        System.out.print("Nhập độ dài mảng thứ 2: ");
        size2 = scanner.nextInt();
        size3 = size1 + size2;

        System.out.println("Mảng số nguyên thứ 1");
        int numberArr1[] = new int[size1];
        taoMang(size1, numberArr1);

        System.out.println("Mảng số nguyên thứ 2");
        int numberArr2[] = new int[size2];
        taoMang(size2, numberArr2);
        System.out.println("-------------------------------");

        int numberArr3[] = new int[size3];
        for (int i = 0; i < numberArr1.length; i++){
            numberArr3[i] = numberArr1[i];
        }
        for (int i = 0; i < numberArr2.length; i++){
            numberArr3[numberArr1.length + i] = numberArr2[i];
        }
        System.out.println("Gộp mảng 1 và mảng 2 được mảng 3");
        for (int i = 0; i < numberArr3.length; i++){
            System.out.print(numberArr3[i] + " ");
        }
    }

    public static void taoMang(int size, int arr[]){
        int index = 0;
        Set<Integer> set = new HashSet<>();
        Random num = new Random();

        while (set.size() < size){
            int randomNum = num.nextInt(100);
            set.add(randomNum);
        }
        for (Integer x : set){
            arr[index] = x;
            index++;
        }
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
