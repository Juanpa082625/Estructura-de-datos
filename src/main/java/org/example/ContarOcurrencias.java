package org.example;
import java.util.List;

public class ContarOcurrencias {
    public static int contar(List<Integer> lista, int num) {
        if (lista.isEmpty()) return 0;
        int primero = lista.getFirst();
        if (primero == num) {
            return 1 + contar(lista.subList(1, lista.size()), num);
        } else {
            return contar(lista.subList(1, lista.size()), num);
        }
    }

    public static void main(String[] args) {
        List<Integer> numeros = List.of(2, 4, 2, 5, 2, 7);
        System.out.println(contar(numeros, 2));
    }
}