package Hotel.HotelBergamota
import kotlin.system.exitProcess

fun main() {

    val nome: String

    nome = askname()
    askpassword()

    println("Olá $nome, Bem-vindo ao Hotel Bergamota. É um imenso prazer ter você por aqui!")
    home(nome)
}

fun home(nome: String) {
    println("Bem-vindo ao Hotel Bergamota $nome")
    println("Escolha uma opção:")
    println("1 - Reserva\n2 - Cadastro\n3 - Pesquisa\n4 - Eventos\n5 - Abastecimento\n6 - Manutenção\n7 - Sair")

    var escolha = readln().toIntOrNull()

    while (escolha == null || escolha > 7 || escolha <= 0) {
        println("Opção inválida, tente novamente.")
        println("Escolha uma opção:")
        println("1 - Reserva\n2 - Cadastro\n3 - Pesquisa\n4 - Eventos\n5 - Abastecimento\n6 - Manutenção\n7 - Sair")
        escolha = readln().toIntOrNull()
    }

    when (escolha) {
        1 -> reserva(nome)
        2 -> cadastro(nome)
        3 -> pesquisa(nome)
        4 -> eventos(nome)
        5 -> abastecimento(nome)
        6 -> manutencao(nome)
        7 -> sairDoHotel(nome)
        else -> {
            println("Opção inválida, tente novamente.")
            home(nome)
        }
    }
}

fun askname(): String {
    println("Qual seu nome?")
    return readLine().toString()
}
fun askpassword(): Int{
    var senha: Int? = null

    do {
        println("Digite sua senha:")
        senha = readln().toIntOrNull()
        if (senha != 2678) {
            println("Senha incorreta, tente novamente")
        }
    }while (senha != 2678)
    println("Senha correta acesso liberado")
    return senha
}
fun sairDoHotel(nome: String) {
    println("Muito obrigado e até logo, $nome")
    return exitProcess(0)
}
