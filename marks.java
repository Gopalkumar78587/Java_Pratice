package Array;
import java.util.*;
public class marks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[] subname={"math","english","science"};
        int[] marks=new int[3];
        int sum=0;
        String subName="math,science,english";
        for (int i=0;i<=marks.length-1;i++){
            System.out.println("enter the marks "+(i+1));
            marks[i]=sc.nextInt();
            sum+=marks[i];
        }
        double avg=sum/3;
        System.out.println("mark is ");
        for (int i=0;i<=marks.length-1;i++){
            System.out.println("subject"+subname[i]+""+marks[i]);
        }
        System.out.println("average marks is "+avg+"%");
        sc.close();
    }
}
