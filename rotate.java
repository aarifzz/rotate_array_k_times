// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6};
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int[] arr = new int[a.length+1];
        while(k!=0){
            for(int i=0;i<a.length;i++){
                arr[i+1] = a[i];
                
            }
            arr[0] = arr[a.length];
            arr[a.length] = 0;
            for(int i=0;i<a.length;i++){
                a[i] = arr[i];
            }
            k-=1;
        }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]);
        }
        
        
    }
}
