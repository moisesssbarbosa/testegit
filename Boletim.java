public class Boletim {
    double nota1;
    double nota2;

    public double mostrarMedia(double nota1, double nota2) {
        this.nota1 = nota1;
        this.nota2 = nota2;

        return (nota1 + nota2) / 2; 
    }
}