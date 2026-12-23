package com.example.data.bible

import com.example.data.local.ReadingPlanEntity
import java.util.Calendar

data class DailyVerseItem(
    val reference: String,
    val bookIndex: Int,
    val chapter: Int,
    val verse: Int,
    val text: String,
    val reflection: String,
    val themeTag: String
)

data class BibleThemeTopic(
    val id: String,
    val title: String,
    val keywords: List<String>,
    val description: String,
    val keyReferences: List<String>
)

object DailyVerseAndPlansData {

    val dailyVerses: List<DailyVerseItem> = listOf(
        DailyVerseItem(
            reference = "Salmos 23:1-2",
            bookIndex = 18, chapter = 23, verse = 1,
            text = "O Senhor é o meu pastor, nada me faltará. Deitar-me faz em verdes pastos, guia-me mansamente a águas tranquilas.",
            reflection = "Mesmo em dias agitados, há um convite sereno ao descanso e à confiança na condução divina.",
            themeTag = "Paz e Confiança"
        ),
        DailyVerseItem(
            reference = "Provérbios 3:5-6",
            bookIndex = 19, chapter = 3, verse = 5,
            text = "Confia no Senhor de todo o teu coração, e não te estribes no teu próprio entendimento. Reconhece-o em todos os teus caminhos, e ele endireitará as tuas veredas.",
            reflection = "A verdadeira sabedoria nasce quando trocamos a ansiedade pelo controle por uma entrega sincera.",
            themeTag = "Sabedoria"
        ),
        DailyVerseItem(
            reference = "Filipenses 4:6-7",
            bookIndex = 49, chapter = 4, verse = 6,
            text = "Não estejais inquietos por coisa alguma; antes as vossas petições sejam em tudo conhecidas diante de Deus pela oração e súplica, com ação de graças.",
            reflection = "A gratidão abre espaço para uma paz que protege a mente e o coração além da lógica humana.",
            themeTag = "Alívio da Ansiedade"
        ),
        DailyVerseItem(
            reference = "Isaías 40:31",
            bookIndex = 22, chapter = 40, verse = 31,
            text = "Mas os que esperam no Senhor renovarão as forças, subirão com asas como águias; correrão, e não se cansarão; caminharão, e não se fatigarão.",
            reflection = "Esperar não é passividade — é recolher fôlego novo na presença de quem sustenta o universo.",
            themeTag = "Renovação"
        ),
        DailyVerseItem(
            reference = "João 14:27",
            bookIndex = 42, chapter = 14, verse = 27,
            text = "Deixo-vos a paz, a minha paz vos dou; não vo-la dou como o mundo a dá. Não se turbe o vosso coração, nem se atemorize.",
            reflection = "A paz que Cristo oferece não depende da ausência de tempestades, mas da Sua presença dentro do barco.",
            themeTag = "Serenidade"
        ),
        DailyVerseItem(
            reference = "Lamentações 3:22-23",
            bookIndex = 24, chapter = 3, verse = 22,
            text = "As misericórdias do Senhor são a causa de não sermos consumidos, porque as suas misericórdias não têm fim; novas são cada manhã; grande é a tua fidelidade.",
            reflection = "Cada amanhecer carrega um recomeço real e fresco, livre do peso de ontem.",
            themeTag = "Esperança"
        ),
        DailyVerseItem(
            reference = "1 Coríntios 13:4,7",
            bookIndex = 45, chapter = 13, verse = 4,
            text = "O amor é sofredor, é benigno; tudo sofre, tudo crê, tudo espera, tudo suporta. O amor nunca falha.",
            reflection = "O amor genuíno é paciente nas pequenas coisas e constante quando mais importa.",
            themeTag = "Amor"
        ),
        DailyVerseItem(
            reference = "Josué 1:9",
            bookIndex = 5, chapter = 1, verse = 9,
            text = "Não to mandei eu? Esforça-te, e tem bom ânimo; não temas, nem te espantes; porque o Senhor teu Deus é contigo, por onde quer que andares.",
            reflection = "Coragem não é ausência de medo, mas dar o próximo passo sabendo que você não caminha sozinho.",
            themeTag = "Coragem"
        ),
        DailyVerseItem(
            reference = "Mateus 11:28",
            bookIndex = 39, chapter = 11, verse = 28,
            text = "Vinde a mim, todos os que estais cansados e oprimidos, e eu vos aliviarei.",
            reflection = "Um abraço aberto para descansar a alma sem precisar provar nada.",
            themeTag = "Descanso"
        ),
        DailyVerseItem(
            reference = "Romanos 8:28",
            bookIndex = 44, chapter = 8, verse = 28,
            text = "E sabemos que todas as coisas contribuem juntamente para o bem daqueles que amam a Deus, daqueles que são chamados segundo o seu propósito.",
            reflection = "Até capítulos difíceis podem ser tecidos em uma história maior de sentido e graça.",
            themeTag = "Propósito"
        ),
        DailyVerseItem(
            reference = "Salmos 121:1-2",
            bookIndex = 18, chapter = 121, verse = 1,
            text = "Levantarei os meus olhos para os montes, de onde vem o meu socorro. O meu socorro vem do Senhor que fez o céu e a terra.",
            reflection = "Olhar para cima muda a perspectiva de qualquer vale que atravessamos hoje.",
            themeTag = "Proteção"
        ),
        DailyVerseItem(
            reference = "Tiago 1:5",
            bookIndex = 58, chapter = 1, verse = 5,
            text = "E, se algum de vós tem falta de sabedoria, peça-a a Deus, que a todos dá liberalmente, e o não lança em rosto, e ser-lhe-á dada.",
            reflection = "Pedir direção não é sinal de fraqueza, mas o primeiro passo para decisões cheias de luz.",
            themeTag = "Direção"
        ),
        DailyVerseItem(
            reference = "1 João 4:18",
            bookIndex = 61, chapter = 4, verse = 18,
            text = "No amor não há temor, antes o perfeito amor lança fora o temor.",
            reflection = "Quanto mais nos sabemos amados, menor fica o espaço que o medo ocupa em nós.",
            themeTag = "Amor e Paz"
        ),
        DailyVerseItem(
            reference = "Neemias 8:10",
            bookIndex = 15, chapter = 8, verse = 10,
            text = "Não vos entristeçais; porque a alegria do Senhor é a vossa força.",
            reflection = "A alegria espiritual é uma nascente profunda que revigora corpo e espírito.",
            themeTag = "Alegria"
        )
    )

