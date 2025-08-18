# Arquitetura Pipe and Filter 

Este projeto é um **exemplo de implementação da arquitetura Pipe and Filter** utilizando a linguagem JAVA. O sistema lê dados de um arquivo, processa os dados de diferentes maneiras e grava os resultados em um novo arquivo.

## Proposta

O objetivo é criar um sistema flexível e modular que permita a adição de novos filtros no futuro, mantendo o encadeamento de processamento de forma organizada.

---

## Arquitetura Pipe and Filter

A arquitetura organiza o processamento em filtros independentes, que realizam transformações específicas nos dados. Os dados fluem entre os filtros por meio de "pipes", até a conclusão do processamento (Sommerville, Ian. Engenharia de Software, 2018, p.162).

---

## Filtros implementados

1. **Filtro 1 – Leitor de arquivo**
   - Responsável por abrir o arquivo de entrada e ler os dados.
   - Envia os dados brutos para o próximo filtro.

2. **Filtro 2 – Conversor para maiúsculas**
   - Recebe os dados do filtro anterior.
   - Converte todas as letras para maiúsculas.
   - Envia o resultado para o próximo filtro.

3. **Filtro 3 – Remover espaços em branco**
   - Recebe os dados do filtro anterior.
   - Remove todos os espaços em branco.
   - Envia o resultado para o próximo filtro.

4. **Filtro 4 – Escritor de arquivo**
   - Recebe os dados processados.
   - Grava os dados em um arquivo de saída.

---

## Diagrama de fluxo de dados
<img width="850" height="238" alt="image" src="https://github.com/user-attachments/assets/dd073522-78b4-457d-b6c2-505d2327470e" />


---

## Escalabilidade para futuros filtros

Para garantir que o sistema seja escalável:

- **Interface comum**: Todos os filtros seguem uma interface padrão (`process`), permitindo adicionar novos filtros facilmente.
- **Modularidade e encadeamento**: Cada filtro é independente e possui funcionalidade bem definida, garantindo que filtros possam ser adicionados ou removidos sem quebrar a cadeia.
- **Entradas e saídas padronizadas**: Garante compatibilidade entre todos os filtros.
- **Testes automatizados**: Permite validar que alterações não afetam a funcionalidade do sistema.

---

## Vantagens e desvantagens

### Vantagens
- **Reusabilidade**: Filtros podem ser reutilizados em outros pipelines.
- **Modularidade**: Alterações em um filtro não afetam os outros.
- **Facilidade de entendimento**: O fluxo de dados é linear e intuitivo.
- **Escalabilidade**: Novos filtros podem ser adicionados facilmente.

### Desvantagens
- **Dependência da ordem**: A sequência dos filtros pode ser determinante para o resultado correto.
- **Sobrecarga de processamento**: Cada filtro adiciona uma etapa extra, podendo impactar desempenho em grandes volumes de dados.
- **Depuração mais trabalhosa**: Problemas podem ocorrer em qualquer etapa da cadeia de filtros.

---

## Como rodar o sistema

1. Coloque o arquivo de entrada `inputFile.txt` na mesma pasta do código.  
2. Execute o programa.  
3. O resultado será salvo no arquivo `outputFile.txt`.  

---

## Exemplo de conteúdo do arquivo `inputFile.txt`
<img width="968" height="138" alt="image" src="https://github.com/user-attachments/assets/b4c2a88f-c316-4f51-a34c-0ebe66b0e408" />

## Resultado esperado no arquivo `outputFile.txt`
<img width="833" height="130" alt="image" src="https://github.com/user-attachments/assets/d12971d9-d34c-40d6-9c30-6e09afd765de" />


