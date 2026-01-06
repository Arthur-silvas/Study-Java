import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Hashmap, LinkedHashMap TreeMap
        Map<Integer, Alunos> map = new HashMap<>();

        Alunos aluno1 = new Alunos("Arthur" , 23);
        Alunos aluno2 = new Alunos("Marcos" , 15);
        Alunos aluno3 = new Alunos("Fernando" , 18);
        Alunos aluno4 = new Alunos("Lucas" , 56);

        map.put(1, aluno1);
        map.put(2, aluno2);
        map.put(3, aluno3);
        map.put(4, aluno4);


         System.out.println("O registro é: " + map.containsKey("Arthur"));

         Scanner sc = new Scanner(System.in);

         String novoNome;
         Integer novaIdade;

         //Quando a key criado é igual à uma já existente o sistema sobreescrve o atual
         System.out.print("Digite o nome do novo registro: ");
         novoNome = sc.nextLine();
         System.out.print("Digite a idade do registro: ");
         novaIdade = sc.nextInt();

         //Adicionando itens
         //map.put(novoNome, novaIdade);

         //removendo
         //map.remove("Arthur");



        //record views
        for (Map.Entry<Integer, Alunos> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " | " + entry.getValue());
        }

   }
}