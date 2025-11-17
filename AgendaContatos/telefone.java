public class telefone {
    private String numero;
    private String rotulo;

    public telefone(String numero, String rotulo) {
        this.numero = numero;
        this.rotulo = rotulo.toLowerCase(); 
    }

    public String getNumero() {
        return numero;
    }

    public String getRotulo() {
        return rotulo;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setRotulo(String rotulo) {
        this.rotulo = rotulo.toLowerCase();
    }

    @Override
    public String toString() {
        String rotuloDisplay = rotulo.substring(0, 1).toUpperCase() + rotulo.substring(1);
        return "[" + rotuloDisplay + "] " + numero;
    }
}
