package main.java.com.finanzas.modelo.roles;

public class Consultor extends Usuario {

    private int edad;
    private double limiteGastoMensual;

    public Consultor(String nombre, String email, int edad, double limiteGastoMensual) {
        super(nombre, email, Rol.CONSULTOR);
        this.edad = edad;
        this.limiteGastoMensual = limiteGastoMensual;
    }

    @Override
    public String getSaludo() {
        return String.format("👤 Hola, %s. Puedes consultar los reportes familiares.", getNombre());
    }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public double getLimiteGastoMensual() { return limiteGastoMensual; }
    public void setLimiteGastoMensual(double limite) { this.limiteGastoMensual = limite; }
}