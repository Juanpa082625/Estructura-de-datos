package org.example;
public class DivisionEntera {
    public static int dividir(int a, int b) {
        if (a < b) return 0;
        return 1 + dividir(a - b, b);
    }

    public static void main(String[] args) {
        System.out.println(dividir(13, 4));
    }
}