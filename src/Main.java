void main() {
    Set<Pessoa> pessoas = new HashSet<>();
    pessoas.add(new Pessoa("Carla", 22));
    pessoas.add(new Pessoa("Carla", 22));
    pessoas.add(new Pessoa("Carla", 22));

    pessoas.forEach(System.out::println);
    System.out.printf("Número total: %d\n", pessoas.size());
    System.out.println("-------------------");
    System.out.println("""
            Com a implementação dos métodos equals e hashCode, os objetos são comparados de forma personalizada pelos seus campos,
            então o hashSet considera os objetos iguais, não adicionando dúplicas. Sem a implementação, utilizando os métodos padrões,
            as comparações aconteceriam a nível de endereço de memória, considerando os objetos diferentes.
            """);
}