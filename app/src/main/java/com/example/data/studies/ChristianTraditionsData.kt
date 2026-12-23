package com.example.data.studies

data class ChurchTimelineEvent(
    val year: String,
    val title: String,
    val detail: String
)

data class ChristianTradition(
    val id: String,
    val name: String,
    val branch: String, // "Raízes & Antigas", "Reforma Clássica", "Evangélicas Históricas", "Pentecostais & Carismáticas"
    val originYear: String,
    val keyFigures: String,
    val summary: String,
    val coreBeliefs: List<String>,
    val worshipAndPractice: String,
    val bibleEmphasis: String,
    val presenceNote: String
)

object ChristianTraditionsData {

    val timeline: List<ChurchTimelineEvent> = listOf(
        ChurchTimelineEvent("c. 33 d.C.", "Pentecostes & Igreja Primitiva", "Nascimento da Igreja em Jerusalém sob liderança dos apóstolos e expansão pelo Império Romano."),
        ChurchTimelineEvent("325 d.C.", "Concílio de Niceia", "Formulação do Credo Niceno afirmando a fé trinitária e a plena divindade de Jesus Cristo."),
        ChurchTimelineEvent("451 d.C.", "Concílio de Calcedônia", "Separação gradual das Igrejas Ortodoxas Orientais Antigas (Copta, Etíope, Armênia, Siríaca)."),
        ChurchTimelineEvent("1054", "Grande Cisma do Oriente", "Divisão formal entre a Igreja Católica Romana (Ocidente) e a Igreja Ortodoxa Oriental (Oriente)."),
        ChurchTimelineEvent("1517", "Reforma Protestante", "Martinho Lutero publica as 95 Teses em Wittenberg, originando Luteranos, Reformados, Anglicanos e Anabatistas."),
        ChurchTimelineEvent("1609–1738", "Batistas, Quacres e Metodistas", "Ênfase no batismo consciente de crentes, liberdade religiosa, avivamento pessoal e ação social."),
        ChurchTimelineEvent("1863", "Movimento Adventista", "Organização da Igreja Adventista do Sétimo Dia com foco profético, guarda do sábado e saúde."),
        ChurchTimelineEvent("1906–1911", "Pentecostalismo Moderno", "Rua Azusa (EUA), Congregação Cristã no Brasil (1910) e Assembleia de Deus (1911) em Belém do Pará."),
        ChurchTimelineEvent("1950–Hoje", "Segunda/Terceira Onda & Carismáticos", "Expansão global de igrejas pentecostais contemporâneas, renovação carismática católica e comunidades independentes.")
    )

