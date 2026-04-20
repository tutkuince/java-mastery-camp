package com.example.jvm_architecture;

public class JVMMemoryModel {
    static int counter = 0;                                 // Method Area (Metaspace)

    public static void main(String[] args) {
        int x = 10;                                         // Stack
        String name = "Carl";                               // Stack (reference)
        Person p = new Person("Carla");               // Object in Heap, reference in Stack
    }


    static class Person {
        private final String name;

        public Person(String name) {
            this.name = name;
        }
    }
}
