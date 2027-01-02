/**
 * Mixed_Qest
 */
// public class Mixed_Qest {

//     public static void main(String[] args) {
//         for(int i=1; i<=5; i++){
//             if(i==2){
//                 continue;
//             }
//             if(i==4){
//                 break ;
//             }
//             System.out.println(i);
//         }
//         System.out.println("java");
//     }
// }


/**
 * Mixed_Qest
 */
// public class Mixed_Qest {

//     public static void main(String[] args) {
//         for(int i=1; i<=3;i++){
//             for(int j=1; j<=3;j++){
//                 if(j==2){
//                     break;
//                 }
//                 System.out.println(i+" "+j);
//             }
//         }
//     }
// }




/**
 * Mixed_Qest
 */
// public class Mixed_Qest {

//     public static void main(String[] args) {
//         for(int i=1; i<=5; i++){
//             if(i%2==0){
//                 System.out.println("even");
//             }
//             else{
//                 System.out.println(i);
//             }

//             if(i==4){
//                 break;
//             }
//         }
//         System.out.println("end");
//     }
// }


/**
 * Mixed_Qest
 */
// public class Mixed_Qest {

//     static  void basa(int num){
//          for(int i=1; i<=5;i++){
//             if (i==num) {
//                  return ;
//             }
//             System.out.println(i);
//          }
//          System.out.println("6543");
//     }

//     public static void main(String[] args) {
//         basa(3);
//         System.out.println("rrrrrrrrrrrrhj");
//     }
// }


/**
 * Mixed_Qest
 */
// public class Mixed_Qest {

//     static int  chec(int num){
//         if (num>5) {
//              return 40;
//         }
//         return 12;
//     }

//     public static void main(String[] args) {
//          int result =  chec(3);
//          System.out.println(result);
//     }
// }



/**
 * Mixed_Qest
 */
// public class Mixed_Qest {

//     public static void main(String[] args) {
//         for(int i=1; i<=6;i++){

//             if(i==2){
//                 continue;
//             }

//             if (i==5) {
//                 break;
                
//             }
//             if(i%2==0){
//                 System.out.println("even");
//             }
//             System.out.println(i);
//         }

//         System.out.println("dome");
//     }
// }

public class Mixed_Qest {
    public static void main(String[] args) {

        for (int i = 1; i <= 6; i++) {

            if (i == 2) {
                continue;
            }

            if (i == 5) {
                break;
            }

            if (i % 2 == 0) {
                System.out.println("Even");
            } else {
                System.out.println(i);
            }
        }

        System.out.println("Done");
    }
}