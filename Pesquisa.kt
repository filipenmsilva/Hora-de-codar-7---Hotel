package Hotel.HotelBergamota

fun pesquisa(nome: String) {
    println("Olá $nome!")
    println("Escolha uma opção:")
    println("1 - Cadastro\n2 - Pesquisa\n3 - Listar\n4 - Sair")

    var escolha = readln().toIntOrNull()
    while (escolha == null || escolha > 4) {
        println("Opção inválida, tente novamente.")
        println("Escolha uma opção:")
        println("1 - Cadastro\n2 - Pesquisa\n3 - Listar\n4 - Sair")
        escolha = readln().toIntOrNull()
    }

    when (escolha) {
        1 -> cadastrarHospede(listadeHospedes, nome)
        2 -> pesquisarHospede(listadeHospedes, nome)
        3 -> listarHospedes(listadeHospedes, nome)
        4 -> sairCadastro(nome)
        else -> println("Tente novamente!")
    }

}

val listadeHospedes = mutableListOf<String>()

fun cadastrarHospede(listaHospede: MutableList<String>, nome: String) {

    if (listaHospede.size >=15 ) {
        println("A lista atingiu o limite de 15 hóspedes.")
        return
    }

    println("Qual o nome do Hóspede?")
    var nomeHospede = readln()

    while (nomeHospede.isEmpty()) {
        println("Nome invalido, tente novamente")
        println("Qual o nome do Hóspede?")
        nomeHospede = readln()
    }
    println("$nomeHospede foi cadastrado com sucesso!")

    listadeHospedes.add(nomeHospede)
    pesquisa(nome)
}

fun pesquisarHospede(listaHospedes: MutableList<String>, nome: String) {
    println("$nome, quem você esta procurando?")
    var pesquisaHospede = readln()
    while (pesquisaHospede.isEmpty()) {
        println("Nome invalido, tente novamente")
        println("Quem você esta procurando?")
        pesquisaHospede = readln()
    }
for (hospede in listaHospedes) {
    if (hospede.equals(pesquisaHospede, ignoreCase = true)) {
        println("$pesquisaHospede foi encontrado!")
        pesquisa(nome)
        return
    }
}
    println("$pesquisaHospede não foi encontrado!")
    pesquisa(nome)
}

fun listarHospedes(listaHospede: MutableList<String>, nome: String) {
    println("Esses são os atuais hóspedes:")
    if (listaHospede.isEmpty()) {
        println("A lista esta vazia")
    }else{
        for (i in listaHospede.size - 1 downTo 0) {
            println(listaHospede[i])
        }
    }
    pesquisa(nome)
}

fun sairCadastro(nome: String) {
    println("Deseja voltar a pagina inicial?(S/N)")
    val escolha = readln()
    if (escolha.equals("S", ignoreCase = true)) {
        println("Voltando para o inicio")
        home(nome)
    }else{
        pesquisa(nome)
    }
}