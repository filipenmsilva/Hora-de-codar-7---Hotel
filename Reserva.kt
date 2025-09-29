package Hotel.HotelBergamota

val quartos = MutableList(20) { i -> "${i + 1} - livre" }

fun reserva(nome: String) {


    println("Qual o valor da diaria?")
    var diaria: Double? = readln().toDoubleOrNull()
    while (diaria == null || diaria <= 0) {
        println("valor invalido, tente novamente")
        println("Qual o valor da diaria?")
        diaria = readln().toDoubleOrNull()
    }

    println("Quantas diarias serão necessarias?")
    var dias: Double? = readln().toDoubleOrNull()
    while (dias == null || dias <= 0 || dias > 30) {
        println("valor invalido, tente novamente")
        println("Quantas diarias serão necessarias?")
        dias = readln().toDoubleOrNull()
    }

    val preco = dias * diaria
    println("O valor de $dias dias é de R$$preco")

    println("Qual o nome do Hóspede?")
    val name_hospede = readln().toString()

    println("Qual o quarto para reserva? (1-20)")
    var escolha = readln().toIntOrNull()

    while (escolha == null || escolha <= 0 || escolha > 20 || quartos[escolha-1] == "${escolha} - reservado"){
        println("Falha na reserva")
        println("Situação dos quartos a seguir: ")
        println(quartos)
        println("Qual o quarto para reserva? (1-20)")
        escolha = readln().toIntOrNull()
    }

    println("Quarto livre, \n$name_hospede, deseja confimar a reserva?(S/N)")
    val confirmar = readln()
    if (confirmar.equals("S", ignoreCase = true)) {
        quartos[escolha - 1] = "${escolha} - reservado"
        println("Quarto "+ quartos[escolha-1])
    } else {
        println("Reserva cancelada, voltando ao início")
    }
    home(nome)
}