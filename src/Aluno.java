public class Aluno {
    // Atributos (característcas do aluno)
    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;

    // Construtor
    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    // Métodos getters e setters

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return this.curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    // Métodos comportamentais
    public void matricular() {
        if (!this.matriculado) {
            this.matriculado = true;
            System.out.println("Aluno matriculado com sucesso!");
        } else {
            System.out.println("Aluno já está matriculado.");
        }
    }

    public void cancelarMatricula() {
        if (this.matriculado) {
            this.matriculado = false;
            System.out.println("Matrícula cancelada.");
        } else {
            System.out.println("Aluno já está com matrícula inativa");
        }
    }

    public void verificarMaioridade() {
        if (idade > 18) {
            System.out.println("Aluno é maior de idade e pode participar de cursos noturnos.");
        } else {
            System.out.println("Aluno é menor de idade e não pode participar de cursos noturnos.");
        }
    }

    public void cadastrarNotas(double n1, double n2) {
        if (nota1 == 0 && nota2 == 0) {
            nota1 += n1;
            System.out.println("Cadastro da nota 1 realizado!");
            nota2 += n2;
            System.out.println("Cadastro da nota 2 realizado!");
        }
    }

    public double calcularMedia() {
        if (nota1 != 0 && nota2 != 0) {
            double media = (nota1 + nota2 / 2);
            return media;
        } else {
            return 0;
        }
    }

    public void verificarAprovacao() {
        if (this.calcularMedia() >= 6) {
            System.out.println("Aprovado");
        } else if (this.calcularMedia() < 6) {
            System.out.println("Reprovado");
        } else {
            System.out.println("Notas não cadastradas.");
        }
    }

    // Métodos para exibir informações
    public void exibirInformacoes() {
        System.out.println("=== Informações do Carro ===");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Curso: " + this.curso);
        System.out.println("Matriculado: " + this.matriculado);
        System.out.println("Nota 1: " + this.nota1);
        System.out.println("Nota 2: " + this.nota2);
    }
}