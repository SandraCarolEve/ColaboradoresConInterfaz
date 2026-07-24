public class ColaboradorAHonorarios extends Colaborador implements IRemunerable {
    int valorHora;
    int horasTrabajadas;
        

    public ColaboradorAHonorarios(int id, String nombre, int valorHora, int horasTrabajadas) {
        super(id, nombre);
        this.valorHora = valorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public int calcularSueldo() {
        int sueldo = 0;
        sueldo = horasTrabajadas * valorHora;
        return sueldo;
    }

    @Override
    public int calcularRemuneracion() {
        return this.calcularSueldo();
    }

    public int getValorHora() {
        return valorHora;
    }

    public void setValorHora(int valorHora) {
        this.valorHora = valorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

}