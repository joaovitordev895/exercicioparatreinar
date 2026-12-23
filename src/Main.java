void main() {
    
    Scanner sc = new Scanner(System.in);

    Aluno aluno= new Aluno();

    HashMap<String,Integer> map = new HashMap<>();

    for (int i = 0; i < 4; i++) {
        System.out.println("Digite o nome do aluno: ");
        aluno.nome=sc.nextLine();

        System.out.println("Digite a nota do aluno: ");
        aluno.nota=sc.nextInt();
        sc.nextLine();

        if (aluno.nota >= 6){
            System.out.println("O aluno " + aluno.nome + " foi aprovado com nota " + aluno.nota);
        }else {
            System.out.println("O aluno " + aluno.nome + " foi reprovado com nota " + aluno.nota);
        }

        map.put(aluno.nome,aluno.nota);


    }
        System.out.println(map);

    System.out.println("Digite o nome do aluno que deseja buscar: ");
    String nomeBusca = sc.nextLine();


        if (map.containsKey(nomeBusca)) {
            System.out.println("achamos o " + nomeBusca);
            System.out.println("sua nota e  " + map.get(nomeBusca));

            System.out.println("quero ver se apareceu");
            System.out.println("sl tio");
            System.out.println("testando a branch");

            System.out.println("desfazendo um commit");
            System.out.println("desfazendo outro commit");
        }
}
