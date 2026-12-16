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

        map.put(aluno.nome,aluno.nota);


    }
        System.out.println(map);


        if (map.containsKey("carlos")) {
            System.out.println("achamos o carai do carlos");
            System.out.println("sua nota e  " + aluno.nota);

            System.out.println("quero ver se apareceu");
            System.out.println("sl tio");
        }
}
