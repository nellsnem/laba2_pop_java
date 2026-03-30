package org.example;

public class Main {

    public static void main(String[] args) {
        int dim = 10000000;
        int threadNum = 2;

        ArrClass arrClass = new ArrClass(dim, threadNum);

        long startTime = System.currentTimeMillis();
        int[] result = arrClass.threadMin();
        long endTime = System.currentTimeMillis();
        System.out.println("Minimum: " + result[0]);
        System.out.println("Minimum index: " + result[1]);
        System.out.println("Time: " + (endTime - startTime) + " ms");
    }
}