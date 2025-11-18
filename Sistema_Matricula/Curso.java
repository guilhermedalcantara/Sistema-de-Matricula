import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nomeCurso;
    private int duracaoAnos;
    private List<Aluno> alunosMatriculados;

    public Curso(String nomeCurso, int duracaoAnos) {
        this.nomeCurso = nomeCurso;
        this.duracaoAnos = duracaoAnos;
        this.alunosMatriculados = new ArrayList<>();
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public int getDuracaoAnos() {
        return duracaoAnos;
    }

    public void setDuracaoAnos(int duracaoAnos) {
        this.duracaoAnos = duracaoAnos;
    }

    public List<Aluno> getAlunosMatriculados() {
        return alunosMatriculados;
    }

    public void adicionarAluno(Aluno aluno) {
        alunosMatriculados.add(aluno);
    }
}
