public class email {
    private String endereco;
    private String rotulo;

    public email(String endereco, String rotulo) {
        this.endereco = endereco;
        this.rotulo = rotulo.toLowerCase(); 
    }

    public String getEndereco() {
        return endereco;
    }

    public String getRotulo() {
        return rotulo;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setRotulo(String rotulo) {
        this.rotulo = rotulo.toLowerCase();
    }

    @Override
    public String toString() {
        String rotuloDisplay = rotulo.substring(0, 1).toUpperCase() + rotulo.substring(1);
        return "[" + rotuloDisplay + "] " + endereco;
    }
}
