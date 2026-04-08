package primitive;

public class PrimitiveDataTypes {
     public static void main(String[] args) {
         // 1. byte
         // Size: 1 byte (8 bits)
         // Range: -128 to 127
         // Use: Memory saving, small numbers
         byte b = 100;
         
         // 2. short
         // Size: 2 bytes (16 bits)
         // Range: -32,768 to 32,767
         // Use: Numbers larger than byte but still small
         short s = 20000;
         

     
         // 3. int
         // Size: 4 bytes (32 bits)
         // Range: -2^31 to 2^31 - 1
         // Use: Default integer type (most commonly used)
         int i = 100000;
         
         // 4. long
         // Size: 8 bytes (64 bits)
         // Range: -2^63 to 2^63 - 1
         // Use: Very large numbers
         long l = 123456789L;   // L is mandatory
         
         // 5. float
         // Size: 4 bytes (32 bits)
         // Precision: ~7 decimal digits
         // Use: Decimal values (less precision)
         float f = 10.5f;   // f is mandatory
         
      
         
         // 6. double
         // Size: 8 bytes (64 bits)
         // Precision: ~15 decimal digits
         // Use: Decimal values (high precision, default)
         double d = 99.99;
         
         
         // 7. char
         // Size: 2 bytes (16 bits)
         // Range: 0 to 65,535 (Unicode values)
         // Use: Single character
         char ch = 'A';
         

         // 8. boolean
         // Size: 1 bit (logical)
         // Values: true or false
         // Use: Conditions, decision making
         boolean isJavaEasy = true;
        
         // Printing all values
         System.out.println("byte value: " + b);
         System.out.println("short value: " + s);
         System.out.println("int value: " + i);
         System.out.println("long value: " + l);

         System.out.println("float value: " + f);
         System.out.println("double value: " + d);

         System.out.println("char value: " + ch);
         System.out.println("boolean value: " + isJavaEasy);
     }
}
         


   
         
         



         



         
         

         
    