package view;


import entities.adm;
import entities.Modalidade;
import entities.funcionario;
import entities.aluno;
import services.*;
import interfaces.*;
import java.util.List;
import java.util.Scanner;
import java.util.Date;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static AlunoService alunoService = new AlunoService();
    private static FuncionarioService funcionarioService = new FuncionarioService();
    private static AdmService admService = new AdmService();
    private static ModalidadeService modalidadeService = new ModalidadeService();
    private static ResponsavelService responsavelService = new ResponsavelService();
    private static Connection connection;

    public static void main(String[] args) {
        if (!fazerLogin()) {
            System.out.println("Acesso negado. Encerrando o sistema...");
            scanner.close();
            return;
        }

        if (!verificarConexaoBanco()) {
            System.out.println("Não foi possível conectar ao banco de dados. Encerrando o sistema...");
            scanner.close();
            return;
        }

        boolean executar = true;
        
        while (executar) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Gerenciar Alunos");
            System.out.println("2. Gerenciar Funcionários");
            System.out.println("3. Gerenciar Administradores");
            System.out.println("4. Gerenciar Modalidades");
            System.out.println("5. Gerenciar Responsáveis");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    menuAluno();
                    break;
                case 2:
                    menuFuncionario();
                    break;
                case 3:
                    menuAdm();
                    break;
                case 4:
                    menuModalidade();
                    break;
                case 5:
                    menuResponsavel();
                    break;
                case 0:
                    executar = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        
        scanner.close();
    }

    private static boolean fazerLogin() {
        int tentativas = 3;
        while (tentativas > 0) {
            System.out.println("\n=== LOGIN ===");
            System.out.print("Usuário: ");
            String usuario = scanner.nextLine();
            
            System.out.print("Senha: ");
            String senha = scanner.nextLine();
            
            if (usuario.equals("anacristina") && senha.equals("123")) {
                System.out.println("\nBem-vindo(a), Ana Cristina!");
                return true;
            } else {
                tentativas--;
                if (tentativas > 0) {
                    System.out.println("\nUsuário ou senha incorretos!");
                    System.out.println("Tentativas restantes: " + tentativas);
                } else {
                    System.out.println("\nNúmero máximo de tentativas excedido!");
                }
            }
        }
        return false;
    }

    private static boolean verificarConexaoBanco() {
        try {
            // Configurações do banco de dados
            String url = "jdbc:mysql://localhost:3306/projetoana";
            String usuario = "root";
            String senha = "root";

            System.out.println("\nTentando conectar ao banco de dados 'projetoana'...");
            
            // Tenta estabelecer a conexão
            connection = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conexão com o banco de dados estabelecida com sucesso!");
            return true;
        } catch (SQLException e) {
            System.out.println("\nErro ao conectar ao banco de dados!");
            System.out.println("Mensagem de erro: " + e.getMessage());
            System.out.println("\nVerifique se:");
            System.out.println("1. O MySQL está rodando");
            System.out.println("2. O banco de dados 'projetoana' existe");
            System.out.println("3. O usuário 'root' tem permissão de acesso");
            return false;
        }
    }

    private static void menuAluno() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== MENU ALUNO ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Listar Alunos");
            System.out.println("3. Buscar Aluno por ID");
            System.out.println("4. Buscar Aluno por CPF");
            System.out.println("5. Buscar Aluno por Modalidade");
            System.out.println("6. Buscar Aluno por Responsável");
            System.out.println("7. Atualizar Aluno");
            System.out.println("8. Excluir Aluno");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    listarAlunos();
                    break;
                case 3:
                    buscarAlunoPorId();
                    break;
                case 4:
                    buscarAlunoPorCpf();
                    break;
                case 5:
                    buscarAlunoPorModalidade();
                    break;
                case 6:
                    buscarAlunoPorResponsavel();
                    break;
                case 7:
                    atualizarAluno();
                    break;
                case 8:
                    excluirAluno();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarAluno() {
        System.out.println("\n=== CADASTRAR ALUNO ===");
        aluno aluno = new aluno();
        
        // Nome
        String nome;
        do {
            nome = lerCampoObrigatorio("Nome: ");
            if (nome.length() < 3) {
                System.out.println("O nome deve ter pelo menos 3 caracteres!");
            }
        } while (nome.length() < 3);
        aluno.setNome(nome);
        
        // CPF
        String cpf;
        do {
            cpf = lerCampoObrigatorio("CPF (apenas números): ");
            if (!validarCPF(cpf)) {
                System.out.println("CPF inválido! Deve conter 11 dígitos.");
            }
        } while (!validarCPF(cpf));
        aluno.setCpf(cpf);
        
        // Email
        String email;
        do {
            email = lerCampoObrigatorio("Email: ");
            if (!validarEmail(email)) {
                System.out.println("Email inválido! Use o formato: exemplo@dominio.com");
            }
        } while (!validarEmail(email));
        aluno.setEmail(email);
        
        // Telefone
        String telefone;
        do {
            telefone = lerCampoObrigatorio("Telefone (apenas números): ");
            if (!validarTelefone(telefone)) {
                System.out.println("Telefone inválido! Deve conter 10 ou 11 dígitos.");
            }
        } while (!validarTelefone(telefone));
        aluno.setTelefone(telefone);
        
        // Idade
        int idade;
        do {
            System.out.print("Idade: ");
            try {
                idade = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer
                if (idade <= 0 || idade > 120) {
                    System.out.println("Idade inválida! Deve estar entre 1 e 120 anos.");
                } else {
                    aluno.setIdade(idade);
                    break;
                }
            } catch (Exception e) {
                System.out.println("Valor inválido! Digite um número.");
                scanner.nextLine(); // Limpar o buffer
            }
        } while (true);
        
        // Responsável
        System.out.println("\n--- Dados do Responsável ---");
        String nomeResponsavel;
        do {
            nomeResponsavel = lerCampoObrigatorio("Nome do Responsável: ");
            if (nomeResponsavel.length() < 3) {
                System.out.println("O nome do responsável deve ter pelo menos 3 caracteres!");
            }
        } while (nomeResponsavel.length() < 3);

        String cpfResponsavel;
        do {
            cpfResponsavel = lerCampoObrigatorio("CPF do Responsável (apenas números): ");
            if (!validarCPF(cpfResponsavel)) {
                System.out.println("CPF do responsável inválido! Deve conter 11 dígitos.");
            }
        } while (!validarCPF(cpfResponsavel));

        String emailResponsavel;
        do {
            emailResponsavel = lerCampoObrigatorio("Email do Responsável: ");
            if (!validarEmail(emailResponsavel)) {
                System.out.println("Email do responsável inválido! Use o formato: exemplo@dominio.com");
            }
        } while (!validarEmail(emailResponsavel));

        String telefoneResponsavel;
        do {
            telefoneResponsavel = lerCampoObrigatorio("Telefone do Responsável (apenas números): ");
            if (!validarTelefone(telefoneResponsavel)) {
                System.out.println("Telefone do responsável inválido! Deve conter 10 ou 11 dígitos.");
            }
        } while (!validarTelefone(telefoneResponsavel));

        aluno.setResponsavel(nomeResponsavel);

        // Modalidade
        String modalidade;
        do {
            modalidade = lerCampoObrigatorio("Modalidade: ");
            if (modalidade.length() < 2) {
                System.out.println("A modalidade deve ter pelo menos 2 caracteres!");
            }
        } while (modalidade.length() < 2);
        aluno.setModalidade(modalidade);

        // Passando dados do responsável para o serviço
        alunoService.salvar(aluno, cpfResponsavel, emailResponsavel, telefoneResponsavel);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    private static void listarAlunos() {
        System.out.println("\n=== LISTA DE ALUNOS ===");
        List<IAluno> alunos = alunoService.listarTodos();
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            for (IAluno a : alunos) {
                System.out.println("ID: " + a.getId() + 
                                 " | Nome: " + a.getNome() + 
                                 " | CPF: " + a.getCpf() + 
                                 " | Email: " + a.getEmail() +
                                 " | Telefone: " + a.getTelefone() +
                                 " | Modalidade: " + a.getModalidade());
            }
        }
    }

    private static void buscarAlunoPorId() {
        System.out.println("\n=== BUSCAR ALUNO POR ID ===");
        System.out.print("Digite o ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IAluno aluno = alunoService.buscarPorId(id);
        if (aluno != null) {
            System.out.println("Aluno encontrado:");
            System.out.println("ID: " + aluno.getId());
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("CPF: " + aluno.getCpf());
            System.out.println("Email: " + aluno.getEmail());
            System.out.println("Telefone: " + aluno.getTelefone());
            System.out.println("Responsável: " + aluno.getResponsavel());
            System.out.println("Modalidade: " + aluno.getModalidade());
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    private static void buscarAlunoPorCpf() {
        System.out.println("\n=== BUSCAR ALUNO POR CPF ===");
        System.out.print("Digite o CPF: ");
        String cpf = scanner.nextLine();
        
        IAluno aluno = alunoService.buscarPorCpf(cpf);
        if (aluno != null) {
            System.out.println("Aluno encontrado:");
            System.out.println("ID: " + aluno.getId());
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("CPF: " + aluno.getCpf());
            System.out.println("Email: " + aluno.getEmail());
            System.out.println("Telefone: " + aluno.getTelefone());
            System.out.println("Responsável: " + aluno.getResponsavel());
            System.out.println("Modalidade: " + aluno.getModalidade());
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    private static void buscarAlunoPorModalidade() {
        System.out.println("\n=== BUSCAR ALUNO POR MODALIDADE ===");
        System.out.print("Digite a modalidade: ");
        String modalidade = scanner.nextLine();
        
        List<IAluno> alunos = alunoService.buscarPorModalidade(modalidade);
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno encontrado com essa modalidade.");
        } else {
            System.out.println("Alunos encontrados:");
            for (IAluno a : alunos) {
                System.out.println("ID: " + a.getId() + 
                                 " | Nome: " + a.getNome() + 
                                 " | CPF: " + a.getCpf() + 
                                 " | Modalidade: " + a.getModalidade());
            }
        }
    }

    private static void buscarAlunoPorResponsavel() {
        System.out.println("\n=== BUSCAR ALUNO POR RESPONSÁVEL ===");
        System.out.print("Digite o nome do responsável: ");
        String responsavel = scanner.nextLine();
        
        List<IAluno> alunos = alunoService.buscarPorResponsavel(responsavel);
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno encontrado com esse responsável.");
        } else {
            System.out.println("Alunos encontrados:");
            for (IAluno a : alunos) {
                System.out.println("ID: " + a.getId() + 
                                 " | Nome: " + a.getNome() + 
                                 " | CPF: " + a.getCpf() + 
                                 " | Responsável: " + a.getResponsavel());
            }
        }
    }

    private static void atualizarAluno() {
        System.out.println("\n=== ATUALIZAR ALUNO ===");
        System.out.print("Digite o ID do aluno: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IAluno aluno = alunoService.buscarPorId(id);
        if (aluno != null) {
            System.out.print("Novo nome: ");
            aluno.setNome(scanner.nextLine());
            
            System.out.print("Novo CPF: ");
            aluno.setCpf(scanner.nextLine());
            
            System.out.print("Novo email: ");
            aluno.setEmail(scanner.nextLine());
            
            System.out.print("Novo telefone: ");
            aluno.setTelefone(scanner.nextLine());
            
            System.out.print("Novo responsável: ");
            aluno.setResponsavel(scanner.nextLine());
            
            System.out.print("Nova modalidade: ");
            aluno.setModalidade(scanner.nextLine());
            
            alunoService.alterar(aluno);
            System.out.println("Aluno atualizado com sucesso!");
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    private static void excluirAluno() {
        System.out.println("\n=== EXCLUIR ALUNO ===");
        System.out.print("Digite o ID do aluno: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        alunoService.remover(id);
        System.out.println("Aluno excluído com sucesso!");
    }

    private static void menuAdm() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== MENU ADMINISTRADOR ===");
            System.out.println("1. Cadastrar Administrador");
            System.out.println("2. Listar Administradores");
            System.out.println("3. Buscar Administrador por ID");
            System.out.println("4. Buscar Administrador por Login");
            System.out.println("5. Buscar Administrador por Nome");
            System.out.println("6. Atualizar Administrador");
            System.out.println("7. Excluir Administrador");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    cadastrarAdm();
                    break;
                case 2:
                    listarAdms();
                    break;
                case 3:
                    buscarAdmPorId();
                    break;
                case 4:
                    buscarAdmPorLogin();
                    break;
                case 5:
                    buscarAdmPorNome();
                    break;
                case 6:
                    atualizarAdm();
                    break;
                case 7:
                    excluirAdm();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarAdm() {
        System.out.println("\n=== CADASTRAR ADMINISTRADOR ===");
        adm administrador = new adm();
        
        // Nome
        String nome;
        do {
            nome = lerCampoObrigatorio("Nome: ");
            if (nome.length() < 3) {
                System.out.println("O nome deve ter pelo menos 3 caracteres!");
            }
        } while (nome.length() < 3);
        administrador.setNome(nome);
        
        // CPF
        String cpf;
        do {
            cpf = lerCampoObrigatorio("CPF (apenas números): ");
            if (!validarCPF(cpf)) {
                System.out.println("CPF inválido! Deve conter 11 dígitos.");
            }
        } while (!validarCPF(cpf));
        administrador.setCpf(cpf);
        
        // Email
        String email;
        do {
            email = lerCampoObrigatorio("Email: ");
            if (!validarEmail(email)) {
                System.out.println("Email inválido! Use o formato: exemplo@dominio.com");
            }
        } while (!validarEmail(email));
        administrador.setEmail(email);
        
        // Telefone
        String telefone;
        do {
            telefone = lerCampoObrigatorio("Telefone (apenas números): ");
            if (!validarTelefone(telefone)) {
                System.out.println("Telefone inválido! Deve conter 10 ou 11 dígitos.");
            }
        } while (!validarTelefone(telefone));
        administrador.setTelefone(telefone);
        
        // Cargo
        String cargo;
        do {
            cargo = lerCampoObrigatorio("Cargo: ");
            if (cargo.length() < 2) {
                System.out.println("O cargo deve ter pelo menos 2 caracteres!");
            }
        } while (cargo.length() < 2);
        administrador.setCargo(cargo);
        
        // Salário
        double salario;
        do {
            System.out.print("Salário: ");
            try {
                salario = scanner.nextDouble();
                scanner.nextLine(); // Limpar o buffer
                if (salario <= 0) {
                    System.out.println("O salário deve ser maior que zero!");
                } else {
                    administrador.setSalario(salario);
                    break;
                }
            } catch (Exception e) {
                System.out.println("Valor inválido! Digite um número.");
                scanner.nextLine(); // Limpar o buffer
            }
        } while (true);
        
        // Login
        String login;
        do {
            login = lerCampoObrigatorio("Login: ");
            if (login.length() < 3) {
                System.out.println("O login deve ter pelo menos 3 caracteres!");
            }
        } while (login.length() < 3);
        administrador.setLogin(login);
        
        // Senha
        String senha;
        do {
            senha = lerCampoObrigatorio("Senha: ");
            if (senha.length() < 4) {
                System.out.println("A senha deve ter pelo menos 4 caracteres!");
            }
        } while (senha.length() < 4);
        administrador.setSenha(senha);
        
        admService.salvar(administrador);
        System.out.println("Administrador cadastrado com sucesso!");
    }

    private static void listarAdms() {
        System.out.println("\n=== LISTA DE ADMINISTRADORES ===");
        List<IAdm> administradores = admService.listarTodos();
        if (administradores.isEmpty()) {
            System.out.println("Nenhum administrador cadastrado.");
        } else {
            for (IAdm a : administradores) {
                System.out.println("ID: " + a.getId() + 
                                 " | Nome: " + a.getNome() + 
                                 " | Cargo: " + a.getCargo() + 
                                 " | Login: " + a.getLogin());
            }
        }
    }

    private static void buscarAdmPorId() {
        System.out.println("\n=== BUSCAR ADMINISTRADOR POR ID ===");
        System.out.print("Digite o ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IAdm administrador = admService.buscarPorId(id);
        if (administrador != null) {
            System.out.println("Administrador encontrado:");
            System.out.println("ID: " + administrador.getId());
            System.out.println("Nome: " + administrador.getNome());
            System.out.println("CPF: " + administrador.getCpf());
            System.out.println("Email: " + administrador.getEmail());
            System.out.println("Telefone: " + administrador.getTelefone());
            System.out.println("Cargo: " + administrador.getCargo());
            System.out.println("Salário: " + administrador.getSalario());
            System.out.println("Login: " + administrador.getLogin());
        } else {
            System.out.println("Administrador não encontrado!");
        }
    }

    private static void buscarAdmPorLogin() {
        System.out.println("\n=== BUSCAR ADMINISTRADOR POR LOGIN ===");
        System.out.print("Digite o login: ");
        String login = scanner.nextLine();
        
        IAdm administrador = admService.buscarPorLogin(login);
        if (administrador != null) {
            System.out.println("Administrador encontrado:");
            System.out.println("ID: " + administrador.getId());
            System.out.println("Nome: " + administrador.getNome());
            System.out.println("CPF: " + administrador.getCpf());
            System.out.println("Email: " + administrador.getEmail());
            System.out.println("Telefone: " + administrador.getTelefone());
            System.out.println("Cargo: " + administrador.getCargo());
            System.out.println("Salário: " + administrador.getSalario());
            System.out.println("Login: " + administrador.getLogin());
        } else {
            System.out.println("Administrador não encontrado!");
        }
    }

    private static void buscarAdmPorNome() {
        System.out.println("\n=== BUSCAR ADMINISTRADOR POR NOME ===");
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        
        List<IAdm> administradores = admService.buscarPorNome(nome);
        if (administradores.isEmpty()) {
            System.out.println("Nenhum administrador encontrado com esse nome.");
        } else {
            System.out.println("Administradores encontrados:");
            for (IAdm a : administradores) {
                System.out.println("ID: " + a.getId() + 
                                 " | Nome: " + a.getNome() + 
                                 " | Cargo: " + a.getCargo() + 
                                 " | Login: " + a.getLogin());
            }
        }
    }

    private static void atualizarAdm() {
        System.out.println("\n=== ATUALIZAR ADMINISTRADOR ===");
        System.out.print("Digite o ID do administrador: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IAdm administrador = admService.buscarPorId(id);
        if (administrador != null) {
            System.out.print("Novo nome: ");
            administrador.setNome(scanner.nextLine());
            
            System.out.print("Novo CPF: ");
            administrador.setCpf(scanner.nextLine());
            
            System.out.print("Novo email: ");
            administrador.setEmail(scanner.nextLine());
            
            System.out.print("Novo telefone: ");
            administrador.setTelefone(scanner.nextLine());
            
            System.out.print("Novo cargo: ");
            administrador.setCargo(scanner.nextLine());
            
            System.out.print("Novo salário: ");
            administrador.setSalario(scanner.nextDouble());
            scanner.nextLine(); // Limpar o buffer
            
            System.out.print("Novo login: ");
            administrador.setLogin(scanner.nextLine());
            
            System.out.print("Nova senha: ");
            administrador.setSenha(scanner.nextLine());
            
            admService.alterar(administrador);
            System.out.println("Administrador atualizado com sucesso!");
        } else {
            System.out.println("Administrador não encontrado!");
        }
    }

    private static void excluirAdm() {
        System.out.println("\n=== EXCLUIR ADMINISTRADOR ===");
        System.out.print("Digite o ID do administrador: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        admService.remover(id);
        System.out.println("Administrador excluído com sucesso!");
    }

    private static void menuModalidade() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== MENU MODALIDADE ===");
            System.out.println("1. Cadastrar Modalidade");
            System.out.println("2. Listar Modalidades");
            System.out.println("3. Buscar Modalidade por ID");
            System.out.println("4. Buscar Modalidade por Nome");
            System.out.println("5. Atualizar Modalidade");
            System.out.println("6. Excluir Modalidade");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    cadastrarModalidade();
                    break;
                case 2:
                    listarModalidades();
                    break;
                case 3:
                    buscarModalidadePorId();
                    break;
                case 4:
                    buscarModalidadePorNome();
                    break;
                case 5:
                    atualizarModalidade();
                    break;
                case 6:
                    excluirModalidade();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarModalidade() {
        System.out.println("\n=== CADASTRAR MODALIDADE ===");
        entities.Modalidade modalidade = new entities.Modalidade();
        
        // Nome
        String nome;
        do {
            nome = lerCampoObrigatorio("Nome: ");
            if (nome.length() < 2) {
                System.out.println("O nome deve ter pelo menos 2 caracteres!");
            }
        } while (nome.length() < 2);
        modalidade.setNome(nome);
        
        // Descrição
        String descricao;
        do {
            descricao = lerCampoObrigatorio("Descrição: ");
            if (descricao.length() < 10) {
                System.out.println("A descrição deve ter pelo menos 10 caracteres!");
            }
        } while (descricao.length() < 10);
        modalidade.setDescricao(descricao);
        
        modalidadeService.salvar(modalidade);
        System.out.println("Modalidade cadastrada com sucesso!");
    }

    private static void listarModalidades() {
        System.out.println("\n=== LISTA DE MODALIDADES ===");
        List<IModalidade> modalidades = modalidadeService.listarTodos();
        if (modalidades.isEmpty()) {
            System.out.println("Nenhuma modalidade cadastrada.");
        } else {
            for (IModalidade m : modalidades) {
                System.out.println("ID: " + m.getId() + 
                                 " | Nome: " + m.getNome() + 
                                 " | Descrição: " + m.getDescricao());
            }
        }
    }

    private static void buscarModalidadePorId() {
        System.out.println("\n=== BUSCAR MODALIDADE POR ID ===");
        System.out.print("Digite o ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IModalidade modalidade = modalidadeService.buscarPorId(id);
        if (modalidade != null) {
            System.out.println("Modalidade encontrada:");
            System.out.println("ID: " + modalidade.getId());
            System.out.println("Nome: " + modalidade.getNome());
            System.out.println("Descrição: " + modalidade.getDescricao());
        } else {
            System.out.println("Modalidade não encontrada!");
        }
    }

    private static void buscarModalidadePorNome() {
        System.out.println("\n=== BUSCAR MODALIDADE POR NOME ===");
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        
        IModalidade modalidade = modalidadeService.buscarPorNome(nome);
        if (modalidade != null) {
            System.out.println("Modalidade encontrada:");
            System.out.println("ID: " + modalidade.getId());
            System.out.println("Nome: " + modalidade.getNome());
            System.out.println("Descrição: " + modalidade.getDescricao());
        } else {
            System.out.println("Modalidade não encontrada!");
        }
    }

    private static void atualizarModalidade() {
        System.out.println("\n=== ATUALIZAR MODALIDADE ===");
        System.out.print("Digite o ID da modalidade: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IModalidade modalidade = modalidadeService.buscarPorId(id);
        if (modalidade != null) {
            System.out.print("Novo nome: ");
            modalidade.setNome(scanner.nextLine());
            
            System.out.print("Nova descrição: ");
            modalidade.setDescricao(scanner.nextLine());
            
            modalidadeService.alterar(modalidade);
            System.out.println("Modalidade atualizada com sucesso!");
        } else {
            System.out.println("Modalidade não encontrada!");
        }
    }

    private static void excluirModalidade() {
        System.out.println("\n=== EXCLUIR MODALIDADE ===");
        System.out.print("Digite o ID da modalidade: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        modalidadeService.remover(id);
        System.out.println("Modalidade excluída com sucesso!");
    }

    private static void menuFuncionario() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== MENU FUNCIONÁRIO ===");
            System.out.println("1. Cadastrar Funcionário");
            System.out.println("2. Listar Funcionários");
            System.out.println("3. Buscar Funcionário por ID");
            System.out.println("4. Buscar Funcionário por CPF");
            System.out.println("5. Buscar Funcionário por Cargo");
            System.out.println("6. Atualizar Funcionário");
            System.out.println("7. Excluir Funcionário");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    cadastrarFuncionario();
                    break;
                case 2:
                    listarFuncionarios();
                    break;
                case 3:
                    buscarFuncionarioPorId();
                    break;
                case 4:
                    buscarFuncionarioPorCpf();
                    break;
                case 5:
                    buscarFuncionarioPorCargo();
                    break;
                case 6:
                    atualizarFuncionario();
                    break;
                case 7:
                    excluirFuncionario();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static boolean validarCPF(String cpf) {
        // Remove caracteres não numéricos
        cpf = cpf.replaceAll("[^0-9]", "");
        return cpf.length() == 11;
    }

    private static boolean validarEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private static boolean validarTelefone(String telefone) {
        // Remove caracteres não numéricos
        telefone = telefone.replaceAll("[^0-9]", "");
        return telefone.length() >= 10 && telefone.length() <= 11;
    }

    private static String lerCampoObrigatorio(String mensagem) {
        String valor;
        do {
            System.out.print(mensagem);
            valor = scanner.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("Este campo é obrigatório!");
            }
        } while (valor.isEmpty());
        return valor;
    }

    private static void cadastrarFuncionario() {
        System.out.println("\n=== CADASTRAR FUNCIONÁRIO ===");
        funcionario funcionario = new funcionario();
        
        // Nome
        String nome;
        do {
            nome = lerCampoObrigatorio("Nome: ");
            if (nome.length() < 3) {
                System.out.println("O nome deve ter pelo menos 3 caracteres!");
            }
        } while (nome.length() < 3);
        funcionario.setNome(nome);
        
        // CPF
        String cpf;
        do {
            cpf = lerCampoObrigatorio("CPF (apenas números): ");
            if (!validarCPF(cpf)) {
                System.out.println("CPF inválido! Deve conter 11 dígitos.");
            }
        } while (!validarCPF(cpf));
        funcionario.setCpf(cpf);
        
        // Email
        String email;
        do {
            email = lerCampoObrigatorio("Email: ");
            if (!validarEmail(email)) {
                System.out.println("Email inválido! Use o formato: exemplo@dominio.com");
            }
        } while (!validarEmail(email));
        funcionario.setEmail(email);
        
        // Telefone
        String telefone;
        do {
            telefone = lerCampoObrigatorio("Telefone (apenas números): ");
            if (!validarTelefone(telefone)) {
                System.out.println("Telefone inválido! Deve conter 10 ou 11 dígitos.");
            }
        } while (!validarTelefone(telefone));
        funcionario.setTelefone(telefone);
        
        // Cargo
        String cargo;
        do {
            cargo = lerCampoObrigatorio("Cargo: ");
            if (cargo.length() < 2) {
                System.out.println("O cargo deve ter pelo menos 2 caracteres!");
            }
        } while (cargo.length() < 2);
        funcionario.setCargo(cargo);
        
        // Salário
        double salario;
        do {
            System.out.print("Salário: ");
            try {
                salario = scanner.nextDouble();
                scanner.nextLine(); // Limpar o buffer
                if (salario <= 0) {
                    System.out.println("O salário deve ser maior que zero!");
                } else {
                    funcionario.setSalario(salario);
                    break;
                }
            } catch (Exception e) {
                System.out.println("Valor inválido! Digite um número.");
                scanner.nextLine(); // Limpar o buffer
            }
        } while (true);
        
        funcionarioService.salvar(funcionario);
        System.out.println("Funcionário cadastrado com sucesso!");
    }

    private static void listarFuncionarios() {
        System.out.println("\n=== LISTA DE FUNCIONÁRIOS ===");
        List<IFuncionario> funcionarios = funcionarioService.listarTodos();
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
        } else {
            for (IFuncionario f : funcionarios) {
                System.out.println("ID: " + f.getId() + 
                                 " | Nome: " + f.getNome() + 
                                 " | CPF: " + f.getCpf() + 
                                 " | Cargo: " + f.getCargo());
            }
        }
    }

    private static void buscarFuncionarioPorId() {
        System.out.println("\n=== BUSCAR FUNCIONÁRIO POR ID ===");
        System.out.print("Digite o ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IFuncionario funcionario = funcionarioService.buscarPorId(id);
        if (funcionario != null) {
            System.out.println("Funcionário encontrado:");
            System.out.println("ID: " + funcionario.getId());
            System.out.println("Nome: " + funcionario.getNome());
            System.out.println("CPF: " + funcionario.getCpf());
            System.out.println("Email: " + funcionario.getEmail());
            System.out.println("Telefone: " + funcionario.getTelefone());
            System.out.println("Cargo: " + funcionario.getCargo());
            System.out.println("Salário: " + funcionario.getSalario());
        } else {
            System.out.println("Funcionário não encontrado!");
        }
    }

    private static void buscarFuncionarioPorCpf() {
        System.out.println("\n=== BUSCAR FUNCIONÁRIO POR CPF ===");
        System.out.print("Digite o CPF: ");
        String cpf = scanner.nextLine();
        
        List<IFuncionario> funcionarios = funcionarioService.listarTodos();
        IFuncionario funcionarioEncontrado = null;
        
        for (IFuncionario f : funcionarios) {
            if (f.getCpf().equals(cpf)) {
                funcionarioEncontrado = f;
                break;
            }
        }
        
        if (funcionarioEncontrado != null) {
            System.out.println("Funcionário encontrado:");
            System.out.println("ID: " + funcionarioEncontrado.getId());
            System.out.println("Nome: " + funcionarioEncontrado.getNome());
            System.out.println("CPF: " + funcionarioEncontrado.getCpf());
            System.out.println("Email: " + funcionarioEncontrado.getEmail());
            System.out.println("Telefone: " + funcionarioEncontrado.getTelefone());
            System.out.println("Cargo: " + funcionarioEncontrado.getCargo());
            System.out.println("Salário: " + funcionarioEncontrado.getSalario());
        } else {
            System.out.println("Funcionário não encontrado!");
        }
    }

    private static void buscarFuncionarioPorCargo() {
        System.out.println("\n=== BUSCAR FUNCIONÁRIO POR CARGO ===");
        System.out.print("Digite o cargo: ");
        String cargo = scanner.nextLine();
        
        List<IFuncionario> funcionariosEncontrados = funcionarioService.buscarPorCargo(cargo);
        
        if (funcionariosEncontrados.isEmpty()) {
            System.out.println("Nenhum funcionário encontrado com esse cargo.");
        } else {
            System.out.println("Funcionários encontrados:");
            for (IFuncionario f : funcionariosEncontrados) {
                System.out.println("ID: " + f.getId() + 
                                 " | Nome: " + f.getNome() + 
                                 " | CPF: " + f.getCpf() + 
                                 " | Cargo: " + f.getCargo());
            }
        }
    }

    private static void atualizarFuncionario() {
        System.out.println("\n=== ATUALIZAR FUNCIONÁRIO ===");
        System.out.print("Digite o ID do funcionário: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IFuncionario funcionario = funcionarioService.buscarPorId(id);
        if (funcionario != null) {
            System.out.print("Novo nome: ");
            funcionario.setNome(scanner.nextLine());
            
            System.out.print("Novo CPF: ");
            funcionario.setCpf(scanner.nextLine());
            
            System.out.print("Novo email: ");
            funcionario.setEmail(scanner.nextLine());
            
            System.out.print("Novo telefone: ");
            funcionario.setTelefone(scanner.nextLine());
            
            System.out.print("Novo cargo: ");
            funcionario.setCargo(scanner.nextLine());
            
            System.out.print("Novo salário: ");
            funcionario.setSalario(scanner.nextDouble());
            scanner.nextLine(); // Limpar o buffer
            
            funcionarioService.alterar(funcionario);
            System.out.println("Funcionário atualizado com sucesso!");
        } else {
            System.out.println("Funcionário não encontrado!");
        }
    }

    private static void excluirFuncionario() {
        System.out.println("\n=== EXCLUIR FUNCIONÁRIO ===");
        System.out.print("Digite o ID do funcionário: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        funcionarioService.remover(id);
        System.out.println("Funcionário excluído com sucesso!");
    }

    private static void menuResponsavel() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n=== MENU RESPONSÁVEL ===");
            System.out.println("1. Cadastrar Responsável");
            System.out.println("2. Listar Responsáveis");
            System.out.println("3. Buscar Responsável por ID");
            System.out.println("4. Buscar Responsável por CPF");
            System.out.println("5. Buscar Responsável por Nome");
            System.out.println("6. Atualizar Responsável");
            System.out.println("7. Excluir Responsável");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    cadastrarResponsavel();
                    break;
                case 2:
                    listarResponsaveis();
                    break;
                case 3:
                    buscarResponsavelPorId();
                    break;
                case 4:
                    buscarResponsavelPorCpf();
                    break;
                case 5:
                    buscarResponsavelPorNome();
                    break;
                case 6:
                    atualizarResponsavel();
                    break;
                case 7:
                    excluirResponsavel();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarResponsavel() {
        System.out.println("\n=== CADASTRAR RESPONSÁVEL ===");
        entities.Responsavel responsavel = new entities.Responsavel();
        
        // Nome
        String nome;
        do {
            nome = lerCampoObrigatorio("Nome: ");
            if (nome.length() < 3) {
                System.out.println("O nome deve ter pelo menos 3 caracteres!");
            }
        } while (nome.length() < 3);
        responsavel.setNome(nome);
        
        // CPF
        String cpf;
        do {
            cpf = lerCampoObrigatorio("CPF (apenas números): ");
            if (!validarCPF(cpf)) {
                System.out.println("CPF inválido! Deve conter 11 dígitos.");
            }
        } while (!validarCPF(cpf));
        responsavel.setCpf(cpf);
        
        // Email
        String email;
        do {
            email = lerCampoObrigatorio("Email: ");
            if (!validarEmail(email)) {
                System.out.println("Email inválido! Use o formato: exemplo@dominio.com");
            }
        } while (!validarEmail(email));
        responsavel.setEmail(email);
        
        // Telefone
        String telefone;
        do {
            telefone = lerCampoObrigatorio("Telefone (apenas números): ");
            if (!validarTelefone(telefone)) {
                System.out.println("Telefone inválido! Deve conter 10 ou 11 dígitos.");
            }
        } while (!validarTelefone(telefone));
        responsavel.setTelefone(telefone);
        
        responsavelService.salvar(responsavel);
        System.out.println("Responsável cadastrado com sucesso!");
    }

    private static void listarResponsaveis() {
        System.out.println("\n=== LISTA DE RESPONSÁVEIS ===");
        List<IResponsavel> responsaveis = responsavelService.listarTodos();
        if (responsaveis.isEmpty()) {
            System.out.println("Nenhum responsável cadastrado.");
        } else {
            for (IResponsavel r : responsaveis) {
                System.out.println("ID: " + r.getId() + 
                                 " | Nome: " + r.getNome() + 
                                 " | CPF: " + r.getCpf() +
                                 " | Email: " + r.getEmail() + 
                                 " | Telefone: " + r.getTelefone());
            }
        }
    }

    private static void buscarResponsavelPorId() {
        System.out.println("\n=== BUSCAR RESPONSÁVEL POR ID ===");
        System.out.print("Digite o ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IResponsavel responsavel = responsavelService.buscarPorId(id);
        if (responsavel != null) {
            System.out.println("Responsável encontrado:");
            System.out.println("ID: " + responsavel.getId());
            System.out.println("Nome: " + responsavel.getNome());
            System.out.println("CPF: " + responsavel.getCpf());
            System.out.println("Email: " + responsavel.getEmail());
            System.out.println("Telefone: " + responsavel.getTelefone());
        } else {
            System.out.println("Responsável não encontrado!");
        }
    }

    private static void buscarResponsavelPorCpf() {
        System.out.println("\n=== BUSCAR RESPONSÁVEL POR CPF ===");
        System.out.print("Digite o CPF: ");
        String cpf = scanner.nextLine();
        
        IResponsavel responsavel = responsavelService.buscarPorCpf(cpf);
        if (responsavel != null) {
            System.out.println("Responsável encontrado:");
            System.out.println("ID: " + responsavel.getId());
            System.out.println("Nome: " + responsavel.getNome());
            System.out.println("CPF: " + responsavel.getCpf());
            System.out.println("Email: " + responsavel.getEmail());
            System.out.println("Telefone: " + responsavel.getTelefone());
        } else {
            System.out.println("Responsável não encontrado!");
        }
    }

    private static void buscarResponsavelPorNome() {
        System.out.println("\n=== BUSCAR RESPONSÁVEL POR NOME ===");
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        
        List<IResponsavel> responsaveis = responsavelService.buscarPorNome(nome);
        if (responsaveis.isEmpty()) {
            System.out.println("Nenhum responsável encontrado com esse nome.");
        } else {
            System.out.println("Responsáveis encontrados:");
            for (IResponsavel r : responsaveis) {
                System.out.println("ID: " + r.getId() + 
                                 " | Nome: " + r.getNome() + 
                                 " | CPF: " + r.getCpf() +
                                 " | Email: " + r.getEmail() + 
                                 " | Telefone: " + r.getTelefone());
            }
        }
    }

    private static void atualizarResponsavel() {
        System.out.println("\n=== ATUALIZAR RESPONSÁVEL ===");
        System.out.print("Digite o ID do responsável: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        IResponsavel responsavel = responsavelService.buscarPorId(id);
        if (responsavel != null) {
            // Nome
            String nome;
            do {
                nome = lerCampoObrigatorio("Novo nome: ");
                if (nome.length() < 3) {
                    System.out.println("O nome deve ter pelo menos 3 caracteres!");
                }
            } while (nome.length() < 3);
            responsavel.setNome(nome);
            
            // CPF
            String cpf;
            do {
                cpf = lerCampoObrigatorio("Novo CPF (apenas números): ");
                if (!validarCPF(cpf)) {
                    System.out.println("CPF inválido! Deve conter 11 dígitos.");
                }
            } while (!validarCPF(cpf));
            responsavel.setCpf(cpf);
            
            // Email
            String email;
            do {
                email = lerCampoObrigatorio("Novo email: ");
                if (!validarEmail(email)) {
                    System.out.println("Email inválido! Use o formato: exemplo@dominio.com");
                }
            } while (!validarEmail(email));
            responsavel.setEmail(email);
            
            // Telefone
            String telefone;
            do {
                telefone = lerCampoObrigatorio("Novo telefone (apenas números): ");
                if (!validarTelefone(telefone)) {
                    System.out.println("Telefone inválido! Deve conter 10 ou 11 dígitos.");
                }
            } while (!validarTelefone(telefone));
            responsavel.setTelefone(telefone);
            
            responsavelService.alterar(responsavel);
            System.out.println("Responsável atualizado com sucesso!");
        } else {
            System.out.println("Responsável não encontrado!");
        }
    }

    private static void excluirResponsavel() {
        System.out.println("\n=== EXCLUIR RESPONSÁVEL ===");
        System.out.print("Digite o ID do responsável: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpar o buffer
        
        responsavelService.remover(id);
        System.out.println("Responsável excluído com sucesso!");
    }
}