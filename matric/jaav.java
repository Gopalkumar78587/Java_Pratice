package Array.matric;

public class jaav {
    public static void main(String[] args) {
        int [][] matric={
                {21,33,3,},
                {76,4,55,},
                {35}
        };
        for (int i=0;i<matric.length;i++){
            for (int j=0;j<matric[i].length;j++){
                System.out.println(matric[i][j]);
            }
        }
    }
}
