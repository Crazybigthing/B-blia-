package com.example.data.studies

data class MysterySection(
    val heading: String,
    val body: String
)

data class BiblicalMysteryArticle(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: String, // "Seres & Origens", "Etimologia & Coincidências", "Códigos & Números", "Textos & Segredos"
    val primaryRefs: String,
    val readTimeMinutes: Int,
    val hookQuote: String,
    val sections: List<MysterySection>,
    val keyTakeaway: String
)

data class HiddenNameEntry(
    val name: String,
    val originalScript: String,
    val meaning: String,
    val surpriseFact: String,
    val reference: String
)

object BiblicalMysteriesData {

    val articles: List<BiblicalMysteryArticle> = listOf(
        BiblicalMysteryArticle(
            id = "nephilins_genesis_6",
            title = "A Origem dos Nephilins e os 'Filhos de Deus'",
            subtitle = "Cruzamento entre seres celestiais, humanos e a corrupção de 'toda a carne' em Gênesis 6",
            category = "Seres & Origens",
            primaryRefs = "Gênesis 6:1-12 · Números 13:33 · Judas 1:6 · 1 Enoque 6–15",
            readTimeMinutes = 5,
            hookQuote = "Havia naqueles dias gigantes (Nephilim) na terra; e também depois, quando os filhos de Deus entraram às filhas dos homens...",
            sections = listOf(
                MysterySection(
                    "Quem eram os 'Filhos de Deus' (Benei HaElohim)?",
                    "No hebraico original de Gênesis 6:2, a expressão usada é 'Benei HaElohim' — exatamente a mesma usada em Jó 1:6, Jó 2:1 e Jó 38:7 para descrever seres angelicais presentes na corte celestial antes mesmo da criação da terra. Tanto a Septuaginta antiga (séc. III a.C.), quanto o historiador judeu Flávio Josefo, os Manuscritos do Mar Morto e os apóstolos Pedro (2 Pedro 2:4) e Judas (Judas 1:6) entenderam esse episódio como uma transgressão de anjos que 'deixaram sua própria habitação'."
                ),
                MysterySection(
                    "O Cruzamento com Humanos e a Corrupção de Animais ('Toda a Carne')",
                    "Gênesis 6:12 afirma algo muitas vezes lido rápido demais: 'toda a carne havia corrompido o seu caminho sobre a terra'. A literatura judaica antiga que circulava na época de Jesus — especialmente 1 Enoque 7:5 e o Livro dos Jubileus 7:24 — relata que os anjos Vigilantes não apenas geraram híbridos gigantes (os Nephilim) com mulheres humanas, mas também corromperam a ordem criada misturando espécies animais (aves, feras, répteis e peixes). É essa visão antiga que explica por que o Dilúvio precisou atingir não apenas os humanos, mas toda a biosfera terrestre corrompida."
                ),
                MysterySection(
                    "As Outras Duas Teorias Teológicas",
                    "Para transparência completa nos estudos bíblicos, existem outras duas interpretações debatidas entre teólogos:\n• Linhagem de Sete vs. Caim: popularizada a partir do século IV (Agostinho), sugere que 'filhos de Deus' seriam descendentes piedosos de Sete casando-se com descendentes de Caim — porém encontra dificuldade em explicar por que isso geraria gigantes sobrenaturais.\n• Reis tiranos antigos: sugere governantes humanos que se proclamavam 'filhos dos deuses' e tomavam haréns à força."
                ),
                MysterySection(
                    "Por que havia gigantes 'também depois' do Dilúvio?",
                    "Gênesis 6:4 traz uma frase intrigante: 'Havia gigantes naqueles dias, E TAMBÉM DEPOIS'. De fato, séculos após Noé, Números 13:33 menciona os filhos de Anaque descendentes dos Nephilim, e Deuteronômio 3:11 cita o rei Ogue de Basã, último dos Refains, cuja cama de ferro media cerca de 4 metros de comprimento! Estudiosos debatem se houve uma segunda incursão, se traços genéticos sobreviveram pelas noras de Noé, ou se 'Nephilim' passou a designar clãs de guerreiros de estatura extraordinária."
                )
            ),
            keyTakeaway = "O termo hebraico 'Nephilim' vem da raiz 'naphal' (cair) — podendo significar 'os caídos' ou 'os que fazem outros cair' — e conecta Gênesis 6 diretamente a Judas 1:6, 2 Pedro 2:4 e 1 Enoque."
        ),
        BiblicalMysteryArticle(
            id = "abaddon_shiva_destruidor",
            title = "Abadom, Apoliom e Shiva: O Arquétipo d'O Destruidor'",
            subtitle = "Coincidências linguísticas, mitologia comparada e o anjo do abismo em Apocalipse 9:11",
            category = "Etimologia & Coincidências",
            primaryRefs = "Apocalipse 9:11 · Jó 26:6 · Provérbios 15:11",
            readTimeMinutes = 4,
            hookQuote = "E tinham sobre si rei, o anjo do abismo; em hebreu era o seu nome Abadom, e em grego Apoliom.",
            sections = listOf(
                MysterySection(
                    "O Duplo Nome em Apocalipse 9:11",
                    "João raramente traduz nomes próprios no Apocalipse, mas faz questão de dar dois nomes ao rei do abismo: 'Abaddon' (do hebraico 'avad', destruir/perecer — significando Destruição ou Lugar de Ruína) e 'Apollyon' (do grego 'apollymi' — literalmente 'O Destruidor'). No Antigo Testamento (Jó 26:6, Salmos 88:11), Abadom aparece como uma região profunda ligada ao Sheol; no Apocalipse, é personificado como uma entidade soberana sobre o abismo."
                ),
                MysterySection(
                    "O Paralelo com Shiva no Hinduísmo",
                    "Na tradição hindu (Trimurti), Brahma é o Criador, Vishnu o Preservador e Shiva (também chamado Rudra nos Vedas antigos) carrega o título clássico de 'O Destruidor' — aquele que dissolve o cosmos e destrói a ilusão para permitir renovação. Curiosamente, o título 'O Destruidor' atribuído a Shiva ecoa exatamente a tradução literal de Apollyon/Abaddon! Embora hebraico/grego e sânscrito não compartilhem o mesmo nome próprio aqui, historiadores das religiões apontam o impressionante arquétipo universal de uma força cósmica ligada à destruição e ao abismo."
                ),
                MysterySection(
                    "A Mensagem Oculta para os Leitores Gregos (Apolo e Domiciano)",
                    "Para os cristãos do século I na Ásia Menor, o som de 'Apollyon' tinha uma carga política e religiosa explosiva: soava quase idêntico a 'Apolo', o deus grego das pragas e do sol cujo símbolo em moedas e templos incluía o gafanhoto (justamente a praga descrita em Apocalipse 9!) — e o próprio imperador perseguidor Domiciano gostava de se apresentar como a encarnação de Apolo. João fez um trocadilho profético afiado!"
                )
            ),
            keyTakeaway = "Abadom/Apoliom ('O Destruidor') revela tanto um paralelo arquetípico fascinante com o título de Shiva quanto uma crítica histórica direta ao culto imperial de Apolo no século I."
        ),
        BiblicalMysteryArticle(
            id = "codigo_genesis_5",
            title = "A Frase Profética Oculta na Genealogia de Gênesis 5",
            subtitle = "O que acontece quando traduzimos em sequência os 10 nomes de Adão até Noé no hebraico",
            category = "Códigos & Números",
            primaryRefs = "Gênesis 5:1-32",
            readTimeMinutes = 4,
            hookQuote = "Muitos pulam as listas de genealogias — sem notar que os dez primeiros nomes da Bíblia formam uma sentença surpreendente.",
            sections = listOf(
                MysterySection(
                    "Os 10 Nomes Traduzidos Palavra por Palavra",
                    "Na cultura hebraica antiga, nomes carregavam significados literais profundos. Veja a lista exata de Gênesis 5 na ordem bíblica:\n\n" +
                        "1. Adão (Adam) = Homem\n" +
                        "2. Sete (Shet) = Designado / Colocado\n" +
                        "3. Enos (Enosh) = Mortal / Frágil\n" +
                        "4. Cainã (Qenan) = Tristeza / Lamento\n" +
                        "5. Maalalel (Mahalalel) = O Deus Bendito\n" +
                        "6. Jarede (Yered) = Descerá\n" +
                        "7. Enoque (Hanokh) = Ensinando / Consagrado\n" +
                        "8. Matusalém (Metushelah) = Sua morte trará\n" +
                        "9. Lameque (Lemekh) = Ao desesperado / aflito\n" +
                        "10. Noé (Noach) = Descanso / Consolo"
                ),
                MysterySection(
                    "A Frase Formada em Sequência",
                    "Lendo os significados em ordem contínua: 'Ao homem [é] designada tristeza mortal; [mas] o Deus Bendito descerá ensinando [que] Sua morte trará aos aflitos descanso.'\n\n" +
                        "Mesmo que filólogos observem que alguns nomes admitem raízes hebraicas alternativas (por exemplo, Cainã pode significar 'ferreiro/posse' e Lameque tem etimologia debatida), a convergência dessa sequência em Gênesis 5 continua sendo uma das coincidências mais fascinantes do estudo bíblico."
                ),
                MysterySection(
                    "O Relógio Profético de Matusalém",
                    "Outro detalhe pouco ensinado: some as idades dos patriarcas em Gênesis 5! Enoque profetizou o juízo e deu ao filho o nome Matusalém ('quando ele morrer, virá'). Se você somar os anos até o Dilúvio (187 + 182 + 600 = 969 anos), descobre que o Dilúvio começou EXATAMENTE no ano em que Matusalém morreu — aos 969 anos, a vida mais longa da história como símbolo da longanimidade divina!"
                )
            ),
            keyTakeaway = "A longevidade recorde de Matusalém (969 anos) coincide matematicamente com o ano exato do Dilúvio — a paciência de Deus segurando o juízo até o último dia."
        ),
        BiblicalMysteryArticle(
            id = "conselho_divino_elohim",
            title = "O Conselho Divino: Por Que o Salmo 82 Fala de 'Deuses'?",
            subtitle = "Entendendo 'Elohim' e o texto original dos Manuscritos do Mar Morto em Deuteronômio 32:8",
            category = "Seres & Origens",
            primaryRefs = "Salmos 82:1-8 · Deuteronômio 32:8 · 1 Reis 22:19-22",
            readTimeMinutes = 5,
            hookQuote = "Deus (Elohim) está na congregação dos poderosos; julga no meio dos deuses (elohim).",
            sections = listOf(
                MysterySection(
                    "Elohim Não Significa Apenas 'Deus Supremo'",
                    "Na Bíblia hebraica, 'elohim' funciona menos como nome próprio e mais como categoria de 'morador do mundo espiritual'. O mesmo termo designa Yahweh (o Criador único e incomparável), seres angelicais da corte celestial (Salmo 82:1), os deuses das nações pagãs e até o espírito de Samuel em 1 Samuel 28:13. O monoteísmo bíblico nunca negou a existência de seres espirituais inferiores — ele afirma que NENHUM deles se compara ao Criador Yahweh."
                ),
                MysterySection(
                    "A Descoberta em Qumran sobre Deuteronômio 32:8",
                    "Em muitas Bíblias tradicionais (baseadas no texto massorético medieval), Deuteronômio 32:8 diz que Deus dividiu as nações conforme o número dos 'filhos de Israel'. Porém, os Manuscritos do Mar Morto (1.000 anos mais antigos!) e a Septuaginta trazem a leitura original: 'conforme o número dos FILHOS DE DEUS (seres celestiais)'. Segundo estudiosos como Michael Heiser, isso explica os 'príncipes espirituais' sobre a Pérsia e a Grécia em Daniel 10 e os 'principados e potestades' citados por Paulo em Efésios 6:12!"
                )
            ),
            keyTakeaway = "Salmo 82 retrata Yahweh julgando seres espirituais corruptos que governaram as nações injustamente — dando um pano de fundo surpreendente à batalha espiritual de Daniel 10 e Efésios 6."
        ),
        BiblicalMysteryArticle(
            id = "anjos_reais_ezequiel",
            title = "Como São os Anjos Reais na Bíblia? (Esqueça os Bebês Alados)",
            subtitle = "Querubins de quatro rostos, Serafins de fogo e Ofanim — as rodas cheias de olhos",
            category = "Seres & Origens",
            primaryRefs = "Ezequiel 1:4-21 · Ezequiel 10 · Isaías 6:1-6 · Apocalipse 4:6-8",
            readTimeMinutes = 4,
            hookQuote = "E os seus aros eram tão altos que metiam medo; e os aros das quatro rodas estavam cheios de olhos ao redor.",
            sections = listOf(
                MysterySection(
                    "Por Que Sempre Dizem 'Não Temas!'?",
                    "A arte renascentista popularizou anjinhos gorduchos inspirados em cupidos greco-romanos, mas a Bíblia nunca descreve anjos assim. Enquanto mensageiros comuns (mal'akh) frequentemente apareciam como homens comuns ou resplandecentes, os guardiões do trono divino tinham aparência tão arrebatadora que profetas caíam desmaiados."
                ),
                MysterySection(
                    "As Três Ordens Mais Impressionantes",
                    "• Querubins (Ezequiel 1 e 10): guardiões do Éden e da Arca, possuem quatro asas, pés como de bezerro polido em bronze e quatro rostos simultâneos (homem, leão, boi e águia).\n" +
                        "• Serafins (Isaías 6): literalmente 'os ardentes' (raiz hebraica ligada a fogo/serpente flamejante), possuem seis asas — duas cobrem o rosto, duas os pés e com duas voam.\n" +
                        "• Ofanim / Tronos (Ezequiel 1:15-18): rodas flamejantes entrelaçadas uma dentro da outra, cobertas inteiramente de olhos brilhantes que acompanham o trono móvel de Deus."
                )
            ),
            keyTakeaway = "A iconografia bíblica dos querubins reflete símbolos reais do Antigo Oriente Próximo (os guardiões alados de tronos), expressando onisciência, força, velocidade e santidade."
        ),
        BiblicalMysteryArticle(
            id = "yhwh_respiracao",
            title = "O Nome Sagrado YHWH e o Mistério da Respiração",
            subtitle = "Por que o nome de Deus não tem consoantes rígidas no hebraico original",
            category = "Etimologia & Coincidências",
            primaryRefs = "Êxodo 3:14-15 · Salmos 150:6 · Gênesis 2:7",
            readTimeMinutes = 3,
            hookQuote = "Tudo quanto tem fôlego (neshamah) louve ao Senhor!",
            sections = listOf(
                MysterySection(
                    "Quatro Letras Que São Quase Puro Ar",
                    "O nome pessoal de Deus revelado a Moisés consiste em quatro letras hebraicas — Yod (י), He (ה), Vav (ו), He (ה) — chamado Tetragrama (YHWH). Na antiguidade, o hebraico era escrito apenas com consoantes. Curiosamente, essas quatro letras específicas também atuam como 'matres lectionis' (letras suaves/aspiradas) pronunciadas sem fechar os lábios nem encostar a língua no céu da boca."
                ),
                MysterySection(
                    "O Sopro Que Sustenta Cada Vida",
                    "Mestres judeus e contemplativos cristãos notam uma poesia extraordinária nisso: o som suave 'Yah-weh' lembra exatamente o som natural de inspirar e expirar ar. Desde o primeiro choro ao nascer até o último suspiro da vida, todo ser humano 'pronuncia' o sopro do Criador que soprou fôlego de vida em Adão (Gênesis 2:7)."
                )
            ),
            keyTakeaway = "Por respeito extremo ao 3º Mandamento, os escribas pararam de vocalizar YHWH em voz alta, lendo 'Adonai' (Senhor) em seu lugar — da fusão das consoantes de YHWH com as vogais de Adonai surgiu na Idade Média a forma 'Jeová'."
        ),
        BiblicalMysteryArticle(
            id = "leviata_beemote",
            title = "Leviatã e Beemote: Criaturas Pré-Históricas ou Caos Cósmico?",
            subtitle = "Os dois colossos misteriosos que Deus apresenta a Jó nos capítulos 40 e 41",
            category = "Seres & Origens",
            primaryRefs = "Jó 40:15-24 · Jó 41:1-34 · Salmos 74:14 · Isaías 27:1",
            readTimeMinutes = 4,
            hookQuote = "Da sua boca saem tochas; faíscas de fogo saltam dela. Na terra não há coisa que se lhe possa comparar.",
            sections = listOf(
                MysterySection(
                    "Duas Bestas Que Nenhum Animal Atual Encaixa Perfeitamente",
                    "Enquanto alguns comentários associam Beemote ao hipopótamo e Leviatã ao crocodilo, o texto poético de Jó 40–41 vai muito além: Beemote move uma cauda 'como um cedro' (algo bem diferente da pequena cauda de um hipopótamo), e Leviatã expele chamas, possui escamas impenetráveis e, em Salmos 74:14, é descrito com 'cabeças' no plural!"
                ),
                MysterySection(
                    "O Paralelo Arqueológico de Ugarite (Lotan)",
                    "Nas escavações de Ugarite (Síria, 1929), arqueólogos encontraram tabletes de barro de 1400 a.C. mencionando 'Lotan, a serpente tortuosa de sete cabeças' — usando quase as mesmas palavras exatas de Isaías 27:1 ('Leviatã, serpente veloz, serpente tortuosa'). A Bíblia usa a imagem conhecida do monstro do caos marinho para proclamar que apenas Yahweh domina absolutamente o abismo."
                )
            ),
            keyTakeaway = "Seja lido como memória de grandes répteis antigos ou como símbolo poético do caos derrotado por Deus, Leviatã representa tudo o que o ser humano não pode domar — mas que diante do Criador é apenas uma criatura."
        ),
        BiblicalMysteryArticle(
            id = "enigma_666_616",
            title = "Por Que 666 — E Por Que Um Manuscrito Antigo Traz 616?",
            subtitle = "A arte esquecida da Gematria hebraica e o Papiro P115 de Oxirrinco",
            category = "Códigos & Números",
            primaryRefs = "Apocalipse 13:18",
            readTimeMinutes = 4,
            hookQuote = "Aqui há sabedoria. Aquele que tem entendimento, calcule o número da besta; porque é número de homem...",
            sections = listOf(
                MysterySection(
                    "Como Funcionava a Gematria no Século I",
                    "Tanto no hebraico quanto no grego antigo, não existiam algarismos arábicos (1, 2, 3) — cada letra do alfabeto valia um número! Quando João pede para 'calcular o número de um homem', ele convida os leitores da época a somar os valores das letras de um nome."
                ),
                MysterySection(
                    "A Prova Incrível da Variante 616",
                    "Em 1999, novas imagens de alta resolução do antiquíssimo Papiro P115 (séc. III) confirmaram que alguns manuscritos mais antigos do Apocalipse traziam o número 616 em vez de 666 (fato já notado por Ireneu em 180 d.C.). Por quê?\n\n" +
                        "• 'Neron Kaisar' (do grego para o hebraico: נרון קסר) soma exatamente 50+200+6+50 + 100+60+200 = 666!\n" +
                        "• Já 'Nero Kaisar' (forma latina sem o 'n' final, que vale 50) soma 666 − 50 = EXATAMENTE 616!\n\n" +
                        "Isso mostra que copistas ocidentais adaptaram o número ao trocar a grafia grega pela latina de Nero César, o arquétipo do império tirânico perseguidor."
                )
            ),
            keyTakeaway = "Além do código histórico de Nero/616, o triplo 6 carrega profundo simbolismo teológico: 7 é a plenitude divina, e 666 representa o poder humano tentando incessantemente imitar Deus, mas sempre ficando aquém."
        ),
        BiblicalMysteryArticle(
            id = "livros_perdidos_na_biblia",
            title = "Os Livros Perdidos Citados Dentro da Própria Bíblia",
            subtitle = "Mais de 15 obras mencionadas pelos próprios escritores bíblicos que nunca chegaram até nós",
            category = "Textos & Segredos",
            primaryRefs = "Números 21:14 · Josué 10:13 · 1 Crônicas 29:29 · Colossenses 4:16",
            readTimeMinutes = 4,
            hookQuote = "E, quando esta epístola tiver sido lida entre vós, fazei que também o seja na igreja dos laodicenses, e a que veio de Laodiceia lede-a vós também.",
            sections = listOf(
                MysterySection(
                    "Fontes Antigas Citadas no Antigo Testamento",
                    "Os autores bíblicos eram historiadores cuidadosos que citavam arquivos da época hoje desaparecidos:\n" +
                        "• Livro das Guerras do Senhor (Números 21:14)\n" +
                        "• Livro de Jasar / O Justo (Josué 10:13; 2 Samuel 1:18)\n" +
                        "• Livro dos Atos de Salomão (1 Reis 11:41)\n" +
                        "• Crônicas de Samuel, Natã e Gade (1 Crônicas 29:29)\n" +
                        "• Profecia de Aías e Visões de Ido (2 Crônicas 9:29)"
                ),
                MysterySection(
                    "Cartas Perdidas do Próprio Apóstolo Paulo",
                    "O Novo Testamento também revela cartas que Paulo escreveu mas não foram preservadas: uma carta anterior a 1 Coríntios (1 Coríntios 5:9), uma 'carta severa escrita com muitas lágrimas' entre 1 e 2 Coríntios (2 Coríntios 2:4), e a misteriosa Carta aos Laodicenses (Colossenses 4:16)."
                )
            ),
            keyTakeaway = "Nem tudo o que um profeta ou apóstolo escreveu foi destinado ao cânon universal permanente — mas essas citações provam o rico universo literário que cercava o texto bíblico."
        ),
        BiblicalMysteryArticle(
            id = "melquisedeque_misterio",
            title = "Melquisedeque: O Sacerdote Sem Genealogia",
            subtitle = "O enigmático Rei de Salém em Gênesis 14 e o manuscrito 11QMelch do Mar Morto",
            category = "Textos & Segredos",
            primaryRefs = "Gênesis 14:18-20 · Salmos 110:4 · Hebreus 7:1-4",
            readTimeMinutes = 4,
            hookQuote = "Sem pai, sem mãe, sem genealogia, não tendo princípio de dias nem fim de vida, mas sendo feito semelhante ao Filho de Deus...",
            sections = listOf(
                MysterySection(
                    "Um Sacerdote do Deus Altíssimo Antes de Israel Existir",
                    "Em Gênesis 14, séculos antes de Moisés, de Arão ou da tribo de Levi, Abraão volta de uma batalha e encontra Melquisedeque ('Rei de Justiça'), rei de Salém (antiga Jerusalém — 'Paz'), que já era sacerdote do 'Deus Altíssimo' (El Elyon) e lhe oferece pão e vinho — elementos que antecipam a Santa Ceia!"
                ),
                MysterySection(
                    "O Manuscrito 11Q13 (11QMelch) de Qumran",
                    "Nos Manuscritos do Mar Morto, foi descoberto um texto espantoso chamado 11QMelquisedeque, onde Melquisedeque é retratado como uma figura celestial libertadora que proclama o Jubileu final e executa juízo contra Belial. Isso mostra por que o autor de Hebreus 7 usou Melquisedeque para explicar o sacerdócio eterno de Jesus Cristo."
                )
            ),
            keyTakeaway = "Melquisedeque revela que o conhecimento de Deus nunca esteve restrito a um único rito humano e funciona como o elo profético que une realeza e sacerdócio em Cristo."
        ),
        BiblicalMysteryArticle(
            id = "padrao_sete_genesis",
            title = "A Matemática Oculta de Gênesis 1:1 e os Quiasmos Bíblicos",
            subtitle = "A arquitetura simétrica escondida no texto hebraico original",
            category = "Códigos & Números",
            primaryRefs = "Gênesis 1:1 · Gênesis 6–9 · Mateus 1:17",
            readTimeMinutes = 3,
            hookQuote = "Bereshit bara Elohim et hashamayim ve'et ha'aretz — 7 palavras, 28 letras (4 × 7).",
            sections = listOf(
                MysterySection(
                    "O Padrão do Sete no Primeiro Versículo da Bíblia",
                    "No hebraico original, Gênesis 1:1 tem exatamente 7 palavras e 28 letras (7 × 4). As três palavras-chave de sujeito e objeto (Deus, céus, terra) têm juntas 14 letras (7 × 2), e as outras quatro palavras também têm exatamente 14 letras (7 × 2). A estrutura literária reflete o próprio ritmo de 7 dias da Criação."
                ),
                MysterySection(
                    "Quiasmos: Espelhos Literários Que Passam Despercebidos",
                    "Os autores antigos não usavam negrito ou subtítulos para destacar o ponto central de uma história — usavam o quiasmo (estrutura A-B-C-X-C'-B'-A'), colocando a frase mais importante bem no meio! Na narrativa do Dilúvio (Gênesis 6–9), cada evento da subida das águas tem um espelho exato na descida, e o centro exato de toda a narrativa é Gênesis 8:1: 'E lembrou-se Deus de Noé.'"
                )
            ),
            keyTakeaway = "A Bíblia foi construída com refinamento poético e estrutural impressionante — descobrir quiasmos revela imediatamente qual é o coração da mensagem de cada capítulo."
        ),
        BiblicalMysteryArticle(
            id = "pecado_de_cam_genesis_9",
            title = "O Que Realmente Aconteceu na Tenda de Noé? (Gênesis 9)",
            subtitle = "O idioma hebraico 'descobrir a nudez' e por que Canaã foi amaldiçoado em vez de Cam",
            category = "Textos & Segredos",
            primaryRefs = "Gênesis 9:20-27 · Levítico 18:7-8",
            readTimeMinutes = 4,
            hookQuote = "E acordando Noé do seu vinho, soube o que seu filho menor lhe havia feito.",
            sections = listOf(
                MysterySection(
                    "Uma Expressão Idiomática Que Muita Gente Lê Literalmente",
                    "À primeira vista, parece desproporcional que Cam apenas 'visse' seu pai embriagado e que a consequência recaísse sobre seu filho Canaã. Porém, ao comparar o hebraico de Gênesis 9:22 com Levítico 18:7-8 e 20:11, descobrimos que 'descobrir/ver a nudez do pai' é um eufemismo jurídico hebraico para uma grave violação sexual envolvendo a esposa do pai (a mãe) ou uma tentativa de usurpar o direito patriarcal da família — como Absalão tentou fazer com Davi séculos depois."
                ),
                MysterySection(
                    "Por Que a Maldição Recaiu Sobre Canaã?",
                    "Muitos comentaristas observam que, se houve uma transgressão contra a esposa de Noé, Canaã poderia ser fruto ou herdeiro espiritual daquela violação, e além disso o texto explica aos antigos israelitas as práticas morais corrompidas dos povos cananeus descritos em Levítico 18. Importante historicamente: o texto NUNCA justifica racismo ou escravidão africana — Canaã habitava o Oriente Médio (Palestina/Líbano), não a África subsaariana!"
                )
            ),
            keyTakeaway = "Ler expressões idiomáticas hebraicas à luz da própria Torá desfaz interpretações distorcidas que causaram tragédias históricas."
        )
    )

