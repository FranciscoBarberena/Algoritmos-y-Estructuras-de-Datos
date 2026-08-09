/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package parcialesGrafos._2026_1ra_Fecha_T1;

/**
 *
 * @author Fran
 */
import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;
import tp5.ejercicio01.Edge;
import tp5.ejercicio01.Graph;
import tp5.ejercicio01.Vertex;

import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;

public class ParcialGrafos { // 1. Nombre de clase exigido

    // 2. Firma exacta exigida por el enunciado
    public List<String> rutaConCifrado(Graph<String> red, String origen, String destino) {
        List<String> caminoActual = new LinkedList<>(); 
        List<String> caminoFinal = new LinkedList<>();  
        
        if (red != null && !red.isEmpty()) {
            // 3. Usamos el parámetro 'origen' en lugar del string hardcodeado
            Vertex<String> vInicio = red.search(origen); 
            Vertex<String> vDestino = red.search(destino);
            
            if (vInicio != null && vDestino != null) {
                boolean[] marca = new boolean[red.getSize()];
                
                // El enunciado dice: "La IA parte desde el origen con modo PAR". 
                // Le pasamos 'true' inicial, lo cual es correcto.
                dfs(red, vInicio, destino, marca, caminoActual, caminoFinal, true);
            }
        }
        
        return caminoFinal; 
    }

    private boolean dfs(Graph<String> grafo, Vertex<String> actual, String destino, 
                        boolean[] marca, List<String> caminoActual, List<String> caminoFinal, boolean modoPar) {
        
        boolean encontre = false;
        marca[actual.getPosition()] = true;
        caminoActual.add(actual.getData());
        
        if (actual.getData().equals(destino)) {
            caminoFinal.addAll(caminoActual);
            encontre = true;
        } else {
            List<Edge<String>> adyacentes = grafo.getEdges(actual);
            Iterator<Edge<String>> it = adyacentes.iterator();
            
            while (it.hasNext() && !encontre) {
                Edge<String> arista = it.next();
                Vertex<String> vSig = arista.getTarget();
                
                if (!marca[vSig.getPosition()]) {
                    // Tu lógica booleana magistral
                    boolean puedoIr = (arista.getWeight() % 2 == 0) == modoPar;

                    if (puedoIr) {
                        encontre = dfs(grafo, vSig, destino, marca, caminoActual, caminoFinal, !modoPar);
                    }
                }
            }
        }
        
        // Backtracking incondicional: funciona perfecto porque la respuesta
        // ganadora ya está a salvo en 'caminoFinal'.
        marca[actual.getPosition()] = false;
        caminoActual.remove(caminoActual.size() - 1);
        
        return encontre;
    }
}
