public class Main {
    public static void main(String[] args) {
        //Criação do objeto aluno
        Aluno novoAluno = new Aluno("Maria", 20, "Sistemas de Informação");
        novoAluno.matricular();
        novoAluno.cadastrarNotas(8.5, 9);
        novoAluno.exibirInformacoes();
        novoAluno.calcularMedia();
        novoAluno.verificarAprovacao();
        novoAluno.cancelarMatricula();
    }
}