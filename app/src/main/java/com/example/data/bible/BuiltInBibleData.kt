package com.example.data.bible

import com.example.data.local.BibleVerseEntity
import com.example.data.local.BibleVersionEntity

object BuiltInBibleData {

    val catalogVersions: List<BibleVersionEntity> = listOf(
        BibleVersionEntity(
            versionCode = "ACF",
            name = "Almeida Corrigida Fiel (ACF)",
            language = "Português (Brasil)",
            languageTag = "pt-BR",
            description = "Tradução clássica e fiel aos manuscritos tradicionais. Inclui seleção essencial 100% offline e permite baixar os 31.102 versículos completos.",
            downloadUrl = "https://raw.githubusercontent.com/thiagobodruk/bible/master/json/pt_acf.json",
            isDownloaded = true,
            isFullTextDownloaded = false,
            isBuiltIn = true,
            verseCount = 0
        ),
        BibleVersionEntity(
            versionCode = "NVI",
            name = "Nova Versão Internacional (NVI)",
            language = "Português (Brasil)",
            languageTag = "pt-BR",
            description = "Linguagem contemporânea, clara e fluente, equilibrando fidelidade textual e naturalidade na leitura diária.",
            downloadUrl = "https://raw.githubusercontent.com/thiagobodruk/bible/master/json/pt_nvi.json",
            isDownloaded = false,
            isFullTextDownloaded = false,
            isBuiltIn = false,
            verseCount = 31102
        ),
        BibleVersionEntity(
            versionCode = "AA",
            name = "Almeida Revisada Imprensa Bíblica (AA)",
            language = "Português (Brasil)",
            languageTag = "pt-BR",
            description = "Tradução consagrada de João Ferreira de Almeida em linguagem clássica revisada para estudo profundo.",
            downloadUrl = "https://raw.githubusercontent.com/thiagobodruk/bible/master/json/pt_aa.json",
            isDownloaded = false,
            isFullTextDownloaded = false,
            isBuiltIn = false,
            verseCount = 31102
        ),
        BibleVersionEntity(
            versionCode = "KJV",
            name = "King James Version (KJV)",
            language = "English",
            languageTag = "en-US",
            description = "Tradução histórica em inglês (1611), excelente para estudos comparativos e etimológicos.",
            downloadUrl = "https://raw.githubusercontent.com/thiagobodruk/bible/master/json/en_kjv.json",
            isDownloaded = false,
            isFullTextDownloaded = false,
            isBuiltIn = false,
            verseCount = 31102
        ),
        BibleVersionEntity(
            versionCode = "RVR",
            name = "Reina-Valera 1960 (RVR)",
            language = "Español",
            languageTag = "es-ES",
            description = "A tradução mais amada da Bíblia em língua espanhola, ideal para estudo bilíngue offline.",
            downloadUrl = "https://raw.githubusercontent.com/thiagobodruk/bible/master/json/es_rvr.json",
            isDownloaded = false,
            isFullTextDownloaded = false,
            isBuiltIn = false,
            verseCount = 31102
        )
    )

    private fun chapterVerses(
        bookIndex: Int,
        chapter: Int,
        verses: List<Pair<Int, String>>,
        versionCode: String = "ACF"
    ): List<BibleVerseEntity> {
        val meta = BibleBooksCatalog.byIndex(bookIndex)
        return verses.map { (vNum, text) ->
            BibleVerseEntity(
                versionCode = versionCode,
                bookIndex = bookIndex,
                bookAbbrev = meta.abbrev,
                bookName = meta.name,
                testament = meta.testament,
                chapter = chapter,
                verse = vNum,
                text = text
            )
        }
    }

