fun main() {

    val tarefas = mutableListOf<String>()
    var opcao: Int?

    do {
        println("\n===== MENU TO-DO LIST =====")
        println("1 - Adicionar tarefa")
        println("2 - Concluir tarefa")
        println("3 - Listar tarefas pendentes")
        println("0 - Sair")
        print("Escolha uma opção: ")

        opcao = readLine()?.toIntOrNull()

        when (opcao) {
            1 -> adicionarTarefa(tarefas)
            2 -> concluirTarefa(tarefas)
            3 -> listarTarefas(tarefas)
            0 -> println("Encerrando o sistema...")
            else -> println("Opção inválida!")
        }

    } while (opcao != 0)
}


// FUNÇÃO PARA ADICIONAR TAREFA
fun adicionarTarefa(lista: MutableList<String>) {
    print("Digite a nova tarefa: ")
    val tarefa = readLine()

    if (!tarefa.isNullOrBlank()) {
        lista.add(tarefa)
        println("Tarefa adicionada com sucesso!")
    } else {
        println("Tarefa inválida!")
    }
}


// FUNÇÃO PARA LISTAR TAREFAS
fun listarTarefas(lista: MutableList<String>) {
    if (lista.isEmpty()) {
        println("Nenhuma tarefa pendente.")
    } else {
        println("\nTarefas pendentes:")
        for ((indice, tarefa) in lista.withIndex()) {
            println("${indice + 1} - $tarefa")
        }
    }
}

//FUNCAO PRA CONCLUIR TAREFAS
fun concluirTarefa(lista: MutableList<String>) {
    
    
    if (lista.isEmpty()) {
        println("Nenhuma tarefa pendente.")
    } else {
        listarTarefas(lista)
        println("\ndigite a tarefa para concluir NUMERO!: ")
        var opcaoDELETE: Int?
        
        opcaoDELETE = readLine()?.toIntOrNull()
        
        var opcaoIndexDEL = (opcaoDELETE ?: 0) - 1
        
        lista.removeAt(opcaoIndexDEL)
        
        println("Concluido com sucesso!")       
    }

        
    
}
