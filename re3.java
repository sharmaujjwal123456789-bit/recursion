// // package reursion.java;
// //functional recursion
// import java.util.Scanner;
// public class re3 {
//     static int sum(int n){
//     if(n==0){
//     return 1;}
//     return n * sum(n-1);
    
//     }
//     public static void main(String[]args){
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     System.out.println(sum(n));
    

//     }
    
// }

// parameterised recursion
// import java.util.Scanner;
// public class re3 {
//     static void add(int i, int sum){
//     if(i<1){
//     System.out.println(sum);
//     return ;}
//     add(i-1,sum+i);
//     }
//     public static void main(String[]args){
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     add(n,0);
    

//     }
    
// }