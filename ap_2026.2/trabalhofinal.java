// Autor: João Arthur da Silva

void main() {
    var nomes = new String[20];
    var quantidades = new int[20];

    int total = 0;
    int opcao = 0;
    String nomeProcurado;
    int indice;

    while (opcao != 4) {
        IO.println();
        IO.println("=== MENU PRINCIPAL: ESTOQUE DA FARMÁCIA ===");
        IO.println("1 - Cadastrar Medicamentos e Quantidades");
        IO.println("2 - Exibir Lista de Medicamentos");
        IO.println("3 - Buscar Medicamento");
        IO.println("4 - Sair");

        opcao = Integer.parseInt(IO.readln("Escolha uma opção: "));

        if (opcao == 1) {
            total = cadastrarMedicamentos(nomes, quantidades, total);
            ordenarMedicamentos(nomes, quantidades, total);
        } else if (opcao == 2) {
            if (total == 0) {
                IO.println("Nenhum medicamento cadastrado.");
            } else {
                listarMedicamentos(nomes, quantidades, total);
            }
        } else if (opcao == 3) {
            if (total == 0) {
                IO.println("Nenhum medicamento cadastrado.");
            } else {
                nomeProcurado = IO.readln("Digite o nome do medicamento: ");

                indice = pesquisarMedicamento(nomeProcurado, nomes, total);

                if (indice == -1) {
                    IO.println("Medicamento não consta no estoque.");
                } else {
                    IO.println("Nome: " + nomes[indice]);
                    IO.println("Quantidade: " + quantidades[indice]);
                    IO.println("Situação: " + obterSituacao(quantidades[indice]));
                }
            }
        } else if (opcao == 4) {
            IO.println("Programa encerrado.");
        } else {
            IO.println("Opção inválida. Tente novamente.");
        }
    }
}

// Lê quantos medicamentos cadastrar e preenche os vetores paralelos a partir da
// primeira posição livre. Retorna o novo total de medicamentos cadastrados.
int cadastrarMedicamentos(String nomes[], int quantidades[], int totalAtual) {
    int limite = 20 - totalAtual;
    int quantidadeCadastro = 0;
    int posicao;
    String nome;
    boolean nomeInvalido;
    int estoque;

    if (limite == 0) {
        IO.println("O estoque já atingiu o limite de 20 medicamentos.");
    } else {
        do {
            quantidadeCadastro = Integer.parseInt(IO.readln("Quantos medicamentos deseja cadastrar? (1 a " + limite + "): "));

            if (quantidadeCadastro < 1 || quantidadeCadastro > limite) {
                IO.println("Quantidade inválida. Digite um valor entre 1 e " + limite + ".");
            }
        } while (quantidadeCadastro < 1 || quantidadeCadastro > limite);

        for (int i = 0; i < quantidadeCadastro; i++) {
            posicao = totalAtual + i;

            do {
                nomeInvalido = false;
                nome = IO.readln("Digite o nome do medicamento " + (posicao + 1) + ": ");

                if (nome.equals("")) {
                    IO.println("O nome não pode ficar vazio.");
                    nomeInvalido = true;
                } else if (buscarSequencial(nome, nomes, posicao) != -1) {
                    IO.println("Esse medicamento já foi cadastrado. Digite outro nome.");
                    nomeInvalido = true;
                }
            } while (nomeInvalido);

            do {
                estoque = Integer.parseInt(IO.readln("Digite a quantidade em estoque (0 a 500): "));

                if (estoque < 0 || estoque > 500) {
                    IO.println("Quantidade inválida. Digite um valor entre 0 e 500.");
                }
            } while (estoque < 0 || estoque > 500);

            nomes[posicao] = nome;
            quantidades[posicao] = estoque;
        }
    }

    return totalAtual + quantidadeCadastro;
}

// Busca sequencial entre os já cadastrados: retorna o índice ou -1 se não achar.
int buscarSequencial(String nomeProcurado, String nomes[], int total) {
    int i = 0;
    int indice = -1;
    boolean achou = false;

    while (!achou && i < total) {
        if (nomes[i].equalsIgnoreCase(nomeProcurado)) {
            achou = true;
            indice = i;
        } else {
            i++;
        }
    }

    return indice;
}

// Ordena em ordem alfabética pelo nome e repete cada troca no vetor de quantidades.
void ordenarMedicamentos(String nomes[], int quantidades[], int total) {
    String nomeAuxiliar;
    int quantidadeAuxiliar;

    for (int i = 0; i < total - 1; i++) {
        for (int j = i + 1; j < total; j++) {
            if (nomes[i].compareToIgnoreCase(nomes[j]) > 0) {
                nomeAuxiliar = nomes[i];
                nomes[i] = nomes[j];
                nomes[j] = nomeAuxiliar;

                quantidadeAuxiliar = quantidades[i];
                quantidades[i] = quantidades[j];
                quantidades[j] = quantidadeAuxiliar;
            }
        }
    }
}

// Mostra Nome - Quantidade - Situação de cada medicamento cadastrado.
void listarMedicamentos(String nomes[], int quantidades[], int total) {
    IO.println();
    IO.println("=== LISTA DE MEDICAMENTOS ===");

    for (int i = 0; i < total; i++) {
        IO.println(nomes[i] + " - " + quantidades[i] + " - " + obterSituacao(quantidades[i]));
    }
}

// Menos de 10 unidades: "Repor Estoque"; caso contrário: "Disponível".
String obterSituacao(int quantidade) {
    String situacao;

    if (quantidade < 10) {
        situacao = "Repor Estoque";
    } else {
        situacao = "Disponível";
    }

    return situacao;
}

// Busca binária (o vetor precisa estar ordenado): retorna o índice ou -1 se não existir.
int pesquisarMedicamento(String nomeProcurado, String nomes[], int total) {
    int inicio = 0;
    int fim = total - 1;
    int meio;
    int comparacao;
    int indice = -1;
    boolean achou = false;

    while (inicio <= fim && !achou) {
        meio = (inicio + fim) / 2;
        comparacao = nomeProcurado.compareToIgnoreCase(nomes[meio]);

        if (comparacao == 0) {
            achou = true;
            indice = meio;
        } else if (comparacao < 0) {
            fim = meio - 1;
        } else {
            inicio = meio + 1;
        }
    }

    return indice;
}
