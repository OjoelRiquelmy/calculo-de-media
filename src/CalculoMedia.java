public class CalculoMedia {

    public static void main (String[] args) {

//        aluno 1
        double nota1Aluno1 = 8.0;
        double nota2Aluno1 = 7.0;
        double nota3Aluno1 = 8.0;
        double nota4Aluno1 = 9.0;

        double somaAluno1 = nota1Aluno1 + nota2Aluno1 + nota3Aluno1 + nota4Aluno1;
        double mediaAluno1 = somaAluno1 / 4;

//        aluno 2
        double nota1Aluno2 = 5.0;
        double nota2Aluno2 = 7.0;
        double nota3Aluno2 = 4.0;
        double nota4Aluno2 = 3.0;

        double somaAluno2 = nota1Aluno2 + nota2Aluno2 + nota3Aluno2 + nota4Aluno2;
        double mediaAluno2 = somaAluno2 / 4;

        // Resultado aluno 1
        System.out.println("Média do Aluno 1: " + mediaAluno1);

        // Resultado aluno 2
        System.out.println("Média do Aluno 2: " + mediaAluno2);
    }
}
