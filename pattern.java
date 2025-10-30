//  import java.util.Scanner;
//  public class pattern {
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
    //       for(int i=0;i<n;i++){
    //         for(int j=0;j<n;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println("");
    //       }
     

    //Q for increasing and decreasinh star pattern
     // for(int i=0;i<n;i++){
//          for(int j=0;j<n-i-1;j++){
//            System.out.print(" ");
//         }
//         for(int j=0;j<2*i+1;j++){
//             System.out.print("*");
//         }for(int j=0;j<n-i-1;j++){

//         System.out.print(" ");
//       }
//        System.out.println("");
//     }
//          for(int k=0;k<n;k++){    
//         for(int j=0;j<k;j++){
//            System.out.print(" ");
//         }
//         for(int j=0;j<2*n-(2*k+1);j++){
//             System.out.print("*");
//         }for(int j=0;j<k;j++){
//         System.out.print(" ");
//       }
//       System.out.println("");
//     }
//      // System.out.println("");
//Q2
// for(int i=1;i<=2*n-1;i++){
//     int star=i;
//   if(i>n) star=2*n-i;
//   for(int j=0;j<star;j++){
//     System.out.print("*");
//   }
//   System.out.println("");
// }
    

// Q11
  // int start=1;
  // for(int i=0;i<n;i++){
  //   if(i%2==0) start=1;
  //   else start=0;
  //   for(int j=0;j<=i;j++){
  //     System.out.print(start);
  //     start=1-start;
  //   }
  //   System.out.println("");
  // }



  //q12
  // for(int i=1;i<=n;i++){
  //   //numbers
  //   for(int j=1;j<=i;j++){
  //     System.out.print(j);
  //   }
    
  //   //space
  //   int space=2*(n-i);
  //    for(int j=1;j<=space;j++){
  //     System.out.print(" ");
  //   }
  

  //   //numbers
  //    for(int j=i;j>=1;j--){
  //     System.out.print(j);
  //   }
  //  System.out.println();
  // }
  //   }
  // }

  //Q13
// int number=1;
//   for(int i=1;i<=n;i++){
//       for(int j=1;j<i;j++){
//         // System.out.println(j);
          
//           System.out.print(number);
//          number=number+1;
//       } 
//       System.out.println();
//   }
  

//Q14
//char letter='a';
// for(int i=0;i<=n;i++){
//   for(char j='A';j<='A'+i;j++){
//     System.out.print(j);
//   }
//   System.out.println();
// }
// }
// }


//Q15
// for(int i=0;i<=n;i++){
//    for(char j='A';j<='A'+(n-i-1);j++){
//     System.out.print(j);
//    }
//    System.out.println();
// } 
// }
//     }


// //Q16
// for(int i=0;i<n;i++){
//   char ch =(char)('A'+i);
//   for(int j=0;j<=i;j++){
    
//     System.out.print(ch);
//   }
//   System.out.println();
// }
//     }}
 