    fun buildOfflineStarterVerses(): List<BibleVerseEntity> {
        val list = mutableListOf<BibleVerseEntity>()

        // 0 - Gênesis 1 (completo), 2, 3, 6 (Nephilins!)
        list += chapterVerses(0, 1, listOf(
            1 to "No princípio criou Deus os céus e a terra.",
            2 to "E a terra era sem forma e vazia; e havia trevas sobre a face do abismo; e o Espírito de Deus se movia sobre a face das águas.",
            3 to "E disse Deus: Haja luz; e houve luz.",
            4 to "E viu Deus que era boa a luz; e fez Deus separação entre a luz e as trevas.",
            5 to "E Deus chamou à luz Dia; e às trevas chamou Noite. E foi a tarde e a manhã, o dia primeiro.",
            6 to "E disse Deus: Haja uma expansão no meio das águas, e haja separação entre águas e águas.",
            7 to "E fez Deus a expansão, e fez separação entre as águas que estavam debaixo da expansão e as águas que estavam sobre a expansão; e assim foi.",
            8 to "E chamou Deus à expansão Céus, e foi a tarde e a manhã, o dia segundo.",
            9 to "E disse Deus: Ajuntem-se as águas debaixo dos céus num lugar; e apareça a porção seca; e assim foi.",
            10 to "E chamou Deus à porção seca Terra; e ao ajuntamento das águas chamou Mares; e viu Deus que era bom.",
            11 to "E disse Deus: Produza a terra erva verde, erva que dê semente, árvore frutífera que dê fruto segundo a sua espécie, cuja semente está nela sobre a terra; e assim foi.",
            14 to "E disse Deus: Haja luminares na expansão dos céus, para haver separação entre o dia e a noite; e sejam eles para sinais e para tempos determinados e para dias e anos.",
            26 to "E disse Deus: Façamos o homem à nossa imagem, conforme a nossa semelhança; e domine sobre os peixes do mar, e sobre as aves dos céus, e sobre o gado, e sobre toda a terra.",
            27 to "E criou Deus o homem à sua imagem; à imagem de Deus o criou; homem e mulher os criou.",
            28 to "E Deus os abençoou, e Deus lhes disse: Frutificai e multiplicai-vos, e enchei a terra, e sujeitai-a.",
            31 to "E viu Deus tudo quanto tinha feito, e eis que era muito bom; e foi a tarde e a manhã, o dia sexto."
        ))
        list += chapterVerses(0, 2, listOf(
            1 to "Assim os céus, a terra e todo o seu exército foram acabados.",
            2 to "E havendo Deus acabado no dia sétimo a obra que fizera, descansou no sétimo dia de toda a sua obra, que tinha feito.",
            7 to "E formou o Senhor Deus o homem do pó da terra, e soprou em suas narinas o fôlego da vida; e o homem foi feito alma vivente.",
            8 to "E plantou o Senhor Deus um jardim no Éden, do lado oriental; e pôs ali o homem que tinha formado.",
            18 to "E disse o Senhor Deus: Não é bom que o homem esteja só; far-lhe-ei uma ajudadora idônea para ele."
        ))
        list += chapterVerses(0, 6, listOf(
            1 to "E aconteceu que, como os homens começaram a multiplicar-se sobre a face da terra, e lhes nasceram filhas,",
            2 to "Viram os filhos de Deus que as filhas dos homens eram formosas; e tomaram para si mulheres de todas as que escolheram.",
            3 to "Então disse o Senhor: Não contenderá o meu Espírito para sempre com o homem; porque ele também é carne; porém os seus dias serão cento e vinte anos.",
            4 to "Havia naqueles dias gigantes na terra; e também depois, quando os filhos de Deus entraram às filhas dos homens e delas geraram filhos; estes eram os valentes que houve na antiguidade, os homens de fama.",
            5 to "E viu o Senhor que a maldade do homem se multiplicara sobre a terra e que toda a imaginação dos pensamentos de seu coração era só má continuamente.",
            8 to "Noé, porém, achou graça aos olhos do Senhor.",
            12 to "E viu Deus a terra, e eis que estava corrompida; porque toda a carne havia corrompido o seu caminho sobre a terra."
        ))
        // 1 - Êxodo 3, 20
        list += chapterVerses(1, 3, listOf(
            14 to "E disse Deus a Moisés: EU SOU O QUE SOU. Disse mais: Assim dirás aos filhos de Israel: EU SOU me enviou a vós."
        ))
        list += chapterVerses(1, 20, listOf(
            1 to "Então falou Deus todas estas palavras, dizendo:",
            2 to "Eu sou o Senhor teu Deus, que te tirei da terra do Egito, da casa da servidão.",
            3 to "Não terás outros deuses diante de mim.",
            7 to "Não tomarás o nome do Senhor teu Deus em vão; porque o Senhor não terá por inocente o que tomar o seu nome em vão.",
            8 to "Lembra-te do dia do sábado, para o santificar.",
            12 to "Honra a teu pai e a tua mãe, para que se prolonguem os teus dias na terra que o Senhor teu Deus te dá.",
            13 to "Não matarás.",
            14 to "Não adulterarás.",
            15 to "Não furtarás.",
            16 to "Não dirás falso testemunho contra o teu próximo.",
            17 to "Não cobiçarás a casa do teu próximo, não cobiçarás a mulher do teu próximo, nem o seu servo, nem a sua serva, nem coisa alguma do teu próximo."
        ))
        // 2 - Levítico
        list += chapterVerses(2, 19, listOf(
            2 to "Fala a toda a congregação dos filhos de Israel, e dize-lhes: Santos sereis, porque eu, o Senhor vosso Deus, sou santo.",
            18 to "Não te vingarás nem guardarás ira contra os filhos do teu povo; mas amarás o teu próximo como a ti mesmo. Eu sou o Senhor."
        ))
        // 3 - Números
        list += chapterVerses(3, 6, listOf(
            24 to "O Senhor te abençoe e te guarde;",
            25 to "O Senhor faça resplandecer o seu rosto sobre ti, e tenha misericórdia de ti;",
            26 to "O Senhor sobre ti levante o seu rosto e te dê a paz."
        ))
        // 4 - Deuteronômio
        list += chapterVerses(4, 6, listOf(
            4 to "Ouve, Israel, o Senhor nosso Deus é o único Senhor.",
            5 to "Amarás, pois, o Senhor teu Deus de todo o teu coração, e de toda a tua alma, e de todas as tuas forças.",
            6 to "E estas palavras, que hoje te ordeno, estarão no teu coração."
        ))
        // 5 - Josué
        list += chapterVerses(5, 1, listOf(
            8 to "Não se aparte da tua boca o livro desta lei; antes medita nele dia e noite, para que tenhas cuidado de fazer conforme a tudo quanto nele está escrito.",
            9 to "Não to mandei eu? Esforça-te, e tem bom ânimo; não temas, nem te espantes; porque o Senhor teu Deus é contigo, por onde quer que andares."
        ))
        // 6 - Juízes
        list += chapterVerses(6, 6, listOf(
            12 to "Então o anjo do Senhor lhe apareceu, e lhe disse: O Senhor é contigo, homem valoroso.",
            14 to "Então o Senhor olhou para ele, e disse: Vai nesta tua força, e livrarás a Israel das mãos dos midianitas; porventura não te enviei eu?"
        ))
        // 7 - Rute
        list += chapterVerses(7, 1, listOf(
            16 to "Disse, porém, Rute: Não me instes para que te abandone, e deixe de seguir-te; porque aonde quer que tu fores irei eu, e onde quer que pousares, ali pousarei eu; o teu povo é o meu povo, o teu Deus é o meu Deus."
        ))
        // 8 - 1 Samuel
        list += chapterVerses(8, 16, listOf(
            7 to "Porém o Senhor disse a Samuel: Não atentes para a sua aparência, nem para a grandeza da sua estatura, porque o tenho rejeitado; porque o Senhor não vê como vê o homem, pois o homem vê o que está diante dos olhos, porém o Senhor olha para o coração."
        ))
        // 9 - 2 Samuel
        list += chapterVerses(9, 22, listOf(
            2 to "O Senhor é o meu rochedo, e o meu lugar forte, e o meu libertador.",
            3 to "Deus é o meu rochedo, nele confiarei; o meu escudo, e a força da minha salvação, o meu alto retiro, e o meu refúgio."
        ))
        // 10 - 1 Reis
        list += chapterVerses(10, 3, listOf(
            9 to "A teu servo, pois, dá um coração entendido para julgar a teu povo, para que prudentemente discirna entre o bem e o mal."
        ))
        // 11 - 2 Reis
        list += chapterVerses(11, 6, listOf(
            16 to "E ele disse: Não temas; porque mais são os que estão conosco do que os que estão com eles.",
            17 to "E orou Eliseu, e disse: Senhor, peço-te que lhe abras os olhos, para que veja. E o Senhor abriu os olhos do moço, e viu; e eis que o monte estava cheio de cavalos e carros de fogo, em redor de Eliseu."
        ))
        // 12 - 1 Crônicas
        list += chapterVerses(12, 16, listOf(
            11 to "Buscai ao Senhor e a sua força; buscai a sua face continuamente.",
            34 to "Louvai ao Senhor, porque ele é bom; porque a sua benignidade dura para sempre."
        ))
        // 13 - 2 Crônicas
        list += chapterVerses(13, 7, listOf(
            14 to "E se o meu povo, que se chama pelo meu nome, se humilhar, e orar, e buscar a minha face e se converter dos seus maus caminhos, então eu ouvirei dos céus, e perdoarei os seus pecados, e sararei a sua terra."
        ))
        // 14 - Esdras
        list += chapterVerses(14, 7, listOf(
            10 to "Porque Esdras tinha preparado o seu coração para buscar a lei do Senhor e para cumpri-la e para ensinar em Israel os seus estatutos e os seus juízos."
        ))
        // 15 - Neemias
        list += chapterVerses(15, 8, listOf(
            10 to "Não vos entristeçais; porque a alegria do Senhor é a vossa força."
        ))
        // 16 - Ester
        list += chapterVerses(16, 4, listOf(
            14 to "E quem sabe se para tal tempo como este chegaste a este reino?"
        ))
        // 17 - Jó
        list += chapterVerses(17, 19, listOf(
            25 to "Porque eu sei que o meu Redentor vive, e que por fim se levantará sobre a terra."
        ))
        list += chapterVerses(17, 42, listOf(
            2 to "Bem sei eu que tudo podes, e que nenhum dos teus propósitos pode ser impedido.",
            5 to "Com o ouvir dos meus ouvidos ouvi, mas agora te veem os meus olhos."
        ))
        // 18 - Salmos 1, 23, 82, 91, 121, 139
        list += chapterVerses(18, 1, listOf(
            1 to "Bem-aventurado o homem que não anda segundo o conselho dos ímpios, nem se detém no caminho dos pecadores, nem se assenta na roda dos escarnecedores.",
            2 to "Antes tem o seu prazer na lei do Senhor, e na sua lei medita de dia e de noite.",
            3 to "Pois será como a árvore plantada junto a ribeiros de águas, a qual dá o seu fruto no seu tempo; as suas folhas não cairão, e tudo quanto fizer prosperará.",
            6 to "Porque o Senhor conhece o caminho dos justos; porém o caminho dos ímpios perecerá."
        ))
        list += chapterVerses(18, 23, listOf(
            1 to "O Senhor é o meu pastor, nada me faltará.",
            2 to "Deitar-me faz em verdes pastos, guia-me mansamente a águas tranquilas.",
            3 to "Refrigera a minha alma; guia-me pelas veredas da justiça, por amor do seu nome.",
            4 to "Ainda que eu andasse pelo vale da sombra da morte, não temeria mal algum, porque tu estás comigo; a tua vara e o teu cajado me consolam.",
            5 to "Preparas uma mesa perante mim na presença dos meus inimigos, unges a minha cabeça com óleo, o meu cálice transborda.",
            6 to "Certamente que a bondade e a misericórdia me seguirão todos os dias da minha vida; e habitarei na casa do Senhor por longos dias."
        ))
        list += chapterVerses(18, 82, listOf(
            1 to "Deus está na congregação dos poderosos; julga no meio dos deuses.",
            6 to "Eu disse: Vós sois deuses, e todos vós filhos do Altíssimo."
        ))
        list += chapterVerses(18, 91, listOf(
            1 to "Aquele que habita no esconderijo do Altíssimo, à sombra do Onipotente descansará.",
            2 to "Direi do Senhor: Ele é o meu Deus, o meu refúgio, a minha fortaleza, e nele confiarei.",
            4 to "Ele te cobrirá com as suas penas, e debaixo das suas asas te confiarás; a sua verdade será o teu escudo e broquel.",
            7 to "Mil cairão ao teu lado, e dez mil à tua direita, mas não chegará a ti.",
            11 to "Porque aos seus anjos dará ordem a teu respeito, para te guardarem em todos os teus caminhos."
        ))
        list += chapterVerses(18, 121, listOf(
            1 to "Levantarei os meus olhos para os montes, de onde vem o meu socorro.",
            2 to "O meu socorro vem do Senhor que fez o céu e a terra.",
            3 to "Não deixará vacilar o teu pé; aquele que te guarda não tosquenejará.",
            7 to "O Senhor te guardará de todo o mal; guardará a tua alma.",
            8 to "O Senhor guardará a tua entrada e a tua saída, desde agora e para sempre."
        ))
        list += chapterVerses(18, 139, listOf(
            1 to "Senhor, tu me sondaste, e me conheces.",
            7 to "Para onde me irei do teu espírito, ou para onde fugirei da tua face?",
            14 to "Eu te louvarei, porque de um modo assombroso, e tão maravilhoso fui feito; maravilhosas são as tuas obras, e a minha alma o sabe muito bem.",
            23 to "Sonda-me, ó Deus, e conhece o meu coração; prova-me, e conhece os meus pensamentos."
        ))
        // 19 - Provérbios
        list += chapterVerses(19, 3, listOf(
            5 to "Confia no Senhor de todo o teu coração, e não te estribes no teu próprio entendimento.",
            6 to "Reconhece-o em todos os teus caminhos, e ele endireitará as tuas veredas.",
            13 to "Bem-aventurado o homem que acha sabedoria, e o homem que adquire conhecimento.",
            15 to "Mais preciosa é do que os rubis, e tudo o que mais podes desejar não se pode comparar a ela."
        ))
        list += chapterVerses(19, 4, listOf(
            23 to "Sobre tudo o que se deve guardar, guarda o teu coração, porque dele procedem as fontes da vida."
        ))
        // 20 - Eclesiastes
        list += chapterVerses(20, 3, listOf(
            1 to "Tudo tem o seu tempo determinado, e há tempo para todo o propósito debaixo do céu.",
            11 to "Tudo fez formoso em seu tempo; também pôs o mundo no coração do homem, sem que este possa descobrir a obra que Deus fez desde o princípio até ao fim."
        ))
        // 21 - Cânticos
        list += chapterVerses(21, 8, listOf(
            6 to "Põe-me como selo sobre o teu coração, como selo sobre o teu braço, porque o amor é forte como a morte.",
            7 to "As muitas águas não podem apagar este amor, nem os rios afogá-lo."
        ))
        // 22 - Isaías
        list += chapterVerses(22, 40, listOf(
            28 to "Não sabes, não ouviste que o eterno Deus, o Senhor, o Criador dos fins da terra, nem se cansa nem se fatiga? É inescrutável o seu entendimento.",
            29 to "Dá força ao cansado, e multiplica as forças ao que não tem nenhum vigor.",
            31 to "Mas os que esperam no Senhor renovarão as forças, subirão com asas como águias; correrão, e não se cansarão; caminharão, e não se fatigarão."
        ))
        list += chapterVerses(22, 41, listOf(
            10 to "Não temas, porque eu sou contigo; não te assombres, porque eu sou teu Deus; eu te fortaleço, e te ajudo, e te sustento com a destra da minha justiça."
        ))
        list += chapterVerses(22, 53, listOf(
            4 to "Verdadeiramente ele tomou sobre si as nossas enfermidades, e as nossas dores levou sobre si.",
            5 to "Mas ele foi ferido por causa das nossas transgressões, e moído por causa das nossas iniquidades; o castigo que nos traz a paz estava sobre ele, e pelas suas pisaduras fomos sarados."
        ))
        // 23 - Jeremias
        list += chapterVerses(23, 29, listOf(
            11 to "Porque eu bem sei os pensamentos que tenho a vosso respeito, diz o Senhor; pensamentos de paz, e não de mal, para vos dar o fim que esperais.",
            13 to "E buscar-me-eis, e me achareis, quando me buscardes com todo o vosso coração."
        ))
        // 24 - Lamentações
        list += chapterVerses(24, 3, listOf(
            22 to "As misericórdias do Senhor são a causa de não sermos consumidos, porque as suas misericórdias não têm fim;",
            23 to "Novas são cada manhã; grande é a tua fidelidade."
        ))
        // 25 - Ezequiel
        list += chapterVerses(25, 36, listOf(
            26 to "E dar-vos-ei um coração novo, e porei dentro de vós um espírito novo; e tirarei da vossa carne o coração de pedra, e vos darei um coração de carne."
        ))
        // 26 - Daniel
        list += chapterVerses(26, 2, listOf(
            20 to "Seja bendito o nome de Deus de eternidade a eternidade, porque dele são a sabedoria e a força;",
            22 to "Ele revela o profundo e o escondido; conhece o que está em trevas, e com ele mora a luz."
        ))
        // 27 - Oséias
        list += chapterVerses(27, 6, listOf(
            3 to "Então conheçamos, e prossigamos em conhecer ao Senhor; a sua saída, como a alva, é certa; e ele a nós virá como a chuva, como chuva serôdia que rega a terra.",
            6 to "Porque eu quero a misericórdia, e não o sacrifício; e o conhecimento de Deus, mais do que os holocaustos."
        ))
        // 28 - Joel
        list += chapterVerses(28, 2, listOf(
            28 to "E há de ser que, depois derramarei o meu Espírito sobre toda a carne, e vossos filhos e vossas filhas profetizarão, os vossos velhos terão sonhos, os vossos jovens terão visões."
        ))
        // 29 - Amós
        list += chapterVerses(29, 5, listOf(
            24 to "Corra, porém, o juízo como as águas, e a justiça como o ribeiro impetuoso."
        ))
        // 30 - Obadias
        list += chapterVerses(30, 1, listOf(
            15 to "Porque o dia do Senhor está perto, sobre todos os gentios; como tu fizeste, assim se fará contigo; a tua recompensa voltará sobre a tua cabeça."
        ))
        // 31 - Jonas
        list += chapterVerses(31, 2, listOf(
            2 to "Na minha angústia clamei ao Senhor, e ele me respondeu; do ventre do inferno gritei, e tu ouviste a minha voz.",
            9 to "Ao Senhor pertence a salvação."
        ))
        // 32 - Miquéias
        list += chapterVerses(32, 6, listOf(
            8 to "Ele te declarou, ó homem, o que é bom; e que é o que o Senhor pede de ti, senão que pratiques a justiça, e ames a benignidade, e andes humildemente com o teu Deus?"
        ))
        // 33 - Naum
        list += chapterVerses(33, 1, listOf(
            7 to "O Senhor é bom, ele serve de fortaleza no dia da angústia, e conhece os que confiam nele."
        ))
        // 34 - Habacuque
        list += chapterVerses(34, 3, listOf(
            17 to "Porque ainda que a figueira não floresça, nem haja fruto na vide; ainda que decepcione o produto da oliveira, e os campos não produzam mantimento,",
            18 to "Todavia eu me alegrarei no Senhor; exultarei no Deus da minha salvação."
        ))
        // 35 - Sofonias
        list += chapterVerses(35, 3, listOf(
            17 to "O Senhor teu Deus, o poderoso, está no meio de ti, ele salvará; ele se deleitará em ti com alegria; calar-se-á por seu amor, regozijar-se-á em ti com júbilo."
        ))
        // 36 - Ageu
        list += chapterVerses(36, 2, listOf(
            9 to "A glória desta última casa será maior do que a da primeira, diz o Senhor dos Exércitos, e neste lugar darei a paz, diz o Senhor dos Exércitos."
        ))
        // 37 - Zacarias
        list += chapterVerses(37, 4, listOf(
            6 to "Não por força nem por violência, mas sim pelo meu Espírito, diz o Senhor dos Exércitos."
        ))
        // 38 - Malaquias
        list += chapterVerses(38, 4, listOf(
            2 to "Mas para vós, os que temeis o meu nome, nascerá o sol da justiça, e cura trará nas suas asas."
        ))

        // Novo Testamento (39..65)
        // 39 - Mateus 5, 6, 11
        list += chapterVerses(39, 5, listOf(
            3 to "Bem-aventurados os pobres de espírito, porque deles é o reino dos céus;",
            4 to "Bem-aventurados os que choram, porque eles serão consolados;",
            5 to "Bem-aventurados os mansos, porque eles herdarão a terra;",
            6 to "Bem-aventurados os que têm fome e sede de justiça, porque eles serão fartos;",
            7 to "Bem-aventurados os misericordiosos, porque eles alcançarão misericórdia;",
            8 to "Bem-aventurados os limpos de coração, porque eles verão a Deus;",
            9 to "Bem-aventurados os pacificadores, porque eles serão chamados filhos de Deus;",
            14 to "Vós sois a luz do mundo; não se pode esconder uma cidade edificada sobre um monte;",
            16 to "Assim resplandeça a vossa luz diante dos homens, para que vejam as vossas boas obras e glorifiquem a vosso Pai, que está nos céus."
        ))
        list += chapterVerses(39, 6, listOf(
            9 to "Portanto, vós orareis assim: Pai nosso, que estás nos céus, santificado seja o teu nome;",
            10 to "Venha o teu reino, seja feita a tua vontade, assim na terra como no céu;",
            11 to "O pão nosso de cada dia nos dá hoje;",
            12 to "E perdoa-nos as nossas dívidas, assim como nós perdoamos aos nossos devedores;",
            13 to "E não nos induzas à tentação; mas livra-nos do mal; porque teu é o reino, e o poder, e a glória, para sempre. Amém.",
            33 to "Mas, buscai primeiro o reino de Deus, e a sua justiça, e todas estas coisas vos serão acrescentadas.",
            34 to "Não vos inquieteis, pois, pelo dia de amanhã, porque o dia de amanhã cuidará de si mesmo. Basta a cada dia o seu mal."
        ))
        list += chapterVerses(39, 11, listOf(
            28 to "Vinde a mim, todos os que estais cansados e oprimidos, e eu vos aliviarei.",
            29 to "Tomai sobre vós o meu jugo, e aprendei de mim, que sou manso e humilde de coração; e encontrareis descanso para as vossas almas.",
            30 to "Porque o meu jugo é suave e o meu fardo é leve."
        ))
        // 40 - Marcos
        list += chapterVerses(40, 11, listOf(
            24 to "Por isso vos digo que todas as coisas que pedirdes, orando, crede receber, e tê-las-eis."
        ))
        list += chapterVerses(40, 12, listOf(
            30 to "Amarás, pois, ao Senhor teu Deus de todo o teu coração, e de toda a tua alma, e de todo o teu entendimento, e de todas as tuas forças; este é o primeiro mandamento.",
            31 to "E o segundo, semelhante a este, é: Amarás o teu próximo como a ti mesmo. Não há outro mandamento maior do que estes."
        ))
        // 41 - Lucas
        list += chapterVerses(41, 1, listOf(
            37 to "Porque para Deus nada é impossível."
        ))
        list += chapterVerses(41, 6, listOf(
            31 to "E como vós quereis que os homens vos façam, da mesma maneira lhes fazei vós, também.",
            36 to "Sede, pois, misericordiosos, como também vosso Pai é misericordioso."
        ))
        // 42 - João 1, 3, 14
        list += chapterVerses(42, 1, listOf(
            1 to "No princípio era o Verbo, e o Verbo estava com Deus, e o Verbo era Deus.",
            2 to "Ele estava no princípio com Deus.",
            3 to "Todas as coisas foram feitas por ele, e sem ele nada do que foi feito se fez.",
            4 to "Nele estava a vida, e a vida era a luz dos homens.",
            5 to "E a luz resplandece nas trevas, e as trevas não a compreenderam.",
            12 to "Mas, a todos quantos o receberam, deu-lhes o poder de serem feitos filhos de Deus, aos que creem no seu nome;",
            14 to "E o Verbo se fez carne, e habitou entre nós, e vimos a sua glória, como a glória do unigênito do Pai, cheio de graça e de verdade."
        ))
        list += chapterVerses(42, 3, listOf(
            16 to "Porque Deus amou o mundo de tal maneira que deu o seu Filho unigênito, para que todo aquele que nele crê não pereça, mas tenha a vida eterna.",
            17 to "Porque Deus enviou o seu Filho ao mundo, não para que condenasse o mundo, mas para que o mundo fosse salvo por ele."
        ))
        list += chapterVerses(42, 14, listOf(
            1 to "Não se turbe o vosso coração; credes em Deus, crede também em mim.",
            6 to "Disse-lhe Jesus: Eu sou o caminho, e a verdade e a vida; ninguém vem ao Pai, senão por mim.",
            27 to "Deixo-vos a paz, a minha paz vos dou; não vo-la dou como o mundo a dá. Não se turbe o vosso coração, nem se atemorize."
        ))
        // 43 - Atos
        list += chapterVerses(43, 1, listOf(
            8 to "Mas recebereis a virtude do Espírito Santo, que há de vir sobre vós; e ser-me-eis testemunhas, tanto em Jerusalém como em toda a Judeia e Samaria, e até aos confins da terra."
        ))
        // 44 - Romanos 8
        list += chapterVerses(44, 8, listOf(
            1 to "Portanto, agora nenhuma condenação há para os que estão em Cristo Jesus, que não andam segundo a carne, mas segundo o Espírito.",
            28 to "E sabemos que todas as coisas contribuem juntamente para o bem daqueles que amam a Deus, daqueles que são chamados segundo o seu propósito.",
            31 to "Que diremos, pois, a estas coisas? Se Deus é por nós, quem será contra nós?",
            37 to "Mas em todas estas coisas somos mais do que vencedores, por aquele que nos amou.",
            38 to "Porque estou certo de que, nem a morte, nem a vida, nem os anjos, nem os principados, nem as potestades, nem o presente, nem o porvir,",
            39 to "Nem a altura, nem a profundidade, nem alguma outra criatura nos poderá separar do amor de Deus, que está em Cristo Jesus nosso Senhor."
        ))
        // 45 - 1 Coríntios 13
        list += chapterVerses(45, 13, listOf(
            1 to "Ainda que eu falasse as línguas dos homens e dos anjos, e não tivesse amor, seria como o metal que soa ou como o sino que tine.",
            4 to "O amor é sofredor, é benigno; o amor não é invejoso; o amor não trata com leviandade, não se ensoberbece.",
            5 to "Não se porta com indecência, não busca os seus interesses, não se irrita, não suspeita mal;",
            6 to "Não folga com a injustiça, mas folga com a verdade;",
            7 to "Tudo sofre, tudo crê, tudo espera, tudo suporta.",
            8 to "O amor nunca falha; mas havendo profecias, serão aniquiladas; havendo línguas, cessarão; havendo ciência, desaparecerá;",
            13 to "Agora, pois, permanecem a fé, a esperança e o amor, estes três, mas o maior destes é o amor."
        ))
        // 46 - 2 Coríntios
        list += chapterVerses(46, 5, listOf(
            7 to "Porque andamos por fé, e não por vista.",
            17 to "Assim que, se alguém está em Cristo, nova criatura é; as coisas velhas já passaram; eis que tudo se fez novo."
        ))
        // 47 - Gálatas
        list += chapterVerses(47, 5, listOf(
            22 to "Mas o fruto do Espírito é: amor, gozo, paz, longanimidade, benignidade, bondade, fé, mansidão, temperança.",
            23 to "Contra estas coisas não há lei."
        ))
        // 48 - Efésios
        list += chapterVerses(48, 2, listOf(
            8 to "Porque pela graça sois salvos, por meio da fé; e isto não vem de vós, é dom de Deus."
        ))
        list += chapterVerses(48, 6, listOf(
            10 to "No demais, irmãos meus, fortalecei-vos no Senhor e na força do seu poder.",
            11 to "Revesti-vos de toda a armadura de Deus, para que possais estar firmes contra as astutas ciladas do diabo.",
            12 to "Porque não temos que lutar contra a carne e o sangue, mas, sim, contra os principados, contra as potestades, contra os príncipes das trevas deste século, contra as hostes espirituais da maldade, nos lugares celestiais."
        ))
        // 49 - Filipenses
        list += chapterVerses(49, 4, listOf(
            6 to "Não estejais inquietos por coisa alguma; antes as vossas petições sejam em tudo conhecidas diante de Deus pela oração e súplica, com ação de graças.",
            7 to "E a paz de Deus, que excede todo o entendimento, guardará os vossos corações e os vossos sentimentos em Cristo Jesus.",
            8 to "Quanto ao mais, irmãos, tudo o que é verdadeiro, tudo o que é honesto, tudo o que é justo, tudo o que é puro, tudo o que é amável, tudo o que é de boa fama, se há alguma virtude, e se há algum louvor, nisso pensai.",
            13 to "Posso todas as coisas em Cristo que me fortalece."
        ))
        // 50 - Colossenses
        list += chapterVerses(50, 3, listOf(
            14 to "E, sobre tudo isto, revesti-vos de amor, que é o vínculo da perfeição.",
            15 to "E a paz de Deus, para a qual também fostes chamados em um corpo, domine em vossos corações; e sede agradecidos.",
            23 to "E tudo quanto fizerdes, fazei-o de todo o coração, como ao Senhor, e não aos homens."
        ))
        // 51 - 1 Tessalonicenses
        list += chapterVerses(51, 5, listOf(
            16 to "Regozijai-vos sempre.",
            17 to "Orai sem cessar.",
            18 to "Em tudo dai graças, porque esta é a vontade de Deus em Cristo Jesus para convosco."
        ))
        // 52 - 2 Tessalonicenses
        list += chapterVerses(52, 3, listOf(
            3 to "Mas fiel é o Senhor, que vos confirmará, e guardará do maligno."
        ))
        // 53 - 1 Timóteo
        list += chapterVerses(53, 4, listOf(
            12 to "Ninguém despreze a tua mocidade; mas sê o exemplo dos fiéis, na palavra, no trato, no amor, no espírito, na fé, na pureza."
        ))
        // 54 - 2 Timóteo
        list += chapterVerses(54, 1, listOf(
            7 to "Porque Deus não nos deu o espírito de temor, mas de fortaleza, e de amor, e de moderação."
        ))
        list += chapterVerses(54, 3, listOf(
            16 to "Toda a Escritura é divinamente inspirada, e proveitosa para ensinar, para redarguir, para corrigir, para instruir em justiça."
        ))
        // 55 - Tito
        list += chapterVerses(55, 2, listOf(
            11 to "Porque a graça de Deus se há manifestado, trazendo salvação a todos os homens."
        ))
        // 56 - Filemom
        list += chapterVerses(56, 1, listOf(
            7 to "Tivemos grande gozo e consolação do teu amor, porque por ti, ó irmão, as entranhas dos santos foram recreadas."
        ))
        // 57 - Hebreus
        list += chapterVerses(57, 11, listOf(
            1 to "Ora, a fé é o firme fundamento das coisas que se esperam, e a prova das coisas que se não veem.",
            3 to "Pela fé entendemos que os mundos pela palavra de Deus foram criados; de maneira que aquilo que se vê não foi feito do que é aparente."
        ))
        list += chapterVerses(57, 12, listOf(
            2 to "Olhando para Jesus, autor e consumador da fé."
        ))
        // 58 - Tiago
        list += chapterVerses(58, 1, listOf(
            5 to "E, se algum de vós tem falta de sabedoria, peça-a a Deus, que a todos dá liberalmente, e o não lança em rosto, e ser-lhe-á dada.",
            17 to "Toda a boa dádiva e todo o dom perfeito vem do alto, descendo do Pai das luzes, em quem não há mudança nem sombra de variação."
        ))
        // 59 - 1 Pedro
        list += chapterVerses(59, 5, listOf(
            7 to "Lançando sobre ele toda a vossa ansiedade, porque ele tem cuidado de vós."
        ))
        // 60 - 2 Pedro
        list += chapterVerses(60, 3, listOf(
            9 to "O Senhor não retarda a sua promessa, ainda que alguns a têm por tardia; mas é longânimo para conosco, não querendo que alguns se percam, senão que todos venham a arrepender-se."
        ))
        // 61 - 1 João
        list += chapterVerses(61, 4, listOf(
            7 to "Amados, amemo-nos uns aos outros; porque o amor é de Deus; e qualquer que ama é nascido de Deus e conhece a Deus.",
            8 to "Aquele que não ama não conhece a Deus; porque Deus é amor.",
            18 to "No amor não há temor, antes o perfeito amor lança fora o temor."
        ))
        // 62 - 2 João
        list += chapterVerses(62, 1, listOf(
            6 to "E o amor é este: que andemos segundo os seus mandamentos."
        ))
        // 63 - 3 João
        list += chapterVerses(63, 1, listOf(
            2 to "Amado, desejo que te vá bem em todas as coisas, e que tenhas saúde, assim como bem vai a tua alma."
        ))
        // 64 - Judas (cita Enoque!)
        list += chapterVerses(64, 1, listOf(
            6 to "E aos anjos que não guardaram o seu principado, mas deixaram a sua própria habitação, reservou na escuridão e em prisões eternas até ao juízo daquele grande dia;",
            14 to "E destes profetizou também Enoque, o sétimo depois de Adão, dizendo: Eis que é vindo o Senhor com milhares de seus santos;",
            15 to "Para fazer juízo contra todos e condenar dentre eles todos os ímpios, por todas as suas obras de impiedade."
        ))
        // 65 - Apocalipse 1, 9 (Abadom!), 21
        list += chapterVerses(65, 1, listOf(
            8 to "Eu sou o Alfa e o Ômega, o princípio e o fim, diz o Senhor, que é, e que era, e que há de vir, o Todo-Poderoso."
        ))
        list += chapterVerses(65, 9, listOf(
            11 to "E tinham sobre si rei, o anjo do abismo; em hebreu era o seu nome Abadom, e em grego Apoliom."
        ))
        list += chapterVerses(65, 21, listOf(
            1 to "E vi um novo céu, e uma nova terra. Porque já o primeiro céu e a primeira terra passaram, e o mar já não existe.",
            4 to "E Deus limpará de seus olhos toda a lágrima; e não haverá mais morte, nem pranto, nem clamor, nem dor; porque já as primeiras coisas são passadas.",
            5 to "E o que estava assentado sobre o trono disse: Eis que faço novas todas as coisas."
        ))

        return list
    }
}
