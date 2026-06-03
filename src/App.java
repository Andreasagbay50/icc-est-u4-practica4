import java.util.concurrent.Callable;

import controllers.SortPersonaMethods;
import models.Persona;
import models.Resultado;
import utils.Benchmarking;

public class App {
    public static void main(String[] args) throws Exception {
        SortPersonaMethods metodos= new SortPersonaMethods();
        int [] pruebas = new int [] {10000,50000,100000};
        for (int  size : pruebas) {
            ejecutarEscenarioDesordenado(size, metodos);
            ejecutarEscenarioCasiOrdenado(size, metodos);
           

        }
       


        
    }
    public static void ejecutarEscenarioDesordenado(int size, SortPersonaMethods metodos){
        Persona[] base = generarPersona(size);
        Persona[] copiaInsercion=base.clone();
        Persona[] copiaQuickSort = base.clone();

        Callable<Void> insertion=() -> {
            metodos.insertionSort(copiaInsercion);
            return null;
        };
        Callable<Void> quick=()-> {
            metodos.quickSort(copiaQuickSort, 0, copiaQuickSort.length -1);
            return null;
        };
        Resultado r1=Benchmarking.medirTiempo(insertion, "Inserccion", "Desordenado",size);
        Resultado r2=Benchmarking.medirTiempo(quick , "QuickSort" , "Desordenado",size );
        System.out.println(r1);
        System.out.println(r2);

    }
    public static void desordenadoUnPoco(Persona[] personas){
        int porcentajeAlterar=0;
        int intercambios= (personas.length*porcentajeAlterar/100);
        for(int i=0;i<intercambios;i++){
            int indx1=(int)(Math.random()* personas.length);
            int indx2=(int) (Math.random()*personas.length);
            Persona tem=personas[indx1];
            personas[indx1]=personas[indx2];
            personas[indx2]=tem;
        }
    }
    public static void ejecutarEscenarioCasiOrdenado(int size, SortPersonaMethods metodos){
        Persona[] base=generarPersona(size);

        metodos.quickSort(base,0,base.length-1);
        desordenadoUnPoco(base);

        Persona[] copiaInsercion=base.clone();
        Persona[] copiaQuickSort = base.clone();

        Callable<Void> insertion=()->{
            metodos.insertionSort(copiaInsercion);
            return null;
        };
        Callable<Void> quick=()-> {
            metodos.quickSort(copiaQuickSort, 0, copiaQuickSort.length -1);
            return null;
        };
        Resultado r1=Benchmarking.medirTiempo(insertion, "Inserccion", "Casi ordenado", size);
        Resultado r2=Benchmarking.medirTiempo(quick, "Quick", "Casi ordenado", size);
        System.out.println(r1);
        System.out.println(r2);


    }
    public static Persona[] generarPersona(int cantidad) {
        Persona [] personas = new Persona[cantidad];
        for(int i = 0;i<cantidad;i++){
            String nombre= "Persona " + (i+1);
            int edad=(int) (Math.random()*10);
            personas[i]= new Persona(nombre,edad);
        }
        return personas;
        
    }
    
}
