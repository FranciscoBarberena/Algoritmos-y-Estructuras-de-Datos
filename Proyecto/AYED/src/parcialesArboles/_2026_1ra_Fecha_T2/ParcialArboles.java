/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package parcialesArboles._2026_1ra_Fecha_T2;

import tp2.ejercicio1.BinaryTree;

/**
 *
 * @author Fran
 */
public class ParcialArboles {

    public static int diferenciaHojasInternos(BinaryTree<Integer> arbol) {
        if (arbol == null || arbol.isEmpty()) {
            return 0;
        }
        return recorrerYCalcular(arbol);
    }

    private static int recorrerYCalcular(BinaryTree<Integer> nodo) {
        int subtotal = 0;
        int dato = nodo.getData();

        if (nodo.isLeaf() && dato % 2 == 0) {
            subtotal += dato;
        }
        
        if (!nodo.isLeaf() && dato % 2 != 0 && nodo.hasLeftChild() && nodo.hasRightChild()) {
            subtotal -= dato;
        }

        if (nodo.hasLeftChild()) {
            subtotal += recorrerYCalcular(nodo.getLeftChild());
        }
        if (nodo.hasRightChild()) {
            subtotal += recorrerYCalcular(nodo.getRightChild());
        }

        return subtotal;
    }
}
