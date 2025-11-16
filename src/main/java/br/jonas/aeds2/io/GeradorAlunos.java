package br.jonas.aeds2.io;

import br.jonas.aeds2.model.Alunos;
import lombok.NoArgsConstructor;
import net.datafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@NoArgsConstructor
public class GeradorAlunos {

    private Faker faker = new Faker(new Locale("pt", "BR"));
    private String[] cursos = {"Engenharia de Computação", "Engenharia de Produção", "Engenharia Elétrica",
            "Sistemas de Informação", "Economia", "Direito", "Ciência da Computação", "Engenharia Mecatrônica",
            "Administração", "Engenharia Mecânica"};

    public List<Alunos> gerarAlunos(int qtdRegistros) {

        List<Alunos> alunos = new ArrayList<>();

        for (int i = 0; i < qtdRegistros; i++) {

            Alunos aluno = new Alunos (
                    faker.number().numberBetween(100_000_000, 999_999_999),
                    faker.name().fullName(),
                    faker.cpf().valid(false),
                    cursos[faker.random().nextInt(cursos.length)],
                    faker.name().femaleFirstName() + " " + faker.name().lastName(),
                    faker.name().maleFirstName() + " " + faker.name().lastName(),
                    faker.number().numberBetween(2018, 2025),
                    faker.number().randomDouble(2, 0, 10)
            );

            alunos.add(aluno);
        }

        return alunos;
    }

}
