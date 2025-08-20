package model;

public abstract class Personagem {
    // atributos
    private String nome;
    private int vida;
    private int ataque;
    private int defesa;

    // Construtor
    public Personagem(String nome, int vida, int ataque, int defesa){
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    // getters and setters
      public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getVida() {
        return vida;
    }
    public void setVida(int vida) {
        this.vida = vida;
    }
    public int getAtaque() {
        return ataque;
    }
    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    public int getDefesa() {
        return defesa;
    }
    public void setDefesa(int defesa) {
        this.defesa = defesa;
    }

    

    //metodos principais
    public void atacar(Personagem alvo){
        int dano = this.ataque - alvo.defesa;
        
        if (dano < 0){
            dano = 0;
        }
        alvo.vida -= dano;
        if(alvo.vida < 0){
            alvo.vida = 0;
        }
        System.out.println(this.nome + " atacou " + alvo.nome + " causando " + dano + " de dano!");
    }
    public boolean estaVivo(){
        boolean estaVivo = true;
        if(vida <= 0){
            estaVivo = false;
        } else{
            estaVivo = true;
        }
        return estaVivo;
    }
    public void mostraStatus(){
        System.out.printf("NOME: %s \n", nome);
        System.out.printf("ATAQUE: %d \n", ataque);
        System.out.printf("DEFESA %d \n", defesa);
        System.out.printf("VIDA %d \n", vida);
    }
  
}
