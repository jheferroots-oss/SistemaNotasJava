/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemanotas;

/**
 *
 * @author dark_
 */
public class SistemaNotas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<Alumno> lista = new ArrayList<>();
        // Aquí él usará tu clase Alumno:
        lista.add(new Alumno("Juan Perez", 14.5, 16.0));

        for (Alumno a : lista) {
            System.out.println(a.getNombre() + " - Promedio: " + a.calcularPromedio());
        }
    }
    
}