    val traditions: List<ChristianTradition> = listOf(
        ChristianTradition(
            id = "primitiva",
            name = "Igreja Primitiva (Século I)",
            branch = "Raízes & Antigas",
            originYear = "c. 33–100 d.C.",
            keyFigures = "Pedro, Paulo, João, Tiago, Barnabé e os primeiros discípulos",
            summary = "A raiz comum de todas as vertentes cristãs. Reuniam-se nas casas, partiam o pão, oravam juntos e mantinham forte comunhão solidária.",
            coreBeliefs = listOf(
                "Jesus de Nazaré é o Messias ressuscitado e Senhor",
                "Salvação pela graça através da fé e arrependimento",
                "Ação viva do Espírito Santo na comunidade",
                "Amor ao próximo e esperança na volta de Cristo"
            ),
            worshipAndPractice = "Encontros domésticos simples com leitura das cartas apostólicas e do Antigo Testamento, salmos, orações, batismo por imersão e Ceia comunitária.",
            bibleEmphasis = "Usavam o Antigo Testamento (frequentemente na Septuaginta) enquanto os Evangelhos e Epístolas eram escritos e copiados entre as igrejas.",
            presenceNote = "É a referência histórica e espiritual compartilhada por católicos, ortodoxos e protestantes."
        ),
        ChristianTradition(
            id = "catolica",
            name = "Igreja Católica Apostólica Romana",
            branch = "Raízes & Antigas",
            originYear = "Século I (organização contínua em Roma)",
            keyFigures = "Apóstolo Pedro (tradição), Agostinho de Hipona, Tomás de Aquino, Francisco de Assis",
            summary = "A maior denominação cristã do mundo, estruturada em torno da sucessão apostólica, dos sete sacramentos e da unidade sob o Bispo de Roma (o Papa).",
            coreBeliefs = listOf(
                "Autoridade conjunta da Sagrada Escritura, Sagrada Tradição e Magistério",
                "Sete Sacramentos (Batismo, Crisma, Eucaristia, Confissão, Unção, Ordem e Matrimônio)",
                "Presença real de Cristo na Eucaristia (Transubstanciação)",
                "Comunhão dos santos e veneração especial a Maria, Mãe de Jesus"
            ),
            worshipAndPractice = "Missa litúrgica estruturada com leituras bíblicas diárias (lecionário de 3 anos), homilia, ritos simbólicos, cantos tradicionais ou renovação carismática.",
            bibleEmphasis = "Adota o cânon de 73 livros (incluindo os 7 deuterocanônicos como Sabedoria, Eclesiástico e 1–2 Macabeus).",
            presenceNote = "Mais de 1,3 bilhão de fiéis no mundo e profunda influência histórica, cultural e social no Brasil."
        ),
        ChristianTradition(
            id = "ortodoxa_oriental",
            name = "Igreja Ortodoxa Oriental (Bizantina)",
            branch = "Raízes & Antigas",
            originYear = "Século I / Separação formal em 1054",
            keyFigures = "João Crisóstomo, Basílio Magno, Gregório de Nissa, Atanásio",
            summary = "Comunhão de igrejas autocéfalas (Grega, Russa, Antioquina, Sérvia, Romena) que preservam a liturgia bizantina antiga e a teologia da 'theosis' (união transformadora com Deus).",
            coreBeliefs = listOf(
                "Continuidade ininterrupta dos sete primeiros Concílios Ecumênicos",
                "Salvação entendida como cura espiritual e participação na natureza divina (Theosis)",
                "Veneração de ícones sagrados como 'janelas para o céu'",
                "Governo sinodal sem autoridade suprema de um único bispo universal"
            ),
            worshipAndPractice = "Divina Liturgia altamente contemplativa, inteiramente cantada a capella, com incenso, ícones e profundo senso de mistério sagrado.",
            bibleEmphasis = "Utiliza a Septuaginta como texto tradicional do Antigo Testamento, contendo livros deuterocanônicos.",
            presenceNote = "Cerca de 220 milhões de fiéis, especialmente no Leste Europeu, Grécia e Oriente Médio, além de comunidades no Brasil."
        ),
        ChristianTradition(
            id = "ortodoxas_antigas",
            name = "Igrejas Ortodoxas Orientais Antigas (Copta, Etíope, Armênia)",
            branch = "Raízes & Antigas",
            originYear = "Séculos I–V (451 d.C.)",
            keyFigures = "Marcos Evangelista (tradição copta), Cirilo de Alexandria, Frumêncio da Etiópia",
            summary = "Ramos antiquíssimos da África e Ásia que preservaram tradições únicas — a Igreja Etíope Tewahedo, por exemplo, mantém 1 Enoque e Jubileus em sua Bíblia de 81 livros.",
            coreBeliefs = listOf(
                "Cristologia miafisita (natureza divina e humana perfeitamente unidas em Cristo)",
                "Forte vida monástica, jejuns frequentes e preservação de línguas litúrgicas antigas (copta, ge'ez, siríaco)",
                "Tradição viva desde o século I no Egito, Etiópia, Armênia e Síria"
            ),
            worshipAndPractice = "Liturgias longas e rítmicas (na Etiópia com tambores sagrados e dança litúrgica diante da réplica da Arca — Tabot).",
            bibleEmphasis = "A Igreja Ortodoxa Etíope possui o cânon mais amplo do cristianismo (81 livros, incluindo 1 Enoque e Jubileus).",
            presenceNote = "Mais de 60 milhões de fiéis, pilar histórico do cristianismo africano e do Oriente Médio."
        ),
        ChristianTradition(
            id = "luterana",
            name = "Igreja Luterana",
            branch = "Reforma Clássica",
            originYear = "1517 (Alemanha)",
            keyFigures = "Martinho Lutero, Filipe Melâncton, Johann Sebastian Bach",
            summary = "Primeira igreja nascida da Reforma Protestante, centrada nos cinco 'Solas': Somente a Escritura, Somente a Graça, Somente a Fé, Somente Cristo e Glória Somente a Deus.",
            coreBeliefs = listOf(
                "Justificação gratuita exclusivamente pela graça mediante a fé",
                "Sola Scriptura: a Bíblia (66 livros) como norma suprema de fé",
                "Dois sacramentos: Batismo e Santa Ceia (com presença real de Cristo 'em, com e sob' o pão e o vinho)",
                "Sacerdócio universal de todos os crentes"
            ),
            worshipAndPractice = "Culto litúrgico solene e acolhedor, forte tradição musical coral/hinódica e pregação expositiva centrada na graça.",
            bibleEmphasis = "Lutero traduziu a Bíblia diretamente para a língua popular alemã, inaugurando a leitura bíblica acessível a todos.",
            presenceNote = "Forte presença no Sul do Brasil (IECLB e IELB), Alemanha e Escandinávia."
        ),
        ChristianTradition(
            id = "presbiteriana_reformada",
            name = "Igrejas Reformadas e Presbiterianas",
            branch = "Reforma Clássica",
            originYear = "1536–1560 (Suíça e Escócia)",
            keyFigures = "João Calvino, Ulrico Zuínglio, John Knox, Ashbel Green Simonton (Brasil)",
            summary = "Tradição teológica rigorosa focada na soberania absoluta de Deus, no governo representativo por presbíteros (anciãos) e na educação bíblica sólida.",
            coreBeliefs = listOf(
                "Soberania de Deus sobre a criação, história e salvação",
                "Teologia da Aliança conectando Antigo e Novo Testamento",
                "Confissões históricas (Confissão de Westminster, Catecismo de Heidelberg)",
                "Governo eclesiástico conciliar (Conselho, Presbitério, Sínodo)"
            ),
            worshipAndPractice = "Culto reverente e ordenado, pregação bíblica detalhada verso a verso, salmos e hinos clássicos, valorização de seminários e escolas.",
            bibleEmphasis = "Ênfase intensa na exegese histórica e gramatical dos 66 livros bíblicos.",
            presenceNote = "A Igreja Presbiteriana do Brasil (1859) é uma das igrejas protestantes mais tradicionais do país."
        ),
        ChristianTradition(
            id = "anglicana",
            name = "Igreja Anglicana / Episcopal",
            branch = "Reforma Clássica",
            originYear = "1534 (Inglaterra)",
            keyFigures = "Thomas Cranmer, Richard Hooker, C.S. Lewis, Desmond Tutu",
            summary = "Conhecida como a 'Via Média' entre o catolicismo litúrgico e a Reforma Protestante, unida pelo Livro de Oração Comum e pela comunhão histórica com Cantuária.",
            coreBeliefs = listOf(
                "Tripé teológico: Escritura, Tradição e Razão",
                "Liturgia rica preservando o calendário cristão anual",
                "Três ordens ministeriais: diáconos, presbíteros e bispos",
                "Diversidade interna entre alas evangélicas, católicas-anglicanas e carismáticas"
            ),
            worshipAndPractice = "Cultos com orações litúrgicas do Livro de Oração Comum, leitura semanal ampla das Escrituras e celebração frequente da Eucaristia.",
            bibleEmphasis = "Responsável histórica pela célebre tradução inglesa King James (1611) e leitura bíblica sistemática nos cultos.",
            presenceNote = "Mais de 85 milhões de membros na Comunhão Anglicana mundial, incluindo a Igreja Episcopal Anglicana do Brasil."
        ),
        ChristianTradition(
            id = "anabatista",
            name = "Tradição Anabatista (Menonitas e Amish)",
            branch = "Reforma Clássica",
            originYear = "1525 (Suíça e Países Baixos)",
            keyFigures = "Conrad Grebel, Menno Simons, Jakob Ammann",
            summary = "Conhecida como a 'Reforma Radical', defendeu desde o século XVI a separação total entre Igreja e Estado, o batismo voluntário de adultos e o pacifismo radical do Sermão do Monte.",
            coreBeliefs = listOf(
                "Batismo apenas de crentes conscientes (por isso foram chamados de 'anabatistas')",
                "Não-violência e recusa ao serviço militar baseada em Mateus 5",
                "Vida comunitária simples, solidária e discipulado prático diário",
                "Separação estrita entre igreja e poder político"
            ),
            worshipAndPractice = "Reuniões comunitárias simples, canto harmônico a quatro vozes, ajuda mútua e foco ético na vida cotidiana.",
            bibleEmphasis = "O Sermão do Monte (Mateus 5–7) é lido como regra literal de vida cristã.",
            presenceNote = "Presente em comunidades menonitas no Brasil (PR, SP, RS, DF) e grupos amish na América do Norte."
        ),
        ChristianTradition(
            id = "batista",
            name = "Igreja Batista",
            branch = "Evangélicas Históricas",
            originYear = "1609 (Amsterdã / Inglaterra)",
            keyFigures = "John Smyth, Thomas Helwys, Charles Spurgeon, Martin Luther King Jr.",
            summary = "Uma das maiores famílias evangélicas globais, definida pela autonomia total de cada igreja local, liberdade de consciência e batismo por imersão somente de quem professa fé pessoal.",
            coreBeliefs = listOf(
                "Bíblia como única regra de fé e prática (66 livros)",
                "Batismo exclusivamente por imersão de crentes regenerados",
                "Autonomia democrática de cada igreja local (governo congregacional)",
                "Liberdade religiosa absoluta para todos os cidadãos"
            ),
            worshipAndPractice = "Cultos centrados na pregação bíblica, escola bíblica dominical forte, louvor congregacional ou contemporâneo e Ceia memorial.",
            bibleEmphasis = "Estudo bíblico pessoal e Escola Bíblica Dominical (EBD) estruturada para todas as idades.",
            presenceNote = "Fortíssima presença no Brasil (Convenção Batista Brasileira, Batista Nacional, etc.) e nos EUA."
        ),
        ChristianTradition(
            id = "metodista",
            name = "Igreja Metodista",
            branch = "Evangélicas Históricas",
            originYear = "1738 (Inglaterra)",
            keyFigures = "John Wesley, Charles Wesley, George Whitefield",
            summary = "Nascida de um movimento de avivamento espiritual dentro da Igreja Anglicana, une fé calorosa ('coração aquecido'), disciplina devocional metódica e profundo compromisso social.",
            coreBeliefs = listOf(
                "Graça preveniente disponível a toda humanidade (teologia arminiana-wesleyana)",
                "Busca pela santificação pessoal e social ('santidade do coração e da vida')",
                "Quadrilátero Wesleyano: Escritura (suprema), Tradição, Razão e Experiência",
                "Equilíbrio entre evangelismo e serviço aos pobres e à educação"
            ),
            worshipAndPractice = "Cultos acolhedores com hinos históricos de Charles Wesley, grupos pequenos de discipulado e engajamento comunitário.",
            bibleEmphasis = "Leitura devocional diária combinada com aplicação prática no amor ao próximo.",
            presenceNote = "Tradição educacional marcante no Brasil desde o século XIX (colégios e universidades metodistas)."
        ),
        ChristianTradition(
            id = "adventista",
            name = "Igreja Adventista do Sétimo Dia",
            branch = "Evangélicas Históricas",
            originYear = "1863 (Estados Unidos)",
            keyFigures = "Tiago White, Ellen G. White, José Bates",
            summary = "Igreja cristã protestante caracterizada pela observância bíblica do sábado (sétimo dia), estudo intenso das profecias de Daniel e Apocalipse, e estilo de vida saudável integral.",
            coreBeliefs = listOf(
                "Guarda do sábado do pôr do sol de sexta ao pôr do sol de sábado",
                "Breve segunda vinda literal e visível de Jesus Cristo (Advento)",
                "Visão holística do ser humano (corpo, mente e espírito — incentivo à saúde e temperança)",
                "Estado inconsciente dos mortos até a ressurreição final"
            ),
            worshipAndPractice = "Escola Sabatina aos sábados pela manhã, culto de adoração, clubes de Desbravadores e forte rede de hospitais e escolas.",
            bibleEmphasis = "Estudo sistemático das profecias apocalípticas e lições trimestrais mundiais da Escola Sabatina.",
            presenceNote = "Mais de 22 milhões de membros no mundo, sendo o Brasil um dos países com maior presença adventista."
        ),
        ChristianTradition(
            id = "quacres",
            name = "Quacres (Sociedade Religiosa dos Amigos)",
            branch = "Evangélicas Históricas",
            originYear = "c. 1650 (Inglaterra)",
            keyFigures = "George Fox, Margaret Fell, William Penn",
            summary = "Movimento cristão contemplativo pioneiro na abolição da escravidão, igualdade de gênero e mediação de paz (ganhadores do Nobel da Paz em 1947).",
            coreBeliefs = listOf(
                "A 'Luz Interior' de Cristo acessível diretamente a cada pessoa",
                "Testemunhos de Simplicidade, Paz, Integridade, Comunidade e Igualdade",
                "Adoração silenciosa e escuta espiritual sem clero hierárquico formal"
            ),
            worshipAndPractice = "Muitas reuniões ocorrem em silêncio reverente até que alguém se sinta movido pelo Espírito a compartilhar uma palavra ou oração.",
            bibleEmphasis = "Leitura meditativa buscando o mesmo Espírito que inspirou os escritores bíblicos.",
            presenceNote = "Pequena em números, mas de enorme impacto histórico nos direitos humanos e pacifismo."
        ),
        ChristianTradition(
            id = "assembleia_de_deus",
            name = "Assembleia de Deus (Pentecostalismo Clássico)",
            branch = "Pentecostais & Carismáticas",
            originYear = "1911 no Brasil (Belém do Pará) / 1914 nos EUA",
            keyFigures = "Daniel Berg, Gunnar Vingren, William Seymour (precursor em Azusa)",
            summary = "A maior denominação evangélica do Brasil. Representa o Pentecostalismo Clássico, unindo pregação bíblica evangelística à experiência atual do Batismo no Espírito Santo e dons espirituais.",
            coreBeliefs = listOf(
                "Bíblia como Palavra infalível de Deus (66 livros)",
                "Batismo no Espírito Santo com evidência de falar em novas línguas (Atos 2)",
                "Atualidade dos dons espirituais (cura, profecia, discernimento — 1 Coríntios 12)",
                "Expectativa da volta iminente de Cristo e ardor missionário"
            ),
            worshipAndPractice = "Cultos vibrantes com oração fervorosa, louvor com a Harpa Cristã, círculos de oração, Escola Bíblica Dominical e forte ação missionária.",
            bibleEmphasis = "Foco intenso em Atos dos Apóstolos, Epístolas Paulinas e escatologia bíblica.",
            presenceNote = "Presente em praticamente todos os municípios brasileiros, com dezenas de milhões de fiéis."
        ),
        ChristianTradition(
            id = "ccb",
            name = "Congregação Cristã no Brasil (CCB)",
            branch = "Pentecostais & Carismáticas",
            originYear = "1910 (Paraná e São Paulo)",
            keyFigures = "Luigi Francescon e pioneiros ítalo-brasileiros",
            summary = "Primeira igreja pentecostal organizada no Brasil. Distingue-se pela simplicidade litúrgica, ministério não remunerado (voluntário), uso do véu pelas irmãs e orquestras musicais congregacionais.",
            coreBeliefs = listOf(
                "Batismo por imersão em nome de Jesus e da Trindade, com arrependimento",
                "Batismo no Espírito Santo com manifestação de dons espirituais",
                "Ministério (anciãos, diáconos, cooperadores) exercido voluntariamente sem salário",
                "Não há cobrança de dízimo obrigatório — ofertas são voluntárias e anônimas"
            ),
            worshipAndPractice = "Cultos solenes com hinos do Hinário nº 5 acompanhados por grande orquestra acústica (cordas, madeiras, metais), oração de joelhos, testemunhos espontâneos e pregação inspirada na hora.",
            bibleEmphasis = "Uso tradicional da tradução Almeida Corrigida Fiel (ACF) e ênfase na direção direta do Espírito Santo na leitura.",
            presenceNote = "Milhões de membros em todo o Brasil e congregações em mais de 60 países."
        ),
        ChristianTradition(
            id = "pentecostal_segunda_onda",
            name = "Segunda Onda Pentecostal (Quadrangular, Brasil Para Cristo, Deus é Amor)",
            branch = "Pentecostais & Carismáticas",
            originYear = "Anos 1950–1960",
            keyFigures = "Aimee Semple McPherson, Harold Williams, Manoel de Mello, David Miranda",
            summary = "Movimento pentecostal que marcou o Brasil com evangelismo de massas em tendas, rádio e estádios, enfatizando cura divina e o 'Evangelho Quadrangular'.",
            coreBeliefs = listOf(
                "Jesus salva, batiza com o Espírito Santo, cura e breve voltará",
                "Evangelização massiva por meios de comunicação e campanhas de oração",
                "Participação ativa das mulheres no ministério pastoral (destaque na Quadrangular)"
            ),
            worshipAndPractice = "Cultos dinâmicos com forte apelo evangelístico, momentos de oração por cura e música congregacional expressiva.",
            bibleEmphasis = "Ênfase nos milagres dos Evangelhos, no poder do nome de Jesus e na missão evangelística.",
            presenceNote = "Consolidou o pentecostalismo urbano nas grandes capitais brasileiras a partir da década de 1950."
        ),
        ChristianTradition(
            id = "neopentecostal",
            name = "Movimento Neopentecostal e Igrejas Carismáticas Contemporâneas",
            branch = "Pentecostais & Carismáticas",
            originYear = "Final dos anos 1970 até hoje",
            keyFigures = "Diversas lideranças independentes e redes de igrejas urbanas modernas",
            summary = "Vertente contemporânea altamente adaptada à cultura urbana, mídia digital e pequenos grupos (células), enfatizando batalha espiritual, restauração pessoal e adoração contemporânea.",
            coreBeliefs = listOf(
                "Ênfase na vitória espiritual sobre forças malignas (libertação e batalha espiritual)",
                "Acesso pessoal e imediato às bênçãos e propósitos de Deus no cotidiano",
                "Flexibilidade cultural nos costumes e uso intenso de música moderna e tecnologia"
            ),
            worshipAndPractice = "Louvor contemporâneo estilo worship, pregação temática aplicável à vida diária, redes de células/grupos familiares e transmissões digitais.",
            bibleEmphasis = "Aplicação devocional prática de versículos de fé, coragem, família e propósito.",
            presenceNote = "Um dos segmentos cristãos de crescimento mais rápido na América Latina, África e Ásia."
        )
    )
}
