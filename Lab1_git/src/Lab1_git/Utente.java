package Lab1_git;

public class Utente {
    private String nome;
    private String genero;
    private int idade;
    private float altura;
    private int peso;

    // Construtor com todos os parâmetros
    public Utente(String nome, String genero, int idade, float altura, int peso) {
        this.nome = nome;
        this.genero = genero;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }

    /**
     * @return the idade
     */
    public int getIdade() {
        return idade;
    }

    /**
     * @param idade the idade to set
     */
    public void setIdade(int idade) {
        this.idade = idade;
    }

    /**
     * @return the altura
     */
    public float getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(float altura) {
        this.altura = altura;
    }

    /**
     * @return the peso
     */
    public int getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(int peso) {
        this.peso = peso;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @return the genero
     */
    public String getGenero() {
        return genero;
    }

    @Override
    public String toString() {
        return "Utente [nome=" + nome + ", genero=" + genero + ", idade=" + idade + ", altura=" + altura + ", peso=" + peso
                + "]";
    }

    /**
     * Calcula o Índice de Massa Corporal (IMC).
     * @return o valor do IMC
     */
    public float calcularIMC() {
        return peso / (altura * altura);
    }
}
