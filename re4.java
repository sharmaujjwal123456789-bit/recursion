//Q1
// public class re4 {
//    static void reverse(int[]a,int l,int r) {
//     // int []a={2,3,4,1,5};
//     if(l>=r){
//         return;
//     }
//     // Swap(a[l],a[r]);
//     int temp=a[l];
//     a[l]=a[r];
//     a[r]=temp;

//     //recursive call
//     reverse(a,l+1,r-1);
//    }

// public static void main(String[]args){
//     int []a={2,3,4,1,5};

//     reverse(a,0,a.length-1); //call recursion

//      //print aaray
//     for(int num:a){
//         System.out.print(num+" ");
//     }
// }

// }

//Q2
// import java.util.Scanner;
// public class re4 {
//     static void swap(int i,int []arr,int n){
//         if(i>=n/2){
//             return;
//         }
//         int temp=arr[i];
//         arr[i]=arr[n-i-1];
//         arr[n-i-1]=temp;

//         swap(i+1,arr,n);
//     }
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         // int n=sc.nextInt();    // for user input
//         // int []arr =new int[n];
//         // // int n=sc.nextInt();
//         // for(int i=0;i<n;i++){
//         //      arr[i]=sc.nextInt();
//         // }
//         int []arr={2,3,4,1,7}; 
//         swap(0,arr,arr.length);
//         for(int num:arr){ 
//             System.out.print(num+" ");
//         }
//     }
// }



//Q3
//  public class re4 {
//     static boolean swap(int i,String s){
//         if(i >= s.length() /2){
//         return true;
//        }   
//         if(s.charAt(i) != s.charAt(s.length()-i-1)){
//         return false;
//         }
//         return swap(i+1,s);
//     }
//     public static void main(String[] args) {
//         String s = "madam";  // try with "hello" also 
//         System.out.print(swap(0,s));

//         // if (swap(0, s)) {
//         //     System.out.println(s + " is a palindrome.");
//         // } else {
//         //     System.out.println(s + " is not a palindrome.");
//         // }
//     }
// }

 

//Re5
public class re4 {
     static int f(int n){
        if(n<=1){
            return n;
        }
        int last=f(n-1);
        int slast=f(n-2);
        return last+slast;
     }
     public static void main(String[]args){
        System.out.print(f(4));
     }
}

