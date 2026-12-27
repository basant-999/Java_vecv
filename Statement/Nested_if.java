

// public class Nested_if {
//     public static void main(String[] args) {
        
//         int a = 20;
//         boolean admitCard = true;
//         if (a>=18) {
//             if(admitCard==true){
//                 System.out.println("permision to give exam");
//             }
//             else{
//                 System.out.println("not permited");
//             }
//         } 
//         else{
//             System.out.println("age not eligible");
//         }
//     }
// }

class  Nested_if {
    public static void main(String[] args) {
        int a=20;
        boolean voterID = true;
        if (a>=18) {
            if (voterID==true) {
                System.out.println("You can vote");
            }
            else{
                System.out.println("Voter ID required");
            }
        }
        else{
            System.out.println("Not eligible");
        }
    }
}