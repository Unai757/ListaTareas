import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Creamos la lista
        List<String> listaTareas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int decision;
        String tarea;
        int indice;
        //Haremos con un do while haciendo un menu interactivo
        do {
            System.out.println("-------------------------------------------------");
            System.out.println("Dime la tarea que quieres hacer");
            System.out.println("1-Añadir tarea al final");
            System.out.println("2-Insertar una tarea en una posicion concreta");
            System.out.println("3-Eliminar una tarea en una posicion concreta");
            System.out.println("4-Mostrar todas las tareas numeradas");
            System.out.println("0-Salir");
            System.out.println("-------------------------------------------------");
            decision = sc.nextInt();
            sc.nextLine();
            switch (decision) {
                //En este caso hacemos que añada una tarea al final
                case 1:
                    System.out.println("¿Que tarea quieres añadir?");
                    tarea = sc.nextLine();
                    listaTareas.add(tarea);
                    System.out.println("La tarea " + tarea + " ha sido añadida!");
                    break;
                    //En este caso añadiremos una tarea en un índice específico
                    case 2:
                    System.out.println("¿Que tarea quieres añadir?");
                    tarea = sc.nextLine();
                    System.out.println("¿En que indice la quieres añadir?");
                    indice = sc.nextInt();
                    //Aquí comprobamos que el índice pueda ser añadido siendo que si es mayor que el tamaño de la lista o es menor que 0 no se puede añadir
                    if (indice > listaTareas.size() - 1 || indice < 0) {
                        System.out.println("No puedes añadir la tarea en ese indice");
                        continue;
                    } else {
                        listaTareas.add(indice, tarea);
                        System.out.println("La tarea " + tarea + " en el indice " +  indice + "ha sido añadida");
                    break;
                    }
                //En este caso haremos que elimine tareas utilizando su índice
                    case 3:
                    System.out.println("Que tarea quieres eliminar?(dime su indice)");
                    indice = sc.nextInt();
                    listaTareas.remove(indice);
                    System.out.println("La tarea en el indice " + indice + "ha sido eliminada ");
                    break;
               //En este mostramos todas las tareas que hay
                case 4:
                    for (String listaTarea : listaTareas) {
                        System.out.println(listaTarea);

                    }
                    break;
                case 0:
                    break;


            }

        } while (decision != 0);
    }
}
