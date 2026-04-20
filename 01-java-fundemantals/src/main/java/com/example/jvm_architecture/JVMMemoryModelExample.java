package com.example.jvm_architecture;

public class JVMMemoryModelExample {
    public static void main(String[] args) {
        String a = "Carl";
        String b = "Carl";
        String c = new String("Carl");

        System.out.println(a == b);  // true  — same string pool reference
        System.out.println(a == c);  // false — different heap object
        System.out.println(a.equals(c));  // true  — values are same
    }
}
