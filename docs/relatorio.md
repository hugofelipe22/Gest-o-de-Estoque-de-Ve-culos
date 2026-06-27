# Relatório do Sistema de Cadastro e Busca de Veículos

## 1. Levantamento de requisitos

1. O sistema deve permitir o cadastro de marcas? Resposta simulada: Sim.
2. O sistema deve permitir o cadastro de modelos? Resposta simulada: Sim.
3. O sistema deve permitir o cadastro de veículos? Resposta simulada: Sim.
4. O sistema deve listar todos os veículos cadastrados? Resposta simulada: Sim.
5. O sistema deve permitir buscar veículos por filtros? Resposta simulada: Sim.
6. O sistema deve armazenar preço e ano do veículo? Resposta simulada: Sim.
7. O sistema deve informar se o veículo está disponível? Resposta simulada: Sim.
8. O sistema deve permitir relacionar modelo a uma marca? Resposta simulada: Sim.
9. O sistema deve ser acessado por navegador web? Resposta simulada: Sim.
10. O sistema deve rodar com banco relacional? Resposta simulada: Sim.

## 2. Principais entidades do sistema

- Marca: representa a fabricante ou marca do veículo.
- Modelo: representa a versão ou linha do veículo, ligada a uma marca.
- Veículo: representa o cadastro principal com ano, preço e disponibilidade.

## 3. Aplicação dos conceitos de Programação Orientada a Objetos

- Classes: Marca, Modelo e Veículo foram modeladas como classes.
- Atributos: cada classe possui dados relevantes para o domínio.
- Métodos: os serviços expõem operações de criação, leitura, atualização e exclusão.
- Herança: não foi utilizada de forma explícita, pois a estrutura simples favorece composição.
- Encapsulamento: os atributos principais são mantidos com acesso controlado através de getters e setters.

## 4. Requisitos funcionais

- Cadastrar marcas.
- Cadastrar modelos vinculados a marcas.
- Cadastrar veículos vinculados a modelos.
- Consultar veículos por filtros.
- Listar todos os veículos cadastrados.

## 5. Requisitos não funcionais

- Deve funcionar em ambiente web.
- Deve ser compatível com Java 25 e Spring Boot 3.5.
- Deve suportar persistência em banco relacional.
- Deve oferecer boa resposta em operações simples de cadastro e consulta.

## 6. Justificativa das tecnologias escolhidas

- Java: linguagem robusta, amplamente utilizada em sistemas corporativos.
- Spring Boot: acelera o desenvolvimento com configuração simplificada.
- MySQL: banco relacional confiável para armazenar dados estruturados.
