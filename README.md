# Cars Spring Boot

Este projeto é uma aplicação Spring Boot para cadastro, busca e gerenciamento de veículos.

## Como executar localmente
1. Configure o arquivo `src/main/resources/application.properties` com suas credenciais do MySQL, se necessário.
2. Execute `mvn spring-boot:run` na pasta `cars-springboot`.
3. Acesse `http://localhost:8080/index.html` para usar a interface simples.

## Estrutura do projeto
- `src/main/java` — código fonte Java da aplicação
- `src/main/resources` — configuração e arquivos estáticos
- `src/test` — testes da aplicação
- `docs` — documentos e relatórios da atividade
- `create_tables.sql` — script SQL com estrutura e dados de exemplo

## Publicar no GitHub
1. Crie um repositório no GitHub.
2. No terminal, entre na pasta do projeto.
3. Execute:
   ```bash
   git init
   git add .
   git commit -m "Primeiro commit"
   git branch -M main
   git remote add origin https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git
   git push -u origin main
   ```
4. O código fonte ficará organizado em pastas e disponível publicamente no GitHub.

## Observação
O arquivo `.gitignore` já foi criado para evitar subir pastas temporárias e arquivos de build.
