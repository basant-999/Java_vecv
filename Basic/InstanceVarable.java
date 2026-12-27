
// Instance Variable kya hota hai?
// Jo variable class ke andar, lekin method aur constructor ke bahar declare hota hai aur jiske saath static keyword nahi hota, use Instance Variable kehte hain.

class student {
     int age;
     String name;
     public static void main(String[] args) {
        student s1 = new student();
        student s2 = new student();

        s1.age = 23;
        s1.name = "basant";

           s2.age = 25;
        s2.name = "rahul";

        System.out.println(s1.name + " " + s1.age);
        System.out.println(s2.name + " " + s2.age);

     }
}