package Hotel.HotelBergamota

fun eventos(nome: String) {

    println("Parte 1: Quantidade de Convidados")
    println("Quantos convidados irão participar do evento?")
    var convidados = readln().toIntOrNull()
    while (convidados == null || convidados > 350 || convidados <=0) {
        println("Valor invalido, tente novamente")
        println("A capacidade máxima é de 350 convidados.")
        println("Quantos convidados irão participar do evento?")
        convidados = readln().toIntOrNull()
    }
    if (convidados > 220 ) {
        println("Use o auditorio Colorado")
    }
    else{
        val cadeiras = convidados - 150
        println("Use o auditorio Laranja")
        if (cadeiras > 0){
            println("Adicione mais $cadeiras cadeiras")
        }
    }
    println("Parte 2: Agenda")
    println("Qual o dia do evento? (Da semana)")
   var dia = readln().uppercase()
    while (dia.length == 0 || dia != "SEGUNDA" && dia != "TERCA" && dia != "QUARTA" && dia != "QUINTA" && dia != "SEXTA" && dia != "SABADO" && dia != "DOMINGO"){
        println("Valor invalido, tente novamente")
        println("Qual o dia do evento? (Da semana)")
        dia = readln().toString()
    }

    println("Qual o horário do evento? (Ex: 14)")
    var horario = readln().toIntOrNull()

    if (dia == "SABADO" || dia == "DOMINGO") {
        while (horario == null || horario < 7 || horario > 15) {
            println("Valor invalido, tente novamente")
            println("Nos finais de semana o horário é das 7h às 15h")
            println("Qual o horário do evento? (Ex: 14)")
            horario = readln().toIntOrNull()
        }

    }else{
        while (horario == null || horario < 7 || horario > 23) {
            println("Valor invalido, tente novamente")
            println("Nos dias de semana o horário é das 7h às 23h")
            println("Qual o horário do evento? (Ex: 14)")
            horario = readln().toIntOrNull()
        }
    }
        println("Horário valido")
        println("Qual o nome da empresa?")
        val empresa = readln()

        println("Auditório reservado para $empresa no dia $dia às $horario horas, com $convidados convidados.")

    println("Parte 3: Garçon(s)" )
    var garcons = convidados / 12

    if (convidados % 12 != 0) {
        garcons++
    }
    println("Qual a duração do evento? (Em horas)" )
    var duracao = readln().toIntOrNull()
    while (duracao == null || duracao <= 0) {
        println("Valor invalido, tente novamente")
        println("Qual a duração do evento? (Em horas)")
        duracao = readln().toIntOrNull()
    }
    garcons += (duracao/2)
    println("Serão necessários $garcons garçon(s) para o evento.")
    val valorGarcom = garcons * (10.5 * duracao)
    println("O valor total dos garçons é de R$$valorGarcom")

    println("Part 4: Buffet" )
    val quantCafe = 0.2 * convidados
    val quantAgua = 0.5 * convidados
    val quantSalgado = 7 * convidados

    var cemSalgado = quantSalgado / 100
    if (quantSalgado % 100 != 0) {
        cemSalgado++
    }

    val valorBuffet = (quantCafe * 0.8) + (quantAgua * 0.4) + (cemSalgado * 34)

    println("Para o evento serão necessários: \n$quantCafe litros de café\n$quantAgua litros de água\n$quantSalgado salgados")

    println("Parte 5: Resumo" )
    println("Evento no auditório ${if (convidados > 220) "Colorado" else "Laranja"}")
    println("Nome da empresa: $empresa")
    println("Data do evento: $dia às $horario até ${horario + duracao} horas")
    println("Número de convidados: $convidados")
    println("Número de garçons: $garcons")
    println("\nValor total dos garçons: R$$valorGarcom")
    println("Valor total do buffet: R$$valorBuffet")
    val valorTotal = valorGarcom + valorBuffet
    println("\nValor total do evento: R$$valorTotal")

    println("Gostaria de efetuar a reserva do evento? (S/N)")
    val reserva = readln()
    if (reserva.equals("S", ignoreCase = true)) {
        println("Evento reservado com sucesso!")
    } else {
        println("Reserva cancelada, voltando ao início")
    }
    return
}

