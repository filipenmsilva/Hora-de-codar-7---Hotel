package Hotel.HotelBergamota

fun cadastro(nome: String) {

    println("$nome, qual o valor padrão da diária?")
    var preco = readln().toDoubleOrNull()
    while (preco == null || preco <= 0) {
        println("Valor invalido, tente novamente")
        println("$nome, qual o valor padrão da diária?")
        preco = readln().toDoubleOrNull()
    }

    var nomeHospede: String
    var gratis = 0
    var meia = 0
    var cheia = 0


    while (true) {
        println("Qual o nome do Hóspede?")
        nomeHospede = readln()

        while (nomeHospede.isEmpty()) {
            println("Nome invalido, tente novamente")
            println("Qual o nome do Hóspede?")
            nomeHospede = readln()
        }

        if (nomeHospede.equals("PARE", ignoreCase = true)) {
            println("Cadastro encerrado")
            break
        }

        println("Qual a idade do hóspede?")
        var idade = readln().toIntOrNull()

        while (idade == null || idade < 0) {
            println("Idade invalida, tente novamente")
            println("Qual a idade do hóspede?")
            idade = readln().toIntOrNull()
        }

        println("$nomeHospede foi cadastrado com sucesso!")

        if (idade <= 6) {
            println("$nomeHospede tem gratuidade")
            gratis++
        } else if (idade >= 60) {
            println("$nomeHospede paga meia")
            meia++
        }else{
            cheia++
        }
    }

    var total: Double = (preco * cheia) + ((preco / 2) * meia)

    println("$nome, o valor total das hospedagens foi de R$$total; $gratis gratuidade(s); $meia meia(s)")

    home(nome)
}