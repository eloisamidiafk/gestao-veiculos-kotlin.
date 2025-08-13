// Classe abstrata
abstract class Veiculo(
    val modelo: String,
    val placa: String,
    val anoFabricacao: Int
) {
    abstract fun exibirDados()
}

// Subclasse Carro
class Carro(
    modelo: String,
    placa: String,
    anoFabricacao: Int,
    val quantidadePortas: Int
) : Veiculo(modelo, placa, anoFabricacao) {

    override fun exibirDados() {
        println("Carro - Modelo: $modelo, Placa: $placa, Ano: $anoFabricacao, Portas: $quantidadePortas")
    }
}

// Subclasse Moto
class Moto(
    modelo: String,
    placa: String,
    anoFabricacao: Int,
    val cilindradas: Int
) : Veiculo(modelo, placa, anoFabricacao) {

    override fun exibirDados() {
        println("Moto - Modelo: $modelo, Placa: $placa, Ano: $anoFabricacao, Cilindradas: $cilindradas")
    }
}

// Subclasse Caminhão
class Caminhao(
    modelo: String,
    placa: String,
    anoFabricacao: Int,
    val cargaMaximaKg: Double
) : Veiculo(modelo, placa, anoFabricacao) {

    override fun exibirDados() {
        println("Caminhão - Modelo: $modelo, Placa: $placa, Ano: $anoFabricacao, Carga Máxima: $cargaMaximaKg kg")
    }
}

// Função que usa polimorfismo
fun mostrarFrota(frota: List<Veiculo>) {
    for (veiculo in frota) {
        veiculo.exibirDados()
    }
}

// Função principal
fun main() {
    val frota = listOf(
        Carro("Fiat Uno", "ABC-1234", 2010, 4),
        Moto("Honda CG", "XYZ-5678", 2018, 150),
        Caminhao("Volvo FH", "QWE-9876", 2020, 25000.0)
    )

    mostrarFrota(frota)
}
