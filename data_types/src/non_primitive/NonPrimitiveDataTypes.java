package non_primitive;

public class NonPrimitiveDataTypes {

    public static void main(String[] args) {

        // ===============================
        // 1. String (Non-Primitive Type)
        // ===============================
        // Size: Not fixed (depends on content)
        // Stored in: Heap memory (String Constant Pool)
        // Use: To store text (sequence of characters)
        // Default value: null
        // Immutable: Yes

        // String using literal (SCP)
        String str1 = "Java";

        // String using new keyword (Heap)
        String str2 = new String("Spring Boot");

        // Printing
        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);

        // Length
        System.out.println("Length of str1: " + str1.length());

        // Concatenation
        String result = str1 + " Backend Developer";
        System.out.println("Concatenated String: " + result);


        // ===============================
        // 2. Array (Non-Primitive Type)
        // ===============================
        // Size: Fixed
        // Stored in: Heap memory
        // Use: Store multiple values of same type

        int[] numbers = {10, 20, 30, 40};

        System.out.println("Array elements:");
        for (int num : numbers) {
            System.out.println(num);
        }


        // ===============================
        // 3. Class / Object
        // ===============================
        // Custom non-primitive type
        // Stored in: Heap memory
        // Use: To represent real-world entities

        Student s1 = new Student();
        s1.name = "Shiva";
        s1.age = 22;

        System.out.println("Student Name: " + s1.name);
        System.out.println("Student Age: " + s1.age);
    }
}

       // ===============================
       // Custom Class (User-defined Type)
       // ===============================
      class Student {
      String name;
      int age;
}
