import java.util.Scanner;
class Add {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a[][]=new int[3][3];
        int b[][]=new int[3][3];
        int c[][]=new int[3][3];
        System.out.println("Enter the first matrix:");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the Second matrix:");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                b[i][j]=sc.nextInt();
            }
        }
        System.out.println("Matrix Sum");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                c[i][j]=a[i][j]+b[i][j];
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