    fun verseForToday(): DailyVerseItem {
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return dailyVerses[dayOfYear % dailyVerses.size]
    }

    val themeTopics: List<BibleThemeTopic> = listOf(
        BibleThemeTopic("amor", "Amor", listOf("amor", "amar", "amados"), "A essência do caráter divino e do mandamento supremo.", listOf("1 Coríntios 13", "1 João 4", "João 3:16")),
        BibleThemeTopic("fe", "Fé", listOf("fé", "crê", "crede"), "Confiança firme nas promessas invisíveis de Deus.", listOf("Hebreus 11", "Romanos 8", "Efésios 2:8")),
        BibleThemeTopic("paz", "Paz & Ansiedade", listOf("paz", "descanso", "ansiedade", "inquiet"), "Versículos de alívio para a mente cansada.", listOf("Filipenses 4:6-7", "Salmos 23", "João 14:27")),
        BibleThemeTopic("sabedoria", "Sabedoria", listOf("sabedoria", "entendimento", "coração"), "Princípios práticos para decisões sábias.", listOf("Provérbios 3", "Tiago 1:5", "1 Reis 3:9")),
        BibleThemeTopic("anjos", "Anjos & Mistérios", listOf("anjo", "gigantes", "Abadom", "filhos de Deus"), "Seres celestiais, batalha espiritual e enigmas bíblicos.", listOf("Gênesis 6", "Salmos 91", "Apocalipse 9:11")),
        BibleThemeTopic("espirito", "Espírito Santo", listOf("Espírito", "fruto", "virtude"), "Ação consoladora e transformadora do Espírito.", listOf("Gálatas 5:22", "Atos 1:8", "Joel 2:28")),
        BibleThemeTopic("luz", "Luz & Esperança", listOf("luz", "esperança", "sol"), "Promessas de renovo em meio às trevas.", listOf("João 1:4-5", "Mateus 5:14", "Malaquias 4:2")),
        BibleThemeTopic("oracao", "Oração & Gratidão", listOf("orai", "oração", "graças"), "Como cultivar uma vida de diálogo diário com Deus.", listOf("Mateus 6:9-13", "1 Tessalonicenses 5:17", "2 Crônicas 7:14"))
    )

