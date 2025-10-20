public class Auto {
    private String placa;
    private String modelo;
    private String marca;
    private int anio;

    public Auto(String placa, String modelo, String marca, int anio) {
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
        this.anio = anio;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "\n-----------Auto-----------" +
                "\nPlaca: " + placa +
                "\nModelo: " + modelo +
                "\nMarca: " + marca +
                "\nAño: " + anio ;
    }
}
