import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static java.util.Date Date;
    private static LocalDate localDate;

    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setcargaHoraria(2);
        curso1.setDescricao("Descricao 1");
        curso1.setTitulo("Titulo 1");

        Curso curso2 = new Curso();
        curso2.setcargaHoraria(2);
        curso2.setDescricao("Descricao 2");
        curso2.setTitulo("Titulo 2");

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setDescricao("Descricao 3");
        mentoria1.setTitulo("Titulo 3");
        mentoria1.setData(localDate.now());



        Bootcamp bootcamp=new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDecricao("Description");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria1);


        Dev devCamila = new Dev();
        devCamila.setNome("Camila Java");

        Dev devCesar = new Dev();
        devCesar.setNome("Cesar Java");

        devCesar.inscreverBootcamp(bootcamp);
        devCamila.inscreverBootcamp(bootcamp);



        System.out.println("Conteudos inscritos:"+ devCamila.getConteudosInscritos());
        System.out.println("Conteudos inscritos:"+ devCesar.getConteudosInscritos());

        devCesar.progredir();
        devCamila.progredir();

        System.out.println("Conteudos concluidos:"+ devCamila.getConteudosConcluidos());
        System.out.println("Conteudos concluidos:"+ devCesar.getConteudosConcluidos());

        System.out.println("XP: " + devCesar.calcularTotalXp());
        System.out.println("XP: " + devCamila.calcularTotalXp());


    }
}