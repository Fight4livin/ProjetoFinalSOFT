import java.util.Scanner;

public class Endereco {
    private String cep;
    private String cidade;
    private String estado;
    private String rua;
    private String num;

    public Endereco(){
        this.cep = null;
        this.cidade = null;
        this.estado = null;
        this.rua = null;
        this.num = null;
    }

    public String getCep() {
        return cep;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getRua() {
        return rua;
    }

    public String getNum() {
        return num;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public void setNum(String num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "CEP: " + cep +
                "\nCidade: " + cidade +
                "\nEstado: " + estado +
                "\nRua: " + rua +
                "\nNúmero: " + num + "\n";
    }
}
