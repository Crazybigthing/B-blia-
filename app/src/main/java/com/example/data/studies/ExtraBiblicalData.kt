package com.example.data.studies

data class ExtraBiblicalChapter(
    val number: Int,
    val title: String,
    val content: String
)

data class ExtraBiblicalBook(
    val id: String,
    val title: String,
    val originalTitle: String,
    val category: String,
    val era: String,
    val canonicalStatus: String,
    val biblicalConnections: List<String>,
    val summary: String,
    val whyOutsideMainCanon: String,
    val chapters: List<ExtraBiblicalChapter>
)

object ExtraBiblicalData {
    val books: List<ExtraBiblicalBook> = listOf(
        ExtraBiblicalBook(
            id = "1_enoque",
            title = "1 Enoque (O Livro de Enoque)",
            originalTitle = "Sefer Hanokh / Maṣḥafa Hēnok",
            category = "Pseudoepígrafo Apocalíptico",
            era = "Séculos III a I a.C.",
            canonicalStatus = "Canônico na Igreja Ortodoxa Etíope Tewahedo; extrabíblico nas tradições Católica, Ortodoxa Grega e Protestante.",
            biblicalConnections = listOf(
                "Judas 1:14-15 cita diretamente 1 Enoque 1:9 ('Eis que é vindo o Senhor com milhares de seus santos').",
                "2 Pedro 2:4 e Judas 1:6 ecoam a prisão dos anjos rebeldes no Tártaro descrita em 1 Enoque 10.",
                "Gênesis 6:1-4 relata de forma breve os 'filhos de Deus' e os gigantes (Nephilim), tema expandido em 1 Enoque 6–16."
            ),
            summary = "Uma das obras mais influentes do judaísmo do Segundo Templo. Atribuída ao patriarca Enoque (sétimo depois de Adão), explora a queda dos Vigilantes (anjos), a origem dos Nephilim, visões do Filho do Homem, astronomia antiga e o juízo final.",
            whyOutsideMainCanon = "Embora amplamente lido em Qumran (onde foram achados fragmentos em aramaico) e conhecido pelos autores do Novo Testamento e Pais da Igreja como Tertuliano, o texto foi deixado de fora do cânon rabínico do século II e posteriormente das listas ocidentais por sua autoria pseudepigráfica tardia e caráter apocalíptico especulativo.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "Capítulo 1 — A Bênção e a Profecia de Enoque",
                    "Palavras de bênção de Enoque, com as quais abençoou os eleitos e justos que viverão no dia da tribulação, quando todos os ímpios e perversos forem removidos.\n\n" +
                        "Enoque, homem justo cujos olhos foram abertos por Deus, contemplou a visão do Santo nos céus, que os anjos lhe mostraram: 'Deles tudo ouvi e compreendi o que vi — não para esta geração, mas para uma geração distante que há de vir.'\n\n" +
                        "O Santo Grande sairá da sua morada; o Deus eterno pisará sobre a terra, sobre o Monte Sinai, e aparecerá no poder de sua força desde o mais alto céu. E eis que Ele vem com dez mil de seus santos para executar juízo sobre todos, e destruir todos os ímpios, e convencer toda a carne acerca de todas as obras de impiedade que cometeram."
                ),
                ExtraBiblicalChapter(
                    6,
                    "Capítulo 6 — A Descida dos Vigilantes no Monte Hermom",
                    "Aconteceu que, quando os filhos dos homens se multiplicaram naqueles dias, nasceram-lhes filhas belas e formosas. E os anjos, filhos do céu, viram-nas e desejaram-nas, e disseram uns aos outros: 'Vinde, escolhamos para nós mulheres dentre os filhos dos homens e geremos filhos.'\n\n" +
                        "E Semjaza, que era o seu líder, disse-lhes: 'Temo que não queirais realmente praticar este ato, e eu sozinho pagarei a pena de um grande pecado.' Todos lhe responderam: 'Juremos todos um juramento e liguemo-nos por mútuas maldições para não abandonar este plano.'\n\n" +
                        "Eles eram duzentos ao todo, e desceram nos dias de Jarede sobre o cume do Monte Hermom — e chamaram aquele monte de Hermom porque sobre ele juraram e se ligaram por maldições mútuas."
                ),
                ExtraBiblicalChapter(
                    7,
                    "Capítulo 7–8 — Os Gigantes (Nephilim) e os Conhecimentos Proibidos",
                    "Cada um escolheu para si uma esposa e começaram a se unir a elas, ensinando-lhes encantamentos, raízes e cortes de plantas. Elas conceberam e deram à luz grandes gigantes, cuja estatura devorava todas as aquisições dos homens.\n\n" +
                        "Quando os homens já não podiam sustentá-los, os gigantes voltaram-se contra eles e começaram a pecar contra aves, feras, répteis e peixes, corrompendo toda a carne sobre a terra. E a própria terra ergueu clamor contra os iníquos.\n\n" +
                        "Azazel ensinou os homens a fabricar espadas, facas, escudos e couraças, revelou-lhes os metais da terra e a arte de trabalhá-los, braceletes, ornamentos e o embelezamento dos olhos com antimônio. E levantou-se grande impiedade, e os homens extraviaram-se em todos os seus caminhos."
                ),
                ExtraBiblicalChapter(
                    10,
                    "Capítulo 10 — O Juízo dos Arcanjos e a Esperança de Noé",
                    "Então o Altíssimo, o Grande e Santo, falou e enviou Uriel ao filho de Lameque (Noé), dizendo: 'Vai a Noé e dize-lhe em meu nome: Esconde-te! Revela-lhe o fim que se aproxima, pois toda a terra será destruída por um dilúvio; ensina-o para que escape e sua descendência seja preservada por todas as gerações.'\n\n" +
                        "E o Senhor disse a Rafael: 'Amarra Azazel de mãos e pés e lança-o na escuridão; abre o deserto de Dudael e lança-o ali até o grande dia do juízo.' E disse a Gabriel: 'Procede contra os filhos dos Vigilantes.' E a Miguel ordenou purificar a terra de toda opressão, para que a planta da justiça e da verdade florescesse novamente."
                ),
                ExtraBiblicalChapter(
                    46,
                    "Capítulo 46 — O Ancião de Dias e o Filho do Homem",
                    "Ali vi Aquele que tinha uma cabeça de dias, e sua cabeça era branca como a lã; e com Ele estava outro ser cujo semblante tinha a aparência de um homem, e seu rosto era cheio de graça, como o de um dos santos anjos.\n\n" +
                        "Perguntei ao anjo que caminhava comigo quem era aquele Filho do Homem, de onde vinha e por que acompanhava o Ancião de Dias. Ele respondeu: 'Este é o Filho do Homem que possui a justiça, com quem habita a justiça, e que revela todos os tesouros do que está oculto, porque o Senhor dos Espíritos o escolheu.'"
                )
            )
        ),
        ExtraBiblicalBook(
            id = "jubileus",
            title = "Livro dos Jubileus (Pequeno Gênesis)",
            originalTitle = "Sefer ha-Yovelim",
            category = "Pseudoepígrafo Histórico",
            era = "Século II a.C.",
            canonicalStatus = "Canônico na Igreja Ortodoxa Etíope; encontrado em 15 cópias nos Manuscritos do Mar Morto.",
            biblicalConnections = listOf(
                "Reconta Gênesis 1 até Êxodo 12 dividindo toda a história em jubileus de 49 anos (7 semanas de anos).",
                "Fornece os nomes tradicionais das esposas dos patriarcas e detalha a origem dos espíritos impuros após o Dilúvio."
            ),
            summary = "Apresentado como uma revelação dada a Moisés no Monte Sinai pelo Anjo da Presença, o Livro dos Jubileus reinterpreta toda a história patriarcal sob um calendário solar sagrado de 364 dias.",
            whyOutsideMainCanon = "Apesar de muito reverenciado pelos essênios de Qumran, divergia do calendário lunar adotado em Jerusalém e acrescentava detalhes legendários inexistentes na Torá tradicional.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "Prólogo no Monte Sinai",
                    "Esta é a história da divisão dos dias da lei e do testemunho, segundo as semanas de anos e os jubileus, como o Senhor falou a Moisés no Monte Sinai quando subiu para receber as tábuas de pedra.\n\n" +
                        "E o Senhor ordenou ao Anjo da Presença: 'Escreve para Moisés desde o princípio da criação até o tempo em que meu santuário for edificado no meio deles para todo o sempre.'"
                ),
                ExtraBiblicalChapter(
                    5,
                    "Os Anjos da Criação e a Corrupção da Terra",
                    "Quando os filhos dos homens começaram a multiplicar-se, os anjos de Deus viram suas filhas e tomaram esposas dentre todas as que escolheram. A iniquidade aumentou sobre a terra e toda carne corrompeu seu caminho — homens, gado, feras, aves e tudo que anda sobre o solo — devorando uns aos outros.\n\n" +
                        "Diante do Senhor agradou somente Noé, porque seu coração era reto em todos os seus caminhos. Deus decretou um novo começo para toda a criação."
                ),
                ExtraBiblicalChapter(
                    10,
                    "A Oração de Noé e Mastema",
                    "Na terceira semana deste jubileu, os espíritos impuros começaram a desviar os netos de Noé. Noé orou diante do Senhor pedindo que os espíritos malignos fossem amarrados no lugar de condenação para não dominarem os justos.\n\n" +
                        "O Senhor ordenou prender nove décimos deles, permitindo que apenas uma décima parte atuasse sob permissão limitada para provar a fidelidade humana, e enviou anjos para ensinar a Noé os remédios das ervas da terra."
                )
            )
        ),
        ExtraBiblicalBook(
            id = "jasar",
            title = "Livro de Jasar (O Livro do Justo)",
            originalTitle = "Sefer ha-Yashar",
            category = "Livro Citado na Bíblia",
            era = "Tradição Antiga (texto preservado em recensão medieval)",
            canonicalStatus = "Mencionado nominalmente no Antigo Testamento; o original antigo perdeu-se historicamente.",
            biblicalConnections = listOf(
                "Josué 10:13 — 'Não está isto escrito no livro do Justo (Jasar)?'",
                "2 Samuel 1:18 — Davi ordena ensinar o cântico do arco 'escrito no livro de Jasar'."
            ),
            summary = "O Livro de Jasar original era provavelmente uma coletânea poética heroica de Israel antigo. Mais tarde, obras judaicas tradicionais recompilaram narrativas midráshicas sob este título cobrindo de Adão até os Juízes.",
            whyOutsideMainCanon = "O rolo original mencionado em Josué e 2 Samuel nunca foi encontrado; as edições modernas de 'Jasar' são compilações literárias posteriores úteis para estudo cultural, mas não originais da época de Josué.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "O Cântico do Sol em Gibeom (Eco de Josué 10)",
                    "Naquele dia em que o Senhor entregou os amorreus diante dos filhos de Israel, Josué ergueu a voz à vista de todo o povo e clamou: 'Sol, detém-te em Gibeom, e tu, lua, no vale de Aijalom.'\n\n" +
                        "E o sol se deteve no meio dos céus e não se apressou a pôr-se quase um dia inteiro, enquanto a nação se defendia de seus inimigos — relato registrado nos antigos anais poéticos do Livro do Justo."
                ),
                ExtraBiblicalChapter(
                    2,
                    "A Elegia do Arco de Davi (Eco de 2 Samuel 1)",
                    "Davi entoou esta lamentação sobre Saul e Jônatas, ordenando que fosse ensinada aos filhos de Judá conforme estava no Livro do Justo: 'A tua glória, ó Israel, foi ferida nos teus altos! Como caíram os valentes!'\n\n" +
                        "'Mais leves eram do que as águias, mais fortes do que os leões. Angustiado estou por ti, meu irmão Jônatas; maravilhoso era o teu amor para comigo.'"
                )
            )
        ),
        ExtraBiblicalBook(
            id = "didaque",
            title = "Didaquê (Ensino dos Doze Apóstolos)",
            originalTitle = "Didachē tōn Dōdeka Apostolōn",
            category = "Pais Apostólicos (Século I)",
            era = "c. 70–100 d.C.",
            canonicalStatus = "Altamente reverenciada na Igreja Primitiva (citada por Atanásio para catequese); não incluída no cânon final do NT.",
            biblicalConnections = listOf(
                "Reflete diretamente o Sermão do Monte (Mateus 5–7) e a Oração do Pai Nosso.",
                "Mostra como as primeiras comunidades cristãs celebravam o batismo e a Ceia logo após os apóstolos."
            ),
            summary = "Redescoberta em Constantinopla em 1873, a Didaquê é o manual cristão mais antigo fora do Novo Testamento, funcionando como um retrato vivo da espiritualidade do primeiro século.",
            whyOutsideMainCanon = "Embora ortodoxa e antiquíssima, foi composta como manual comunitário anônimo (catecismo litúrgico), não tendo autoria apostólica direta confirmada.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "Capítulo 1 — Os Dois Caminhos",
                    "Há dois caminhos: um da vida e um da morte, e grande é a diferença entre ambos.\n\n" +
                        "O caminho da vida é este: primeiro, amarás a Deus que te criou; segundo, amarás o teu próximo como a ti mesmo. E tudo o que não queres que te façam, também tu não faças a outro.\n\n" +
                        "Abençoai os que vos amaldiçoam, orai pelos vossos inimigos e jejuai pelos que vos perseguem. Dá a todo o que te pede e não peças de volta, pois o Pai quer que de seus próprios dons se dê a todos."
                ),
                ExtraBiblicalChapter(
                    7,
                    "Capítulo 7–9 — Sobre o Batismo e a Ação de Graças",
                    "Quanto ao batismo, batizai assim: tendo ensinado tudo isso, batizai em nome do Pai, e do Filho, e do Espírito Santo, em água corrente. Se não tiveres água corrente, batiza em outra água; e se não puderes em água fria, faze-o em água morna.\n\n" +
                        "Quanto à Eucaristia (Ação de Graças), dai graças assim: 'Como este pão partido estava espalhado sobre as colinas e, recolhido, tornou-se um só, assim seja reunida a tua Igreja dos confins da terra no teu Reino.'"
                )
            )
        ),
        ExtraBiblicalBook(
            id = "evangelho_tome",
            title = "Evangelho de Tomé",
            originalTitle = "Euangelion kata Thōman",
            category = "Manuscritos de Nag Hammadi",
            era = "Século II d.C. (possíveis tradições orais do séc. I)",
            canonicalStatus = "Extrabíblico / Apócrifo; nunca aceito no cânon de nenhuma igreja histórica.",
            biblicalConnections = listOf(
                "Cerca de metade dos seus 114 ditos possui paralelos próximos nos Evangelhos de Mateus, Marcos e Lucas.",
                "Diferente dos Evangelhos canônicos, não narra milagres, crucificação ou ressurreição — consiste apenas em frases de sabedoria (logia)."
            ),
            summary = "Encontrado completo em copta nas areias de Nag Hammadi (Egito) em 1945, reúne 114 provérbios e parábolas atribuídos a Jesus, misturando tradições antigas com forte acento místico e sapiencial.",
            whyOutsideMainCanon = "Contém influências do pensamento gnóstico tardio (desvalorização da matéria e frases enigmáticas estranhas à fé apostólica), tendo sido rejeitado pelos Padres da Igreja desde o século III.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "Ditos Selecionados (Logia 1–5)",
                    "Prólogo: Estas são as palavras secretas que Jesus, o Vivente, pronunciou e que Dídimo Judas Tomé escreveu.\n\n" +
                        "Dito 2: Que aquele que busca não cesse de buscar até encontrar; quando encontrar, ficará perturbado; ao ficar perturbado, maravilhar-se-á, e reinará sobre o todo.\n\n" +
                        "Dito 3: Se aqueles que vos guiam vos disserem: 'Vede, o Reino está no céu', então as aves do céu vos precederão. Antes, o Reino está dentro de vós e está fora de vós. Quando vos conhecerdes a vós mesmos, então sereis conhecidos e sabereis que sois filhos do Pai vivo."
                ),
                ExtraBiblicalChapter(
                    2,
                    "Ditos Selecionados (Logia 20, 77, 113)",
                    "Dito 20: Os discípulos disseram a Jesus: 'Dize-nos a que se assemelha o Reino dos Céus.' Ele respondeu: 'Assemelha-se a um grão de mostarda, menor que todas as sementes; mas quando cai em terra lavrada, produz grande ramo e torna-se abrigo para as aves do céu.'\n\n" +
                        "Dito 77: 'Eu sou a luz que está acima de todos eles. Rachai um pedaço de madeira e ali estou; erguei a pedra e ali me encontrareis.'\n\n" +
                        "Dito 113: O Reino do Pai está estendido sobre a terra, e os homens não o veem."
                )
            )
        ),
        ExtraBiblicalBook(
            id = "sabedoria_salomao",
            title = "Sabedoria de Salomão",
            originalTitle = "Sophia Salomōntos",
            category = "Deuterocanônico / Apócrifo",
            era = "Século I a.C. (Alexandria)",
            canonicalStatus = "Deuterocanônico (aceito na Bíblia Católica e Ortodoxa); considerado apócrifo/edificante na tradição Protestante.",
            biblicalConnections = listOf(
                "Ecoa fortemente o prólogo de João (o Logos/Sabedoria) e Hebreus 1:3 ('resplendor da glória de Deus').",
                "Inspira a imagem da armadura de Deus em Efésios 6 (Sabedoria 5:17-20)."
            ),
            summary = "Escrito originalmente em grego elegante na comunidade judaica de Alexandria, celebra a Sabedoria divina (Sophia) como reflexo da luz eterna de Deus e consola os justos diante do sofrimento.",
            whyOutsideMainCanon = "Por ter sido composto em grego (e não em hebraico), entrou na Septuaginta usada pelos primeiros cristãos, mas não constava na Bíblia Hebraica (Tanakh), gerando a diferença entre os cânones católico e protestante.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "Capítulo 1 — A Sabedoria Não Habita na Malícia",
                    "Amai a justiça, vós que julgais a terra; pensai no Senhor com retidão e buscai-O com simplicidade de coração. Pois Ele se deixa encontrar pelos que não o põem à prova e manifesta-se aos que não desconfiam d'Ele.\n\n" +
                        "Porque a sabedoria não entrará numa alma maligna, nem habitará num corpo sujeito ao pecado. O espírito do Senhor encheu o universo, e Aquele que mantém unidas todas as coisas conhece cada palavra."
                ),
                ExtraBiblicalChapter(
                    3,
                    "Capítulo 3 — As Almas dos Justos na Mão de Deus",
                    "Mas as almas dos justos estão na mão de Deus, e nenhum tormento os tocará. Aos olhos dos insensatos pareciam ter morrido, e sua partida foi considerada uma desgraça; eles, porém, estão em paz.\n\n" +
                        "Como ouro no crisol Ele os provou, e como oferta de holocausto os aceitou. No tempo da sua visita resplandecerão como centelhas que correm pelo caniçal."
                )
            )
        ),
        ExtraBiblicalBook(
            id = "1_macabeus",
            title = "1 Macabeus",
            originalTitle = "Makkabaiōn A",
            category = "Deuterocanônico / Histórico",
            era = "Final do Século II a.C.",
            canonicalStatus = "Deuterocanônico (Católicos e Ortodoxos); fonte histórica fundamental para todos os cristãos sobre o período intertestamentário.",
            biblicalConnections = listOf(
                "Explica diretamente a Festa da Dedicação (Hanukkah) celebrada por Jesus em João 10:22.",
                "Preenche o período histórico entre Malaquias e Mateus, mostrando a resistência contra Antíoco IV Epifânio."
            ),
            summary = "Crônica histórica vibrante sobre a resistência judaica liderada por Matatias e seu filho Judas Macabeu contra a helenização forçada e a profanação do Templo de Jerusalém (167–134 a.C.).",
            whyOutsideMainCanon = "Escrito no período intertestamentário, quando o judaísmo rabínico considerava encerrada a sucessão profética clássica; ainda assim é uma das fontes históricas mais confiáveis da antiguidade.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    4,
                    "Capítulo 4 — A Purificação do Templo e a Origem da Hanukkah",
                    "Então Judas e seus irmãos disseram: 'Eis que nossos inimigos foram derrotados; subamos para purificar e rededicar o santuário.' Quando viram o santuário desolado e o altar profanado, rasgaram suas vestes e lamentaram.\n\n" +
                        "Escolheram sacerdotes irrepreensíveis, purificaram o Lugar Santo, reconstruíram o altar com pedras novas e acenderam as lâmpadas do candelabro. Durante oito dias celebraram a dedicação do altar com cânticos, cítaras e alegria — instituindo a Festa da Dedicação a ser celebrada anualmente."
                )
            )
        ),
        ExtraBiblicalBook(
            id = "pastor_hermas",
            title = "O Pastor de Hermas",
            originalTitle = "Poimēn tou Herma",
            category = "Pais Apostólicos (Século II)",
            era = "c. 110–140 d.C. (Roma)",
            canonicalStatus = "Chegou a constar no famoso Códice Sinaítico (séc. IV) ao lado do NT; depois classificado como leitura devocional patrística.",
            biblicalConnections = listOf(
                "Escrito na igreja de Roma, ecoa a Epístola de Tiago e as visões simbólicas do Apocalipse.",
                "Enfatiza arrependimento, integridade pessoal e a Igreja representada como uma torre construída com pedras vivas."
            ),
            summary = "Composto por 5 Visões, 12 Mandamentos e 10 Parábolas reveladas por um anjo vestido de pastor a Hermas, um ex-escravo cristão em Roma.",
            whyOutsideMainCanon = "O Cânon Muratoriano (c. 170 d.C.) elogiou sua leitura privada, mas observou que foi escrito 'recentemente, em nossos tempos', portanto posterior à geração dos apóstolos.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "Mandamento 1 e 5 — Fé em Deus Único e Paciência",
                    "Antes de tudo, crê que há um só Deus, que criou e organizou todas as coisas, trazendo tudo do nada à existência. Teme-O, domina-te a ti mesmo e viverás para Deus.\n\n" +
                        "Sê paciente e compreensivo; pois onde habita a paciência, ali repousa o Espírito Santo com leveza e claridade. A ira apressada estreita o coração, mas a mansidão abre espaço para a paz."
                )
            )
        ),
        ExtraBiblicalBook(
            id = "apocalipse_pedro",
            title = "Apocalipse de Pedro",
            originalTitle = "Apokalypsis Petrou",
            category = "Apócrifo Apocalíptico Cristão",
            era = "c. 135 d.C.",
            canonicalStatus = "Citado no Cânon Muratoriano como debatido; excluído do cânon definitivo.",
            biblicalConnections = listOf(
                "Expande o discurso escatológico de Jesus no Monte das Oliveiras (Mateus 24).",
                "Influenciou profundamente a iconografia medieval do paraíso e do juízo (incluindo Dante)."
            ),
            summary = "Uma das primeiras obras cristãs a descrever detalhadamente visões do jardim luminoso dos justos e da justiça divina após a morte.",
            whyOutsideMainCanon = "Composto cerca de setenta anos após a morte do apóstolo Pedro, não tinha autenticidade apostólica verificável e apresentava cenas especulativas ausentes dos Evangelhos.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "A Visão do Jardim de Luz",
                    "O Senhor mostrou-nos um lugar vastíssimo fora deste mundo, todo resplandecente de luz; o ar daquele lugar era iluminado pelos raios do sol, e a própria terra florescia com flores que jamais murcham, repleta de aromas suaves e plantas incorruptíveis.\n\n" +
                        "E os habitantes daquele lugar vestiam roupas de anjos resplandecentes, cantando em uma só voz louvores ao Senhor Deus que neles se compraz."
                )
            )
        ),
        ExtraBiblicalBook(
            id = "odes_salomao",
            title = "Odes de Salomão",
            originalTitle = "Odes (Siríaco / Grego)",
            category = "Hinário Cristão Antigo",
            era = "Final do Século I / Início do Século II",
            canonicalStatus = "Extrabíblico; considerado possivelmente o hinário cristão mais antigo já descoberto.",
            biblicalConnections = listOf(
                "Linguagem poética belíssima muito próxima ao Evangelho de João ('Luz', 'Palavra', 'Água Viva', 'Amor').",
                "Mostra como os primeiros cristãos cantavam sua fé antes mesmo da formação completa do cânon."
            ),
            summary = "Coleção de 42 poemas místicos cheios de alegria, esperança e metáforas delicadas sobre o amor de Deus, redescoberta em manuscrito siríaco em 1909.",
            whyOutsideMainCanon = "Era um livro litúrgico de cânticos devocionais, nunca reivindicado como Escritura canônica, mas de altíssimo valor poético e espiritual.",
            chapters = listOf(
                ExtraBiblicalChapter(
                    1,
                    "Ode 1 e Ode 3 — A Coroa Viva do Amor",
                    "O Senhor está sobre a minha cabeça como uma coroa, e jamais estarei sem Ele. Teceram para mim a coroa da verdade, e ela fez florescer os teus ramos em mim.\n\n" +
                        "Amo o Amado, e minha alma O ama; onde está o Seu descanso, ali também estou eu. Pois aquele que se une àquele que é imortal também se tornará imortal, e aquele que se alegra na Vida viverá."
                )
            )
        )
    )
}
