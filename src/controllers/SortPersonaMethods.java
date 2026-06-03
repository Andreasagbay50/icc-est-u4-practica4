package controllers;

import models.Persona;

public class SortPersonaMethods {
    public void insertionSort (Persona[] personas){
        int n = personas.length;
        for(int i = 1 ; i < n ; i++){
            Persona ord = personas[i];
            int j = i -1;
            while(j>=0 && personas[j].getCriterioOrdenamiento() > ord.getCriterioOrdenamiento()){
                personas[j + 1 ] = personas[j];
                j--;

            }
            personas[j + 1 ] =  ord;
        }        
    }
    public void quickSort(Persona[] personas, int inicio, int fin) {
    if (inicio < fin) {
        int indicePivote = particionar(personas, inicio, fin);
        quickSort(personas, inicio, indicePivote - 1);
        quickSort(personas, indicePivote + 1, fin);
    }
}

private int particionar(Persona[] personas, int inicio, int fin) {
   Persona pivote = personas[inicio + (fin - inicio) / 2];
    
    int i = inicio - 1;
    int j = fin + 1;

    while (true) {
        // Mover el apuntador izquierdo a la derecha mientras los elementos sean menores
        do {
            i++;
        } while (personas[i].getCriterioOrdenamiento() < pivote.getCriterioOrdenamiento());

        // Mover el apuntador derecho a la izquierda mientras los elementos sean mayores
        do {
            j--;
        } while (personas[j].getCriterioOrdenamiento() > pivote.getCriterioOrdenamiento());

        // Si los apuntadores se cruzan, la partición ha terminado
        if (i >= j) {
            return j;
        }

        // Si encontramos elementos fuera de lugar en ambos lados, los intercambiamos
        intercambiar(personas, i, j);
    }
}

private void intercambiar(Persona[] personas, int i, int j) {
    Persona aux = personas[i];
    personas[i] = personas[j];
    personas[j] = aux;
}
}
