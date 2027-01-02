// public class Return_ss {

//     static  void show(){
//          System.out.println("hellllllll");
//          return ;

//          // इसके बाद का code execute नहीं होगा
//     }

// public static void main(String[] args) {

//     System.out.println("basn");
//         show();
// }  
// }

/**
 * Return_ss
 */
// public class Return_ss {

//     static  void show (){
//         for (int i=1; i<=5; i++){
//             if(i==3){
//               return ;
//             }
//             System.out.println(i);
//         }

//         System.out.println("basant");
//     }

//     public static void main(String[] args) {
//         show();
//           System.out.println("kkk");
//     }
//     }



// public class Return_ss {

//     static  void show (){
//         for (int i=1; i<=5; i++){
//             if(i==3){
//               break;
//             }
//             System.out.println(i);
//         }
//         return ;
//        //  System.out.println("basant");
//     }

//     public static void main(String[] args) {
//         show();
//           System.out.println("kkk");
//     }
//     }



/**
 * Return_ss
 */
// public class Return_ss {


//     static  int getnum(){
//         return 28 ;
//     }
//     public static void main(String[] args) {

//         int age = getnum();

//         System.out.println(age+5);
        
//     }
// }



/**
 * Return_ss
 */
// public class Return_ss {

//     static String show(){
//         return "hhhh";
//     }

//     public static void main(String[] args) {

//         String bk = show();

//         System.out.println(bk);
        
//     }
// }



/**
 * Return_ss
 */
public class Return_ss {

      static int check( int age){
           if(age>=18){
                return 1;
                }
                else {
                    return 0;
                }

      }
   
    public static void main(String[] args) {
       System.out.println(check(20));
    }
}