    fun defaultReadingPlans(): List<ReadingPlanEntity> = listOf(
        ReadingPlanEntity(
            title = "Paz em 7 Dias",
            description = "Uma jornada suave de sete leituras selecionadas para acalmar a ansiedade e renovar o coração.",
            focusCategory = "Devocional",
            totalDays = 7,
            completedDaysCsv = "",
            dailyReadingsSerialized = listOf(
                "Dia 1 · Salmos 23 — O Bom Pastor",
                "Dia 2 · Filipenses 4 — A Paz que Excede",
                "Dia 3 · Mateus 6 — Confiança no Amanhã",
                "Dia 4 · Salmos 91 — Abrigo do Altíssimo",
                "Dia 5 · João 14 — Não se Turbe o Coração",
                "Dia 6 · Isaías 40 — Asas como Águias",
                "Dia 7 · Salmos 121 — Socorro que Vem do Alto"
            ).joinToString("||"),
            isCustom = false
        ),
        ReadingPlanEntity(
            title = "Sabedoria: Salmos & Provérbios",
            description = "14 dias mergulhando na poesia espiritual e nos conselhos práticos de Davi e Salomão.",
            focusCategory = "Sabedoria",
            totalDays = 14,
            completedDaysCsv = "",
            dailyReadingsSerialized = (1..14).map { day ->
                when (day) {
                    1 -> "Dia 1 · Salmos 1 — Dois Caminhos"
                    2 -> "Dia 2 · Provérbios 3 — Confiança Total"
                    3 -> "Dia 3 · Salmos 23 — Pastos Verdes"
                    4 -> "Dia 4 · Provérbios 4 — Guarda o Coração"
                    5 -> "Dia 5 · Eclesiastes 3 — Tempo para Tudo"
                    6 -> "Dia 6 · Salmos 91 — Sombra do Onipotente"
                    7 -> "Dia 7 · Salmos 121 — Guarda de Israel"
                    8 -> "Dia 8 · Salmos 139 — Conhecido por Deus"
                    9 -> "Dia 9 · Jó 19 — Meu Redentor Vive"
                    10 -> "Dia 10 · Jó 42 — Restauração"
                    11 -> "Dia 11 · Cânticos 8 — Amor Forte como a Morte"
                    12 -> "Dia 12 · Tiago 1 — Pedindo Sabedoria"
                    13 -> "Dia 13 · Salmos 82 — Justiça Divina"
                    else -> "Dia 14 · Lamentações 3 — Misericórdias Novas"
                }
            }.joinToString("||"),
            isCustom = false
        ),
        ReadingPlanEntity(
            title = "Fundamentos dos Evangelhos (21 Dias)",
            description = "Conheça a vida, o Sermão do Monte, os milagres e os ensinos essenciais de Jesus Cristo.",
            focusCategory = "Evangelhos",
            totalDays = 21,
            completedDaysCsv = "",
            dailyReadingsSerialized = listOf(
                "Dia 1 · João 1 — O Verbo se Fez Carne",
                "Dia 2 · Lucas 1 — Anunciação e Graça",
                "Dia 3 · Mateus 5 — As Bem-Aventuranças",
                "Dia 4 · Mateus 6 — A Oração do Pai Nosso",
                "Dia 5 · João 3 — Novo Nascimento",
                "Dia 6 · Lucas 6 — Regra de Ouro",
                "Dia 7 · Mateus 11 — Descanso para a Alma",
                "Dia 8 · Marcos 11 — Oração com Fé",
                "Dia 9 · Marcos 12 — O Maior Mandamento",
                "Dia 10 · João 14 — O Caminho, a Verdade e a Vida",
                "Dia 11 · Atos 1 — A Promessa do Espírito",
                "Dia 12 · Romanos 8 — Mais que Vencedores",
                "Dia 13 · 1 Coríntios 13 — O Hino do Amor",
                "Dia 14 · 2 Coríntios 5 — Nova Criatura",
                "Dia 15 · Gálatas 5 — Fruto do Espírito",
                "Dia 16 · Efésios 2 — Salvos pela Graça",
                "Dia 17 · Efésios 6 — Armadura de Deus",
                "Dia 18 · Colossenses 3 — Vínculo da Perfeição",
                "Dia 19 · Hebreus 11 — Galeria da Fé",
                "Dia 20 · 1 João 4 — Deus é Amor",
                "Dia 21 · Apocalipse 21 — Novo Céu e Nova Terra"
            ).joinToString("||"),
            isCustom = false
        ),
        ReadingPlanEntity(
            title = "Raízes & Mistérios Proféticos (10 Dias)",
            description = "Estude Gênesis 6, o Conselho Divino, Daniel, Judas e Apocalipse em conexão com textos antigos.",
            focusCategory = "Profecia & Mistérios",
            totalDays = 10,
            completedDaysCsv = "",
            dailyReadingsSerialized = listOf(
                "Dia 1 · Gênesis 1 — A Criação e o Abismo",
                "Dia 2 · Gênesis 6 — Os Filhos de Deus e os Gigantes",
                "Dia 3 · Êxodo 3 — O Nome EU SOU (YHWH)",
                "Dia 4 · Salmos 82 — A Congregação dos Poderosos",
                "Dia 5 · Isaías 53 — O Servo Sofredor",
                "Dia 6 · Ezequiel 36 — Coração Novo",
                "Dia 7 · Daniel 2 — Revelador de Mistérios",
                "Dia 8 · Judas 1 — A Profecia de Enoque",
                "Dia 9 · Apocalipse 9 — O Anjo do Abismo (Abadom)",
                "Dia 10 · Apocalipse 21 — A Nova Jerusalém"
            ).joinToString("||"),
            isCustom = false
        )
    )

