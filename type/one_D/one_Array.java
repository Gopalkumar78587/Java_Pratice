package Array.type.one_D;

public class one_Array {
    public static void main(String[] args) {
//        declaration of 1D array
        int[] a = {3, 5, 6};
        int a1[] = {2, 3,};
        System.out.println(a1[0]);
        String s1[]={"hii,hello"};
        System.out.println(s1[0]);
//        new keyword
        int array1[]=new int[20];
        array1[0]=23;
        array1[1]=25;
        array1[2]=26;
        array1[3]=23;
        array1[4]=43;
        array1[5]=323;
        array1[6]=243;
        array1[7]=2356;
        array1[8]=235;
//        System.out.println(array1[2]);

        for (int i=0;i<=array1.length;i++){
            System.out.println(i);
        }
    }
}
