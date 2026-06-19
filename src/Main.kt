import jdk.jfr.Percentage

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {


    class Produto constructor (
       var nome: String,
       var preço: Double,
       var quantidadeEstoque: Int
    )

       val produto1 = Produto("Arroz", 8.50, 100)
       val produto2 = Produto("Feijão", 7.00, 50)
       val produto3 = Produto("Macarrão", 4.50, 200);

    println("Produto: ${produto1.nome}  Preço: RS ${produto1.preço}  Estoque: ${produto1.quantidadeEstoque}")
    println("Produto: ${produto2.nome}  Preço: RS ${produto2.preço}  Estoque: ${produto2.quantidadeEstoque}")
    println("Produto: ${produto3.nome}  Preço: RS ${produto3.preço}  Estoque: ${produto3.quantidadeEstoque}")

    }