    fun generateCustomPlan(
        title: String,
        focusArea: String,
        days: Int
    ): ReadingPlanEntity {
        val safeDays = days.coerceIn(3, 90)
        val pool: List<BibleBookMeta> = when (focusArea) {
            "Antigo Testamento" -> BibleBooksCatalog.books.filter { it.testament == "AT" }
            "Novo Testamento" -> BibleBooksCatalog.books.filter { it.testament == "NT" }
            "Evangelhos & Cartas" -> BibleBooksCatalog.books.filter { it.index in 39..64 }
            "Salmos & Sabedoria" -> BibleBooksCatalog.books.filter { it.category == "Poéticos" }
            "Profetas & Apocalipse" -> BibleBooksCatalog.books.filter {
                it.category.contains("Profetas") || it.category == "Profético"
            }
            else -> BibleBooksCatalog.books
        }
        val readings = (1..safeDays).map { day ->
            val book = pool[(day - 1) % pool.size]
            val chap = (((day - 1) / pool.size) % book.totalChapters) + 1
            "Dia $day · ${book.name} $chap"
        }
        return ReadingPlanEntity(
            title = title.trim().ifEmpty { "Plano Personalizado ($safeDays dias)" },
            description = "Plano personalizado focado em $focusArea com meta de $safeDays dias de leitura contínua.",
            focusCategory = focusArea,
            totalDays = safeDays,
            completedDaysCsv = "",
            dailyReadingsSerialized = readings.joinToString("||"),
            isCustom = true
        )
    }
}
