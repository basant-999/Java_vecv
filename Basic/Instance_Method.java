 // Instance Method kya hota hai?
// Jis method ke saath static keyword nahi hota, use Instance Method kehte hain.

// class Employee{

//      void work() {
//         System.out.println("workinng...");
//      }

//      public static void main(String[] args) {

//         Employee e1 = new Employee();
//          e1.work();
        
//      }
// }

// Static Method kya hota hai?
// Jis method ke saath static keyword hota hai, use Static Method kehte hain.

// class Employee {

//      static void company() {
//         System.out.println("Eicher ...");
//       }
//     public static void main(String[] args) {

//        Employee.company();
        
//     }
// }


// class Employee {
//     void main() {
        
//     }
//      public static void main(String[] args) {
        
//      }
// }

class Employee {

    int getSalary() {
        return 25000;
    }

    void showSalary() {
        int salary = getSalary();
        System.out.println(salary);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.showSalary();
    }
}