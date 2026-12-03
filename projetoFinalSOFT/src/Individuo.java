import java.util.Scanner;

public class Individuo {
    private Endereco endereco;
    private String nome;
    private String telefone;
    private String email;
    private String cpf;
    private String cnpj;

    public Individuo(){
        this.cpf =null;
        this.endereco = null;
        this.nome = null;
        this.telefone = null;
        this.email = null;
        this.cnpj = null;
    }


    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getCpf() {
        return cpf;
    }

    public boolean setCpf(String cpf) {
        if(cpfValido(cpf)) {
            this.cpf = cpf;
            return true;
        }
        return false;
    }

    private boolean cpfValido(String c) {
        if (c.length() != 11) {
            return false;
        }
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < 11; i++) {
            int a = c.charAt(i) - '0';
            sum1 += (11 - i) * a;
            sum2 -= (12 - i) * a;
        }
        int first = c.charAt(9) - '0';
        int second = c.charAt(10) - '0';
        if (sum1 % 11 != first) {
            return false;
        }

        sum2 += sum1 * 2;
        if (sum2 % 11 != second) {
            return false;
        }

        return true;
    }

    public Endereco getEndereco(){
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return  "nome: " + nome +
                "\ntelefone: " + telefone +
                "\nemail: " + email +
                "\nCPF: " + cpf +
                "\nCNPJ" + cnpj + "\n"+
                endereco.toString();

    }
}
