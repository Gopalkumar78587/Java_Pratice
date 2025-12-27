package Array;

import java.util.Arrays;

public class array1 {
    public static void main(String a[]) {
        // declaring the arra
        int sum=0;
        float avg;
        // by using the loop:
          for (int i=0;i<5;++i) {
              sum=sum+Integer.parseInt(a[i]);
          }
          avg=sum/5;
        System.out.println(sum+avg);
        }
    }
