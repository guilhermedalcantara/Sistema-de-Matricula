import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Pessoa> pessoas = new ArrayList<>();
        List<Aluno> alunos = new ArrayList<>();
        List<Curso> cursos = new ArrayList<>();

        boolean opcao = true;
        while (opcao) {
            System.out.println("=== MENU ===");
            System.out.println("1 - Cadastrar Pessoa: ");
            System.out.println("2 - Fazer Matrícula: ");
            System.out.println("3 - Cadastrar Curso: ");
            System.out.println("4 - Escolher Curso: ");
            System.out.println("5 - Remover Aluno do Curso: ");
            System.out.println("6 - Sair: ");

            int escolha = sc.nextInt();
            sc.nextLine();
            switch (escolha) {
                case 1:
                    System.out.println("Nome: ");
                    String nome = sc.nextLine();

                    System.out.println("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.println("Ano: ");
                    int ano = sc.nextInt();
                    System.out.println("Mes: ");
                    int mes = sc.nextInt();
                    System.out.println("Dia: ");
                    int dia = sc.nextInt();
                    sc.nextLine();

                    pessoas.add(new Pessoa(nome, cpf, LocalDate.of(ano, mes, dia)));
                    break;

                case 2:
                    System.out.println("Digite o cpf da pessoa quer cadastrar: ");
                    String buscaCpf = sc.nextLine();
                    Pessoa pessoaSelecionada = null;
                    for (Pessoa p : pessoas) {
                        if (p.getCpf().equals(buscaCpf)) {
                            pessoaSelecionada = p;
                            break;
                            }
                        }
                        if (pessoaSelecionada == null) {
                            System.out.println("Cpf não existe, cadastre primeiro!");
                            break;
                        }
                        System.out.println("Matricula: ");
                        String matricula = sc.nextLine();

                    alunos.add(new Aluno(pessoaSelecionada.getNome(), pessoaSelecionada.getCpf(), pessoaSelecionada.getDataNascimento(), matricula));
                    break;

                case 3:
                    System.out.println("Coloque o nome do Curso: ");
                    String nomeCurso = sc.nextLine();

                    System.out.println("Tempo de Duração do Curso: ");
                    int duracaoAnos = sc.nextInt();

                    cursos.add(new Curso(nomeCurso, duracaoAnos));
                    break;

                case 4:
                    System.out.println("Digite a matrícula do Aluno: ");
                    String buscaMatricula = sc.nextLine();
                    Aluno matriculaSelecionada = null;
                    for (Aluno a : alunos) {
                        if(a.getMatricula().equals(buscaMatricula)) {
                            matriculaSelecionada = a;
                            break;
                        }
                    }

                    if (matriculaSelecionada == null) {
                        System.out.println("Matrícula não encontrada, digite novamente");
                        break;
                    }

                    System.out.println("Digite o Nome do curso que quer se matricular");
                    String nomeCursoSelecionado = sc.nextLine();
                    Curso cursoSelecionado = null;

                    for (Curso c : cursos) {
                        if (c.getNomeCurso().equals(nomeCursoSelecionado)) {
                            cursoSelecionado = c;
                            break;
                        }
                    }

                    if (cursoSelecionado == null) {
                        System.out.println("Curso não Encontrado!");
                        break;
                    }

                    cursoSelecionado.adicionarAluno(matriculaSelecionada);

                    System.out.println("Aluno " + matriculaSelecionada.getNome() + " matriculado no curso " + cursoSelecionado.getNomeCurso());
                    break;

                case 5:
                    System.out.println("Digite a matrícula do aluno que quer remover: ");
                    String matriculaRemover = sc.nextLine();
                    Aluno alunoParaRemover = null;

                    for (Aluno a : alunos) {
                        if (a.getMatricula().equals(matriculaRemover)) {
                            alunoParaRemover = a;
                            break;
                        }
                    }

                    if (alunoParaRemover == null) {
                        System.out.println("Matrícula não encontrada");
                        break;
                    }

                    System.out.println("Digite o nome do curso do qual deseja remover o aluno:");
                    String cursoRemover = sc.nextLine();
                    Curso cursoParaRemover = null;

                    for (Curso c : cursos) {
                        if (c.getNomeCurso().equals(cursoRemover)) {
                            cursoParaRemover = c;
                            break;
                        }
                    }

                    if (cursoParaRemover == null) {
                        System.out.println("Curso não encontrado!");
                        break;
                    }

                    boolean removido = cursoParaRemover.getAlunosMatriculados().remove(alunoParaRemover);

                    if (removido) {
                        System.out.println("Aluno removido com sucesso do curso!");
                    } else {
                        System.out.println("O aluno não está matriculado nesse curso.");
                    }
                    break;

                case 6:
                    opcao = false;
                    System.out.println("Cadastro Encerrado!");
                    break;
            }

            System.out.println("\n--- Pessoas Cadastradas ---");
            for (Pessoa p : pessoas) {
                System.out.println(p.getNome() + " - " + p.getIdade() + " anos - CPF: " + p.getCpf() + " - Nascimento: "
                        + p.getDataNascimento());
            }

            System.out.println("\n--- Alunos Cadastrados ---");
            for (Aluno a : alunos) {
                System.out.println(a.getNome() + " - " + a.getIdade() + " anos - CPF: " + a.getCpf()
                        + " - Nascimento: " + a.getDataNascimento() + " - Matrícula: " + a.getMatricula());
            }

            System.out.println("\n--- Cursos Cadastrados ---");
            for (Curso c : cursos) {
                System.out.println("Curso: " + c.getNomeCurso() + " - Duração: " + c.getDuracaoAnos() + " anos");
                System.out.println("Alunos matriculados:");
                for (Aluno a : c.getAlunosMatriculados()) {
                    System.out.println("   -> " + a.getNome() + " (" + a.getMatricula() + ")");
                }
            }
        }
        sc.close();
    }
}