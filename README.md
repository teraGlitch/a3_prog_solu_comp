# Sistema de Cadastro de Usuários, Projetos e Equipes

## Objetivo do Projeto

Este projeto foi desenvolvido para a Avaliação A3 da UC de Programação de Soluções Computacionais. O objetivo é demonstrar os conceitos fundamentais de Programação Orientada a Objetos (POO) em Java, incluindo:
- Classes, objetos, encapsulamento, herança e polimorfismo
- Uso de coleções (ArrayList)
- Entrada e saída de dados via javax.swing
- Tratamento de erros com try/catch

O sistema permite:
- Cadastro e listagem de usuários (Administrador, Gerente, Colaborador)
- Cadastro, listagem e edição de projetos, com responsável e equipe associada
- Cadastro e listagem de equipes, com membros

## Como Executar

Abra o projeto em sua IDE e execute o método `main` da classe `Main`.

Alternativamente, você pode compilar e executar via linha de comando:

1. Certifique-se de ter o Java instalado (JDK 8 ou superior).
2. Compile todos os arquivos Java na pasta `src`:

   ```cmd
   javac -d bin src\*.java
   ```

3. Execute o programa a partir da pasta `bin`:

   ```cmd
   java Main
   ```

4. Comece cadastrando um Administrador para operar o sistema. Então, siga as instruções do menu para cadastrar e listar usuários, projetos e equipes.

---

**Observação:**
- Todos os dados são armazenados em memória (ArrayList) durante a execução.
- O código está comentado e organizado para facilitar o entendimento dos conceitos de POO.