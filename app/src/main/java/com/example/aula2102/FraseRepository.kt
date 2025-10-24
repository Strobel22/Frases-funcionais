package  br.gov.sp.appmotivation.com.example.aula2102

import kotlin.random.Random

class FraseRepository {
    data class frase(val descricao: String, val categoria : Int)

    val all = 0;
    val happy = 1;
    val sunny = 2;

    private val listPhrases: List<frase> = listOf(
        frase("Não sabendo que era impossível, foi lá e fez.", happy),
        frase("Você não é derrotado quando perde, você é derrotado quando desiste!", happy),
        frase("Quando está mais escuro, vemos mais estrelas!", happy),
        frase("Insanidade é fazer sempre a mesma coisa e esperar um resultado diferente.", happy),
        frase("Não pare quando estiver cansado, pare quando tiver terminado.", happy),
        frase("O que você pode fazer agora que tem o maior impacto sobre o seu sucesso?", happy),
        frase("A melhor maneira de prever o futuro é inventá-lo.", sunny),
        frase("Você perde todas as chances que você não aproveita.", sunny),
        frase("Fracasso é o condimento que dá sabor ao sucesso.", sunny),
        frase(" Enquanto não estivermos comprometidos, haverá hesitação!", sunny),
        frase("Se você não sabe onde quer ir, qualquer caminho serve.", sunny),
        frase("Se você acredita, faz toda a diferença.", sunny),
        frase("Riscos devem ser corridos, porque o maior perigo é não arriscar nada!", sunny)
    )

    fun getFrase(valor : Int): String {
        val fraseSorteada = listPhrases.filter { it.categoria == valor || valor == all}
        val randomIndex = Random.nextInt(fraseSorteada.size)
        return fraseSorteada[randomIndex].descricao
    }
}