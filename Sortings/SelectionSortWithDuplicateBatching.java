package Sortings;
import java.util.ArrayList;
import java.util.Scanner;
public class SelectionSortWithDuplicateBatching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int arrSize = sc.nextInt();
        if(arrSize<0) {
            System.out.println("Array size cannot be negative.");
            sc.close();
            return;
        }
        int[] arr = new int[arrSize];
        System.out.print("Enter array elements: ");
        for(int i=0; i<arrSize; i++) {
            arr[i] = sc.nextInt();
        }

        ArrayList<Integer> replaceIndex = new ArrayList<>();
        for(int i=0; i<arrSize-1; i++) {
            int smallest = arr[i];
            replaceIndex.clear();
            replaceIndex.add(i);
            for(int j=i+1; j<arrSize; j++) {
                if(smallest > arr[j]) {
                    smallest = arr[j];
                    replaceIndex.clear();
                    replaceIndex.add(j);
                }
                else if(smallest == arr[j]) {
                    replaceIndex.add(j);
                }
            }
            if(arr[i] != smallest) {
                for(int k=0; k<replaceIndex.size(); k++) {
                    int index = replaceIndex.get(k);
                    int temp = arr[index];
                    arr[index] = arr[i];
                    arr[i] = temp;
                    if(k+1!=replaceIndex.size())
                        i++;
                }
            }
        }
        System.out.print("Sorted array using Selection Sort: ");
        for(int i=0; i<arrSize; i++) {
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
