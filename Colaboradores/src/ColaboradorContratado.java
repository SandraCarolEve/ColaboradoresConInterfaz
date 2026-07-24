public class ColaboradorContratado extends Colaborador implements IRemunerable {
    private int diasTrabajadosMes;
    private int sueldoBase;

    public ColaboradorContratado(int id, String nombre, int diasTrabajados, int sueldoBase) {
        super(id, nombre);
        this.diasTrabajadosMes = diasTrabajados;
        this.sueldoBase = sueldoBase;
    }

    public int calcularSueldo() {
        int sueldo = 0;
        if (diasTrabajadosMes < 30) {
            sueldo = diasTrabajadosMes * (sueldoBase/30);
        } else {
            sueldo = sueldoBase;
        }
        
        return sueldo;
    }

    @Override
    public int calcularRemuneracion() {
        return this.calcularSueldo();
    }

    public int getDiasTrabajadosMes() {
        return diasTrabajadosMes;
    }

    public void setDiasTrabajadosMes(int diasTrabajadosMes) {
        this.diasTrabajadosMes = diasTrabajadosMes;
    }

    public int getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(int sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

}