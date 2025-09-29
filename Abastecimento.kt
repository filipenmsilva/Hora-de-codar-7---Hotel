package Hotel.HotelBergamota

fun abastecimento(nome: String) {
    println("Qual o valor do álcool no posto Wayne Oil?")
    var alcoolWayne = readLine()!!.toDoubleOrNull()
    while (alcoolWayne == null || alcoolWayne <= 0) {
        println("Valor inválido, tente novamente")
        println("Qual o valor do álcool no posto Wayne Oil?")
         alcoolWayne = readLine()!!.toDoubleOrNull()
    }

    println("Qual o valor da gasolina no posto Wayne Oil?")
    var gasolinaWayne = readLine()!!.toDoubleOrNull()
    while (gasolinaWayne == null || gasolinaWayne <= 0) {
        println("Valor inválido, tente novamente")
        println("Qual o valor da gasolina no posto Wayne Oil?")
         gasolinaWayne = readLine()!!.toDoubleOrNull()
    }

    println("Qual o valor do álcool no posto Stark Petrol?")
    var alcoolStark = readLine()!!.toDoubleOrNull()
    while (alcoolStark == null || alcoolStark <= 0) {
        println("Valor inválido, tente novamente")
        println("Qual o valor do álcool no posto Stark Petrol?")
         alcoolStark = readLine()!!.toDoubleOrNull()
    }

    println("Qual o valor da gasolina no posto Stark Petrol?")
    var gasolinaStark = readLine()!!.toDoubleOrNull()
    while (gasolinaStark == null || gasolinaStark <= 0) {
        println("Valor inválido, tente novamente")
        println("Qual o valor da gasolina no posto Stark Petrol?")
         gasolinaStark = readLine()!!.toDoubleOrNull()
    }

    if (gasolinaStark < gasolinaWayne){
        if (gasolinaStark - (gasolinaWayne*0.3) >= alcoolStark ){
            println("$nome, é mais barato abastecer com álcool no posto Stark Petrol")
            println("O preço total do abastecimento é de R$${"%.2f".format(alcoolStark * 42)}")
        }else if (gasolinaStark - (gasolinaWayne*0.3) >= alcoolWayne){
            println("$nome, é mais barato abastecer com álcool no posto Wayne Oil")
            println("O preço total do abastecimento é de R$${"%.2f".format(alcoolWayne * 42)}")
        }else{
            println("$nome, é mais barato abastecer com gasolina no posto Stark Petrol")
            println("O preço total do abastecimento é de R$${"%.2f".format(gasolinaStark * 42)}")
        }
    }else{
        if (gasolinaWayne - (gasolinaWayne*0.3) >= alcoolWayne ){
            println("$nome, é mais barato abastecer com álcool no posto Wayne Oil")
            println("O preço total do abastecimento é de R$${"%.2f".format(alcoolWayne * 42)}")
        }else if (gasolinaWayne - (gasolinaWayne*0.3) >= alcoolStark){
            println("$nome, é mais barato abastecer com álcool no posto Stark Petrol")
            println("O preço total do abastecimento é de R$${"%.2f".format(alcoolStark * 42)}")
        }else{
            println("$nome, é mais barato abastecer com gasolina no posto Wayne Oil")
            println("O preço total do abastecimento é de R$${"%.2f".format(gasolinaWayne * 42)}")
        }
    }
    home(nome)
}