    val hiddenNamesDictionary: List<HiddenNameEntry> = listOf(
        HiddenNameEntry("Abadom / Apoliom", "אֲבַדּוֹן / Ἀπολλύων", "Destruição / O Destruidor", "Conecta-se arquetipicamente ao título de Shiva ('O Destruidor') e faz jogo de palavras com Apolo.", "Apocalipse 9:11"),
        HiddenNameEntry("Matusalém", "מְתוּשֶׁלַח", "Sua morte enviará / Quando morrer, virá", "Viveu 969 anos e faleceu exatamente no ano em que o Dilúvio começou.", "Gênesis 5:27"),
        HiddenNameEntry("Melquisedeque", "מַלְכִּי־צֶדֶק", "Meu Rei é Justiça", "Rei-sacerdote de Salém antes da existência do povo de Israel.", "Gênesis 14:18"),
        HiddenNameEntry("Nephilim", "נְפִילִים", "Os Caídos / Os que derrubam", "Traduzido por 'gigantes' na Septuaginta (gigantes = nascidos da terra).", "Gênesis 6:4"),
        HiddenNameEntry("Azazel", "עֲזָאזֵל", "Bode emissário / Aquele que se afasta", "Aparece em Levítico 16 no Dia da Expiação e como líder dos anjos rebeldes em 1 Enoque.", "Levítico 16:8"),
        HiddenNameEntry("Babel", "בָּבֶל", "Confusão (hebraico) vs. Porta de Deus (acádio Bab-ili)", "Os babilônios a chamavam de 'Porta dos Deuses', mas Gênesis ironiza usando o som hebraico 'balal' (confundir).", "Gênesis 11:9"),
        HiddenNameEntry("Belém (Beit Lechem)", "בֵּית לֶחֶם", "Casa do Pão", "O lugar onde nasceu Jesus, que depois declarou: 'Eu sou o Pão da Vida'.", "Miquéias 5:2"),
        HiddenNameEntry("Yeshua (Jesus)", "יֵשׁוּעַ", "Yahweh Salva", "Forma aramaica/hebraica idêntica ao nome de Josué (Yehoshua).", "Mateus 1:21"),
        HiddenNameEntry("Gólgota", "גֻּלְגֹּלֶת", "Caveira / Crânio", "Tradição judaica antiga ligava o local simbolicamente à colina onde Davi levou a cabeça de Golias.", "João 19:17"),
        HiddenNameEntry("Enoque (Hanokh)", "חֲנוֹךְ", "Iniciado / Dedicado / Instrutor", "Sétimo patriarca depois de Adão, número da plenitude; viveu exatamente 365 anos (dias de um ano solar).", "Gênesis 5:23"),
        HiddenNameEntry("Israel", "יִשְׂרָאֵל", "Luta com Deus / Deus Prevalece", "Recebido por Jacó após uma noite inteira de luta no vau de Jaboque.", "Gênesis 32:28"),
        HiddenNameEntry("Emanuel", "עִמָּנוּאֵל", "Deus Conosco", "Une 'Immanu' (conosco) + 'El' (Deus).", "Isaías 7:14"),
        HiddenNameEntry("Miguel", "מִיכָאֵל", "Quem é como Deus?", "O nome do arcanjo não é uma afirmação, mas uma pergunta retórica de adoração!", "Daniel 10:13"),
        HiddenNameEntry("Gabriel", "גַּבְרִיאֵל", "Força de Deus / Herói de Deus", "O mensageiro das grandes revelações a Daniel, Zacarias e Maria.", "Lucas 1:19"),
        HiddenNameEntry("Baraque", "בָּרָק", "Relâmpago", "Comandante ao lado de Débora cujo nome significa 'raio/relâmpago'.", "Juízes 4:6"),
        HiddenNameEntry("Débora", "דְּבוֹרָה", "Abelha", "Profetisa e juíza cuja sabedoria produzia doçura e liderança firme.", "Juízes 4:4")
    )
}
