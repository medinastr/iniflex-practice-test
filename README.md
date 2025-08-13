# Teste Prático de Programação Iniflex - Projeto Java

Este projeto consiste no desenvolvimento de uma aplicação Java para gerenciar funcionários de uma indústria, conforme os requisitos do teste prático.

---

## Descrição do Projeto

O sistema possui as seguintes funcionalidades:

- Definição das classes `Pessoa` e `Funcionário` (herdando `Pessoa`).

- Inserção de uma lista inicial de funcionários com dados fornecidos.

- Remoção de um funcionário específico da lista.

- Impressão dos funcionários com:

  - Data de nascimento formatada (`dd/MM/yyyy`).

  - Salário formatado com separador de milhar (ponto) e decimal (vírgula).

- Aplicação de aumento salarial de 10% para todos os funcionários.

- Agrupamento dos funcionários por função em um `Map`.

- Impressão dos funcionários agrupados por função.

- Impressão dos funcionários que fazem aniversário nos meses 10 (outubro) e 12 (dezembro).

- Impressão do funcionário com maior idade (nome e idade).

- Impressão da lista de funcionários ordenada alfabeticamente por nome.

- Cálculo e impressão do total dos salários dos funcionários.

- Cálculo de quantos salários mínimos (R$ 1212,00) cada funcionário recebe.

---

## Código

- Main: classe de apresentação

- EmployeeResponseDTO: classe para ter os dados a serem apresentados.

- Employee: "entidade" principal que herda os atributos de Person.

- EmployeeService: contém a lógica de negócios do teste.

- EmployeeMapper: conversão de classe, como Employee -> EmployeeResponseDTO.

- GlobalConverter: classe para conversão de dados específicos.

- ObjectNotFoundException: exceção personalizada para um objeto não encontrado.

---

## Como Executar

1. Certifique-se de ter o Java instalado (Java 8 ou superior recomendado).

2. Compile o projeto:

```bash
javac -d bin src/**/*.java

