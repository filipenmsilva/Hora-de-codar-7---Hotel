package Hotel.HotelBergamota

fun manutencao(nome: String) {

    val listaEmpresas = mutableListOf<String>()
    val precos = mutableListOf<Double>()

    do {
        println("Qual o nome da empresa?")
        var empresa = readLine()!!
        while (empresa.length == 0) {
            println("Nome inválido, tente novamente")
            println("Qual o nome da empresa?")
            empresa = readLine()!!
        }

        println("Qual o valor por aparelho?")
        var valorPorAparelho = readLine()!!.toDoubleOrNull()
        while (valorPorAparelho == null || valorPorAparelho <=0) {
            println("Valor inválido, tente novamente")
            println("Qual o valor por aparelho?")
            valorPorAparelho = readLine()!!.toDoubleOrNull()
        }

        println("Qual a quantidade de aparelhos?")
        var quantidade = readLine()!!.toIntOrNull()
        while (quantidade == null ||quantidade <= 0) {
            println("Valor inválido, tente novamente")
            println("Qual a quantidade de aparelhos?")
            quantidade = readLine()!!.toIntOrNull()
        }

        println("Qual a porcentagem de desconto?")
        var desconto = readLine()!!.toDoubleOrNull()
        while (desconto == null || desconto < 0 || desconto > 100) {
            println("Valor inválido, tente novamente")
            println("Qual a porcentagem de desconto?")
            desconto = readLine()!!.toDoubleOrNull()
        }

        println("Qual o número mínimo de aparelhos para conseguir o desconto?")
        var minimoDesconto = readLine()!!.toIntOrNull()
        while (minimoDesconto == null || minimoDesconto <= 0) {
            println("Valor inválido, tente novamente")
            println("Qual o número mínimo de aparelhos para conseguir o desconto?")
            minimoDesconto = readLine()!!.toIntOrNull()
        }

        if (quantidade >= minimoDesconto) {
            val valorTotal = (valorPorAparelho * quantidade) * (1 - desconto / 100)
            println("O valor total a ser pago à empresa $empresa é R$${"%.2f".format(valorTotal)} com desconto.")
            listaEmpresas.add(empresa)
            precos.add(valorTotal.toDouble())
        } else {
            val valorTotal = valorPorAparelho * quantidade
            println("O valor total a ser pago à empresa $empresa é R$${"%.2f".format(valorTotal)} sem desconto.")
            listaEmpresas.add(empresa)
            precos.add(valorTotal.toDouble())
        }

        println("Deseja informar novos dados? (S/N)")
        var escolha = readln()
        while (escolha.isEmpty() || (escolha.uppercase() != "S" && escolha.uppercase() != "N")) {
            println("Opção inválida, tente novamente")
            println("Deseja informar novos dados? (S/N)")
            escolha = readln()
        }

    }while (escolha.equals("S", ignoreCase = true))
    println("O orçamento de melhor valor é da empresa ${listaEmpresas[precos.indexOf(precos.minOrNull()!!)]} com o valor de R$${"%.2f".format(precos.minOrNull())}")
    home(nome)
}