
// class employe {
     
//     int age;
//     static String name;
//     public static void main(String[] args) {
          
//         employe e1 = new employe();
//         employe e2 = new employe();

//          e1.age = 20;
//          e2.age = 30;

// e1.name = "BMW";
// e2.name = "Eicher";

// System.out.println(e1.age);
// System.out.println(e2.age);
// System.out.println(e1.name);
// System.out.println(e2.name);
//     }
// }

// class employe {
//     static String company = "Eicher";

//     public static void main(String[] args) {

//         System.out.println(company);

//         company = "Tata";
//         System.out.println(employe.company);

//         company = "BMW";
//         System.out.println(employe.company);
//     }
// }


// static method ke andar hum directly instance variable ko access nhi  kar sakte hain
// class Employee {
//     int age = 20;

//     public static void main(String[] args) {
//         System.out.println(age);
//     }
// }

// ye es type se hoga 
// class Employee {
//     int age = 20;

//     public static void main(String[] args) {

//         Employee e1 = new Employee();

//         System.out.println(e1.age);
//     }
// }

// Kya static method ke andar hum directly kisi instance method ko call kar sakte hain?

// class Employee {
//     void work() {
//         System.out.println("Working");
//     }

//     public static void main(String[] args) {
//         work();
//     }
// }

// upar jese nhiv kr skte he  ydi krna to niche jese code krege 

// class employe {

//     void work() {
//         System.out.println("Working");
//     }

//     public static void main(String[] args) {

//         employe e1 = new employe();

//         e1.work();
//     }
// }


// Default values
// Java automatically variables ko default values deta hai.

// class employe {
//       int age;
//       static  String company;

//       public static void main(String[] args) {
//           employe e1 = new  employe();

//           System.out.println(e1.age);
//           System.out.println(company);
//       }
// }

class Employee {

    int age;
    static int salary;

    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee();

        e1.age = 25;
        salary = 30000;

        System.out.println(e1.age);
        System.out.println(e2.age);
        System.out.println(Employee.salary);
    }
}

