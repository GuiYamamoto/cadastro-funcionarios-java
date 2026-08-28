# 📋 Cadastro de Funcionários

Meu primeiro projeto em Java! Um sistema de cadastro de funcionários rodando via terminal (console), desenvolvido para praticar lógica de programação, orientação a objetos e estruturas de dados.

> 🌱 Este é o meu primeiro projeto do zero. O código é simples de propósito — o foco aqui foi consolidar a base antes de avançar para tópicos mais complexos.

## 🎯 Sobre o projeto

O sistema permite cadastrar, listar e buscar funcionários através de um menu interativo no terminal. Cada funcionário possui nome, idade, e-mail, salário e um código de identificação único.

## ⚙️ Funcionalidades

- ✅ **Cadastrar funcionário** — adiciona um novo funcionário com nome, idade, e-mail, salário e código
- ✅ **Listar funcionários** — exibe todos os funcionários cadastrados
- ✅ **Buscar funcionário por código** — localiza um funcionário específico pelo código informado
- ✅ **Sair** — encerra o programa

## 🛠️ Tecnologias utilizadas

- **Java 17**
- **Apache NetBeans IDE 29**
- `Scanner` para leitura de dados do usuário
- `ArrayList` para armazenar a lista de funcionários em memória
- Programação Orientada a Objetos (classe `Funcionario` separada da lógica principal)

## 📁 Estrutura do projeto

```
src/
├── application/
│   └── CadastroFuncionarios.java   # Classe principal com o menu e a lógica do sistema
└── entities/
    └── Funcionario.java             # Classe que representa o funcionário
```

## ▶️ Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/GuiYamamoto/cadastro-funcionarios-java.git
   ```
2. Abra o projeto na sua IDE de preferência (IntelliJ, Eclipse, VS Code)
3. Execute a classe `CadastroFuncionarios.java`
4. Siga as instruções do menu no terminal

## 🧠 O que eu aprendi com este projeto

- Estruturas de repetição (`while`, `for`) e condicionais (`if / else if / else`)
- Manipulação de listas com `ArrayList`
- Leitura de dados com `Scanner`, incluindo o cuidado com o buffer ao misturar `nextInt()`/`nextDouble()` com `nextLine()`
- Organização de código em pacotes (`application` e `entities`)
- Debug de um bug de lógica no encadeamento de `if/else if`, onde opções válidas caíam incorretamente na mensagem de "opção inválida"

## 🚀 Próximos passos (ideias para evoluir o projeto)

- [ ] Validação de dados (impedir números no nome, validar formato de e-mail)
- [ ] Formatação de salário como moeda (R$)
- [ ] Editar e remover funcionário
- [ ] Persistir os dados em arquivo ou banco de dados
- [ ] Tratamento de exceções para entradas inválidas

## 📄 Licença

Este projeto está sob a licença MIT — sinta-se livre para usar como referência.

---

Feito com 💻 e muita vontade de aprender.
