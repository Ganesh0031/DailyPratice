package TwoD;

import java.sql.SQLOutput;
import java.util.Scanner;

public class TwoDbasic {
    public static void main(String[] args) {
        int [][]arr=new int [4][2];
        String []names={"Ganesh ","Vishal","Shyam","Ravi","Karan"};

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){

                arr[i][j]=sc.nextInt();


            }

        }
        System.out.println("Names "+" Roll No"+ "Marks" );
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){;
                System.out.print(names[i]+"=" + arr[i] [j]+" ");
            }
            System.out.println();
        }
    }
}
