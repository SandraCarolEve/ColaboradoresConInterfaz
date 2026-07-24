public abstract class Colaborador {
    private int id;
    private String nombre;
    
    public Colaborador(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    protected abstract int calcularSueldo ();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}