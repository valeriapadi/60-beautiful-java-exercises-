
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopoo;

/**
 *
 * @author SENA
 */

class TermometroDigital {
    //1. artributos privados 
    private String nombre;
    private double temperatura;
    private boolean encendido;
    // Limites permitidos de temperatura
    private static final double MIN_TEMPERATURA = -50.0;
    private static final double MAX_TEMPERATURA = 150.0;

    // 2. Constructor parametrizado
    public TermometroDigital(String nombre,
                             double temperatura,
                             boolean encendido) {

        setNombre(nombre);
        setTemperatura(temperatura);
        this.encendido = encendido;
    }

    // 3. Metodo mutador para el nombre
    public void setNombre(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El nombre no puede estar vacio."
            );
        }

        this.nombre = nombre;
    }

    // 4. Metodo mutador para la temperatura
    public void setTemperatura(double temperatura) {

        if (!Double.isFinite(temperatura)) {
            throw new IllegalArgumentException(
                "La temperatura debe ser un numero valido."
            );
        }

        if (temperatura < MIN_TEMPERATURA ||
            temperatura > MAX_TEMPERATURA) {

            throw new IllegalArgumentException(
                "Temperatura fuera del rango permitido."
            );
        }

        this.temperatura = temperatura;
    }

    // 5. Metodo mutador para encender y apagar
    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    // 6. Metodos accesores (GETTERS)
    public String getNombre() {
        return nombre;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public boolean isEncendido() {
        return encendido;
    }

    // 7. Metodo para actualizar la lectura
    public void actualizarTemperatura(double nuevaTemperatura) {

        if (!encendido) {
            throw new IllegalStateException(
                "El termometro esta apagado."
            );
        }

        setTemperatura(nuevaTemperatura);
    }
    public void alternar() {
        this.encendido =!this.encendido;

    }

    // 8. Metodo para mostrar la informacion
    public void mostrarInformacion() {

        System.out.println("===== TERMOMETRO DIGITAL =====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Temperatura: " + temperatura + " °C");

        if (encendido) {
            System.out.println("Estado: Encendido");
        } else {
            System.out.println("Estado: Apagado");
        }

        System.out.println("==============================");
    }

}
        








public class Ejerciciopoo {

 public static void main(String[] args) {


        System.out.println("INICIANDO SISTEMA IOT");

        // 1. Crear el objeto termometro
        TermometroDigital termometro =
            new TermometroDigital("Sensor Sala", 25.5, true);

        // 2. Mostrar informacion inicial
        termometro.mostrarInformacion();
        
        termometro.alternar();
      
        // 3. Cambiar la temperatura
        System.out.println("\nActualizando temperatura...");

        termometro.setTemperatura(30.5);

        termometro.mostrarInformacion();

        // 4. Actualizar lectura del sensor
        System.out.println("\nNueva lectura del sensor:");

        termometro.actualizarTemperatura(35.0);

        termometro.mostrarInformacion();

        // 5. Probar temperatura fuera del rango
        System.out.println("\nProbando temperatura incorrecta:");

        try {
            termometro.setTemperatura(200);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 6. Probar nombre vacio
        System.out.println("\nProbando nombre vacio:");

        try {
            termometro.setNombre("");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 7. Apagar el termometro
        System.out.println("\nApagando termometro...");

        termometro.setEncendido(false);

        termometro.mostrarInformacion();

        // 8. Intentar actualizar estando apagado
        System.out.println("\nIntentando actualizar apagado:");

        try {
            termometro.actualizarTemperatura(40.0);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 9. Mostrar estado final
        System.out.println("\nESTADO FINAL DEL SISTEMA:");

        termometro.mostrarInformacion();

        System.out.println("\nFIN DEL PROGRAMA");{
    }


}
}