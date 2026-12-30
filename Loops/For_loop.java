// for loop तब इस्तेमाल करते हैं जब हमें पहले से पता हो कि कोई काम कितनी बार repeat करना है।

 // Syntax

// for (initialization; condition; updation) {
//     // code
// }

package Loops;

/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         for (int a=1 ; a<6; a++){
//             System.out.println(a);
//         }
//     }
// }

/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         for(int i=6; i>1; i--){
//             System.out.println(i);
//         }
//     }
// }

/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         for (int i=10; i>=2; i=i-2){
//             System.out.println(i);
//         }
//     }
// }

/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         for (int i=2; i<=10; i=i+2){
//             System.out.println(i);
//         }
//     }
// }

/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         for (int i=5 ; i<=50; i=i+5){
//             System.out.println(i);
//         }
//     }
// }


/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         for(int a=1; a<=10;a++){
//             System.out.println(a*12);
//         }
//     }
// }

/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         int sum =0;
//         for (int i=1;i<=4;i++){
//             sum=sum+i;
//         }
//         System.out.println(sum);
//     }
// }

/**
 * For_loop
 */
// public class For_loop {

//     public static void main(String[] args) {
//         for(int i=1;i<=5;i++){
//            if (i==3) {
//             break;
//            }
//            System.out.println(i);
//         }
//     }
// }

/**
 * For_loop
 */
public class For_loop {

    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            if(i==3 && i==4){
                continue;
            }
            System.out.println(i);
        }
    }
}