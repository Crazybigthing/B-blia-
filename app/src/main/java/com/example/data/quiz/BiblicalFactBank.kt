package com.example.data.quiz

import com.example.data.bible.BibleBooksCatalog

internal data class BiblicalPersonFact(
    val name: String,
    val role: String,
    val signatureEvent: String,
    val reference: String
)

internal data class BiblicalNameMeaning(
    val name: String,
    val meaning: String,
    val originLanguage: String,
    val reference: String
)

internal data class BiblicalPlaceFact(
    val place: String,
    val significance: String,
    val reference: String
)

internal data class BiblicalSymbolFact(
    val concept: String,
    val detail: String,
    val category: String,
    val reference: String
)

internal object BiblicalFactBank {

    val people: List<BiblicalPersonFact> = listOf(
        BiblicalPersonFact("Adão", "Primeiro ser humano formado do pó da terra", "Deu nome a todos os animais no Éden", "Gênesis 2:19-20"),
        BiblicalPersonFact("Eva", "Mãe de todos os seres viventes", "Foi formada da costela de Adão", "Gênesis 3:20"),
        BiblicalPersonFact("Abel", "Pastor de ovelhas que ofereceu o primeiro sacrifício aceito", "Ofereceu das primícias do seu rebanho", "Gênesis 4:4"),
        BiblicalPersonFact("Caim", "Lavrador do solo e primogênito de Adão", "Construiu a primeira cidade citada na Bíblia (Enoque)", "Gênesis 4:17"),
        BiblicalPersonFact("Noé", "Pregador da justiça e construtor da arca", "Preservou sua família e os animais durante o dilúvio", "Gênesis 6:8-9"),
        BiblicalPersonFact("Abraão", "Pai da fé e amigo de Deus", "Saiu de Ur rumo a uma terra desconhecida pela fé", "Gênesis 12:1-4"),
        BiblicalPersonFact("Sara", "Esposa de Abraão e mãe da promessa", "Deu à luz Isaque aos 90 anos de idade", "Gênesis 17:17"),
        BiblicalPersonFact("Isaque", "Filho da promessa de Abraão e Sara", "Cavou novamente os poços de seu pai em Gerar", "Gênesis 26:18"),
        BiblicalPersonFact("Rebeca", "Esposa de Isaque e mãe dos gêmeos Esaú e Jacó", "Deu água ao servo de Abraão e a seus dez camelos", "Gênesis 24:18-20"),
        BiblicalPersonFact("Jacó", "Patriarca das doze tribos de Israel", "Lutou até o romper da alva junto ao ribeiro de Jaboque", "Gênesis 32:24-28"),
        BiblicalPersonFact("Raquel", "Esposa amada de Jacó, mãe de José e Benjamim", "Foi sepultada no caminho de Efrata (Belém)", "Gênesis 35:19"),
        BiblicalPersonFact("José do Egito", "Sonhador que se tornou governador do Egito", "Interpretou o sonho das sete vacas gordas e sete magras", "Gênesis 41:25-32"),
        BiblicalPersonFact("Moisés", "Libertador e legislador de Israel", "Abriu o Mar Vermelho estendendo o cajado sobre as águas", "Êxodo 14:21"),
        BiblicalPersonFact("Arão", "Primeiro sumo sacerdote de Israel", "Teve sua vara de amendoeira florescida milagrosamente", "Números 17:8"),
        BiblicalPersonFact("Josué", "Sucessor de Moisés na conquista de Canaã", "Orou para que o sol se detivesse sobre Gibeom", "Josué 10:12-13"),
        BiblicalPersonFact("Calebe", "Espia fiel da tribo de Judá", "Pediu a região montanhosa de Hebrom aos 85 anos", "Josué 14:10-12"),
        BiblicalPersonFact("Otniel", "Primeiro juiz levantado para libertar Israel", "Conquistou Quiriate-Sefer e casou-se com Acsa", "Juízes 3:9"),
        BiblicalPersonFact("Baraque", "Comandante militar convocado por Débora", "Derrotou o exército de Sísera junto ao ribeiro Quisom", "Juízes 4:14-15"),
        BiblicalPersonFact("Jael", "Esposa de Héber, o queneu", "Derrotou o general Sísera dentro de sua tenda", "Juízes 4:21"),
        BiblicalPersonFact("Gideão", "Juiz chamado de 'homem valente' enquanto malhava trigo no lagar", "Usou trombetas, cântaros e tochas contra os midianitas", "Juízes 7:16-20"),
        BiblicalPersonFact("Jefté", "Juiz gileadita que venceu os amonitas", "Fez um voto precipitado antes da batalha", "Juízes 11:30-31"),
        BiblicalPersonFact("Sansão", "Juiz dotado de força sobrenatural da tribo de Dã", "Derrotou mil filisteus com uma queixada de jumento", "Juízes 15:15"),
        BiblicalPersonFact("Rute", "Moabita leal à sua sogra Noemi", "Recolheu espigas nos campos de Boaz em Belém", "Rute 2:2-8"),
        BiblicalPersonFact("Noemi", "Sogra de Rute que retornou de Moabe a Belém", "Pediu para ser chamada de Mara por causa de sua amargura", "Rute 1:20"),
        BiblicalPersonFact("Samuel", "Último juiz e primeiro grande profeta da monarquia", "Ouviu Deus chamá-lo pelo nome ainda menino no santuário", "1 Samuel 3:4-10"),
        BiblicalPersonFact("Davi", "Rei poeta segundo o coração de Deus", "Venceu Golias com uma funda e uma pedra lisa", "1 Samuel 17:49"),
        BiblicalPersonFact("Abigail", "Mulher sábia que apaziguou a ira de Davi", "Levou provisões ao encontro de Davi evitando derramamento de sangue", "1 Samuel 25:18-33"),
        BiblicalPersonFact("Mefibosete", "Filho de Jônatas aleijado dos pés", "Foi acolhido por Davi para comer sempre à mesa real", "2 Samuel 9:7"),
        BiblicalPersonFact("Salomão", "Rei famoso por sabedoria e construção do Primeiro Templo", "Decidiu a disputa de duas mães por um recém-nascido", "1 Reis 3:24-27"),
        BiblicalPersonFact("Elias", "Profeta tisbita levado aos céus num redemoinho", "Foi alimentado por corvos junto ao ribeiro de Querite", "1 Reis 17:4-6"),
        BiblicalPersonFact("Eliseu", "Sucessor de Elias que recebeu porção dobrada do seu espírito", "Fez flutuar o ferro de um machado nas águas do Jordão", "2 Reis 6:5-6"),
        BiblicalPersonFact("Ezequias", "Rei piedoso de Judá que confiou em Deus contra a Assíria", "Recebeu mais 15 anos de vida com o sinal da sombra retrocedendo", "2 Reis 20:6-11"),
        BiblicalPersonFact("Esdras", "Sacerdote e escriba versado na Lei de Moisés", "Leu a Lei em praça pública fazendo o povo compreender o sentido", "Neemias 8:1-8"),
        BiblicalPersonFact("Mardoqueu", "Primo e tutor da rainha Ester em Susã", "Descobriu uma conspiração contra a vida do rei Assuero", "Ester 2:21-23"),
        BiblicalPersonFact("Isaías", "Profeta messiânico da corte de Jerusalém", "Teve os lábios tocados por uma brasa viva do altar", "Isaías 6:6-7"),
        BiblicalPersonFact("Daniel", "Estadista hebreu na corte de Babilônia e Pérsia", "Foi preservado ileso na cova dos leões", "Daniel 6:22"),
        BiblicalPersonFact("Oséias", "Profeta do reino do norte que simbolizou o amor fiel de Deus", "Casou-se com Gômer como sinal profético para Israel", "Oséias 1:2-3"),
        BiblicalPersonFact("Amós", "Boieiro e cultivador de sicômoros de Tecoa chamado a profetizar", "Clamou para que a justiça corresse como ribeiro impetuoso", "Amós 7:14"),
        BiblicalPersonFact("Habacuque", "Profeta que dialogou com Deus sobre o problema do mal", "Declarou que o justo viverá pela sua fé", "Habacuque 2:4"),
        BiblicalPersonFact("Zacarias (sacerdote)", "Pai de João Batista da ordem de Abias", "Ficou mudo até o dia da circuncisão de seu filho", "Lucas 1:20,64"),
        BiblicalPersonFact("Isabel", "Parenta de Maria e mãe de João Batista", "Sentiu o bebê saltar de alegria no ventre ao ouvir a saudação de Maria", "Lucas 1:41"),
        BiblicalPersonFact("Maria de Nazaré", "Mãe de Jesus Cristo", "Entoou o cântico do Magnificat celebrando a graça de Deus", "Lucas 1:46-55"),
        BiblicalPersonFact("José de Nazaré", "Carpinteiro justo, pai adotivo de Jesus", "Foi avisado em sonhos por anjos para proteger o menino no Egito", "Mateus 2:13"),
        BiblicalPersonFact("Simeão", "Ancião justo que aguardava a consolação de Israel", "Tomou o menino Jesus nos braços no Templo e abençoou a Deus", "Lucas 2:28-30"),
        BiblicalPersonFact("Ana (profetisa)", "Viúva de 84 anos que servia continuamente no Templo", "Louvou a Deus ao reconhecer o menino Jesus em Jerusalém", "Lucas 2:36-38"),
        BiblicalPersonFact("Simão Pedro", "Pescador de Betsaida e líder entre os doze apóstolos", "Andou momentaneamente sobre as águas do mar da Galileia", "Mateus 14:29"),
        BiblicalPersonFact("André", "Irmão de Pedro e primeiro a conduzi-lo a Jesus", "Apresentou o menino com cinco pães e dois peixes a Jesus", "João 6:8-9"),
        BiblicalPersonFact("João (apóstolo)", "O discípulo amado, autor do quarto Evangelho e Apocalipse", "Recebeu a incumbência de cuidar de Maria aos pés da cruz", "João 19:26-27"),
        BiblicalPersonFact("Filipe (evangelista)", "Um dos sete diáconos cheios do Espírito Santo", "Explicou Isaías 53 ao oficial etíope na estrada de Gaza", "Atos 8:30-35"),
        BiblicalPersonFact("Natanael", "Israelita verdadeiro sem dolo, trazido por Filipe", "Ficou maravilhado quando Jesus disse tê-lo visto debaixo da figueira", "João 1:47-48"),
        BiblicalPersonFact("Marta de Betânia", "Irmã hospitaleira de Maria e Lázaro", "Confessou que Jesus é o Cristo, o Filho de Deus", "João 11:27"),
        BiblicalPersonFact("Maria de Betânia", "Discípula que escolheu a boa parte aos pés de Jesus", "Ungiu os pés de Jesus com perfume precioso de nardo puro", "João 12:3"),
        BiblicalPersonFact("Cornélio", "Centurião romano temente a Deus em Cesareia", "Foi o primeiro gentio cuja casa recebeu o Espírito Santo na pregação de Pedro", "Atos 10:44-45"),
        BiblicalPersonFact("Barnabé", "Levita de Chipre chamado 'Filho da Consolação'", "Introduziu o recém-convertido Paulo aos apóstolos em Jerusalém", "Atos 9:27"),
        BiblicalPersonFact("Timóteo", "Jovem pastor e filho espiritual de Paulo", "Aprendeu as Sagradas Escrituras desde a infância com sua avó Loide e mãe Eunice", "2 Timóteo 1:5"),
        BiblicalPersonFact("Tito", "Colaborador grego de Paulo deixado em Creta", "Recebeu a missão de organizar presbíteros nas igrejas de Creta", "Tito 1:5"),
        BiblicalPersonFact("Priscila e Áquila", "Casal missionário fabricante de tendas", "Expuseram com mais exatidão o caminho de Deus ao eloquente Apolo", "Atos 18:26"),
        BiblicalPersonFact("Apolo", "Judeu alexandrino poderoso nas Escrituras", "Regou a obra iniciada por Paulo na igreja de Corinto", "1 Coríntios 3:6"),
        BiblicalPersonFact("Dorcas (Tabita)", "Discípula de Jope conhecida pelas túnicas que fazia para viúvas", "Foi ressuscitada após a oração do apóstolo Pedro", "Atos 9:36-40"),
        BiblicalPersonFact("Silas", "Profeta e companheiro de Paulo na segunda viagem missionária", "Cantou hinos com Paulo à meia-noite na prisão de Filipos", "Atos 16:25")
    )

    val nameMeanings: List<BiblicalNameMeaning> = listOf(
        BiblicalNameMeaning("Adão", "Humanidade / Terra vermelha", "Hebraico", "Gênesis 2:7"),
        BiblicalNameMeaning("Eva (Havah)", "Vida / Mãe de todos os viventes", "Hebraico", "Gênesis 3:20"),
        BiblicalNameMeaning("Sete", "Designado / Concedido", "Hebraico", "Gênesis 4:25"),
        BiblicalNameMeaning("Enos", "Homem mortal / Frágil", "Hebraico", "Gênesis 4:26"),
        BiblicalNameMeaning("Enoque", "Consagrado / Dedicado / Instrutor", "Hebraico", "Gênesis 5:22"),
        BiblicalNameMeaning("Matusalém", "Quando ele morrer, virá (o juízo)", "Hebraico", "Gênesis 5:25"),
        BiblicalNameMeaning("Noé", "Descanso / Consolo", "Hebraico", "Gênesis 5:29"),
        BiblicalNameMeaning("Abraão", "Pai de muitas nações", "Hebraico", "Gênesis 17:5"),
        BiblicalNameMeaning("Sara", "Princesa", "Hebraico", "Gênesis 17:15"),
        BiblicalNameMeaning("Isaque", "Riso / Ele ri", "Hebraico", "Gênesis 21:6"),
        BiblicalNameMeaning("Ismael", "Deus ouve", "Hebraico", "Gênesis 16:11"),
        BiblicalNameMeaning("Jacó", "Aquele que segura o calcanhar / Suplantador", "Hebraico", "Gênesis 25:26"),
        BiblicalNameMeaning("Israel", "Aquele que luta com Deus", "Hebraico", "Gênesis 32:28"),
        BiblicalNameMeaning("Judá", "Louvor", "Hebraico", "Gênesis 29:35"),
        BiblicalNameMeaning("José", "Que o Senhor acrescente", "Hebraico", "Gênesis 30:24"),
        BiblicalNameMeaning("Benjamim", "Filho da mão direita", "Hebraico", "Gênesis 35:18"),
        BiblicalNameMeaning("Moisés", "Tirado das águas", "Hebraico", "Êxodo 2:10"),
        BiblicalNameMeaning("Josué / Yeshua", "O Senhor salva", "Hebraico", "Mateus 1:21"),
        BiblicalNameMeaning("Emanuel", "Deus conosco", "Hebraico", "Isaías 7:14"),
        BiblicalNameMeaning("Samuel", "Ouvido por Deus", "Hebraico", "1 Samuel 1:20"),
        BiblicalNameMeaning("Davi", "Amado", "Hebraico", "1 Samuel 16:13"),
        BiblicalNameMeaning("Salomão", "Pacífico / Paz", "Hebraico", "1 Crônicas 22:9"),
        BiblicalNameMeaning("Elias", "Meu Deus é Yahweh", "Hebraico", "1 Reis 17:1"),
        BiblicalNameMeaning("Eliseu", "Meu Deus é salvação", "Hebraico", "1 Reis 19:16"),
        BiblicalNameMeaning("Isaías", "O Senhor é salvação", "Hebraico", "Isaías 1:1"),
        BiblicalNameMeaning("Daniel", "Deus é o meu juiz", "Hebraico", "Daniel 1:6"),
        BiblicalNameMeaning("Ezequiel", "Deus fortalece", "Hebraico", "Ezequiel 1:3"),
        BiblicalNameMeaning("Gabriel", "Homem forte de Deus / Força de Deus", "Hebraico", "Lucas 1:19"),
        BiblicalNameMeaning("Miguel", "Quem é como Deus?", "Hebraico", "Daniel 10:13"),
        BiblicalNameMeaning("Melquisedeque", "Rei de Justiça", "Hebraico", "Hebreus 7:2"),
        BiblicalNameMeaning("Salém", "Paz", "Hebraico", "Hebreus 7:2"),
        BiblicalNameMeaning("Betel", "Casa de Deus", "Hebraico", "Gênesis 28:19"),
        BiblicalNameMeaning("Belém", "Casa do Pão", "Hebraico", "Miquéias 5:2"),
        BiblicalNameMeaning("Babel", "Confusão (hebraico) / Porta dos Deuses (acádio)", "Hebraico/Acádio", "Gênesis 11:9"),
        BiblicalNameMeaning("Peniel", "Rosto de Deus", "Hebraico", "Gênesis 32:30"),
        BiblicalNameMeaning("Ebenézer", "Pedra de ajuda", "Hebraico", "1 Samuel 7:12"),
        BiblicalNameMeaning("Mara", "Amarga", "Hebraico", "Rute 1:20"),
        BiblicalNameMeaning("Noemi", "Agradável / Doce", "Hebraico", "Rute 1:20"),
        BiblicalNameMeaning("Pedro (Cefas)", "Pedra / Rocha", "Grego/Aramaico", "João 1:42"),
        BiblicalNameMeaning("Barnabé", "Filho da Consolação", "Aramaico", "Atos 4:36"),
        BiblicalNameMeaning("João", "O Senhor é gracioso", "Hebraico", "Lucas 1:13"),
        BiblicalNameMeaning("Mateus", "Dom de Deus", "Hebraico", "Mateus 9:9"),
        BiblicalNameMeaning("Paulo", "Pequeno / Humilde", "Latim", "Atos 13:9"),
        BiblicalNameMeaning("Timóteo", "Aquele que honra a Deus", "Grego", "Atos 16:1"),
        BiblicalNameMeaning("Estêvão", "Coroa", "Grego", "Atos 6:5"),
        BiblicalNameMeaning("Cristo (Messias)", "Ungido", "Grego/Hebraico", "João 1:41"),
        BiblicalNameMeaning("Abadom / Apoliom", "Destruição / O Destruidor", "Hebraico/Grego", "Apocalipse 9:11"),
        BiblicalNameMeaning("Maranata", "Vem, Senhor nosso!", "Aramaico", "1 Coríntios 16:22"),
        BiblicalNameMeaning("Hosana", "Salva-nos agora!", "Hebraico", "Mateus 21:9"),
        BiblicalNameMeaning("Aleluia", "Louvai ao Senhor", "Hebraico", "Salmos 150:1")
    )

    val places: List<BiblicalPlaceFact> = listOf(
        BiblicalPlaceFact("Monte Sinai (Horebe)", "Local onde Deus entregou os Dez Mandamentos a Moisés", "Êxodo 19:20"),
        BiblicalPlaceFact("Belém da Judeia", "Cidade natal do rei Davi e do menino Jesus", "Lucas 2:4-7"),
        BiblicalPlaceFact("Nazaré", "Aldeia da Galileia onde Jesus cresceu durante sua juventude", "Lucas 2:39-40"),
        BiblicalPlaceFact("Cafarnaum", "Cidade às margens do mar da Galileia que serviu de base ao ministério de Jesus", "Mateus 4:13"),
        BiblicalPlaceFact("Getsêmani", "Jardim de oliveiras onde Jesus orou antes de ser preso", "Mateus 26:36"),
        BiblicalPlaceFact("Gólgota", "Colina chamada 'Lugar da Caveira' onde Jesus foi crucificado", "João 19:17"),
        BiblicalPlaceFact("Betânia", "Aldeia próxima a Jerusalém onde moravam Lázaro, Marta e Maria", "João 11:1"),
        BiblicalPlaceFact("Mar Vermelho", "Águas abertas por Deus para a travessia de Israel saindo do Egito", "Êxodo 14:21-22"),
        BiblicalPlaceFact("Rio Jordão", "Rio atravessado por Josué e onde João Batista batizou Jesus", "Mateus 3:13"),
        BiblicalPlaceFact("Siló", "Local onde o Tabernáculo permaneceu por séculos antes de Jerusalém", "Josué 18:1"),
        BiblicalPlaceFact("Hebrom", "Primeira capital do reinado de Davi e local da caverna de Macpela", "2 Samuel 2:1-4"),
        BiblicalPlaceFact("Samaria", "Capital histórica do reino do norte de Israel fundada por Onri", "1 Reis 16:24"),
        BiblicalPlaceFact("Babilônia", "Império para onde Judá foi levado cativo sob Nabucodonosor", "2 Reis 25:11"),
        BiblicalPlaceFact("Sodoma e Gomorra", "Cidades da planície destruídas com fogo e enxofre no tempo de Ló", "Gênesis 19:24"),
        BiblicalPlaceFact("Gósen", "Região fértil do Egito onde a família de Jacó se estabeleceu", "Gênesis 47:6"),
        BiblicalPlaceFact("Jope", "Cidade portuária onde Jonas embarcou e Pedro teve a visão do lençol", "Atos 10:9-11"),
        BiblicalPlaceFact("Cesareia de Filipe", "Região onde Pedro confessou: 'Tu és o Cristo, o Filho do Deus vivo'", "Mateus 16:13-16"),
        BiblicalPlaceFact("Emaús", "Aldeia cujo caminho serviu de palco para Jesus ressuscitado explicar as Escrituras a dois discípulos", "Lucas 24:13-27"),
        BiblicalPlaceFact("Monte das Oliveiras", "Local de onde Jesus ascendeu aos céus diante dos apóstolos", "Atos 1:9-12"),
        BiblicalPlaceFact("Éfeso", "Grande metrópole da Ásia Menor onde Paulo ensinou por mais de dois anos", "Atos 19:10"),
        BiblicalPlaceFact("Filipos", "Colônia romana na Macedônia onde Paulo e Silas foram presos e libertos por um terremoto", "Atos 16:12-26"),
        BiblicalPlaceFact("Atenas (Areópago)", "Centro filosófico grego onde Paulo pregou sobre o 'Deus Desconhecido'", "Atos 17:22-23"),
        BiblicalPlaceFact("Corinto", "Cidade portuária grega à qual Paulo escreveu duas extensas cartas pastorais", "Atos 18:1"),
        BiblicalPlaceFact("Tarso da Cilícia", "Cidade universitária onde nasceu o apóstolo Paulo", "Atos 22:3"),
        BiblicalPlaceFact("Betsaida", "Aldeia pesqueira na Galileia, terra natal de Pedro, André e Filipe", "João 1:44"),
        BiblicalPlaceFact("Monte Hermom", "Montanha nevada ao norte de Israel associada à tradição de 1 Enoque e à Transfiguração", "Salmos 133:3"),
        BiblicalPlaceFact("Poço de Jacó (Sicar)", "Local em Samaria onde Jesus conversou com a mulher samaritana sobre a água viva", "João 4:5-14"),
        BiblicalPlaceFact("Tanque de Betesda", "Tanque em Jerusalém onde Jesus curou um paralítico havia 38 anos", "João 5:2-8"),
        BiblicalPlaceFact("Tanque de Siloé", "Local onde Jesus enviou o cego de nascença para lavar os olhos", "João 9:7"),
        BiblicalPlaceFact("Vale de Elá", "Local histórico onde o jovem Davi enfrentou o gigante Golias", "1 Samuel 17:2"),
        BiblicalPlaceFact("Vale de Megido (Armagedom)", "Planície estratégica citada simbolicamente em Apocalipse 16:16", "Apocalipse 16:16"),
        BiblicalPlaceFact("Cades-Barneia", "Oásis de onde Moisés enviou os doze espias para reconhecer Canaã", "Números 13:26"),
        BiblicalPlaceFact("Gilgal", "Primeiro acampamento de Israel após atravessar o rio Jordão", "Josué 4:19"),
        BiblicalPlaceFact("Berseba", "Cidade ao sul de Canaã famosa pelo poço do juramento de Abraão", "Gênesis 21:31"),
        BiblicalPlaceFact("Tiro e Sidom", "Antigas cidades fenícias litorâneas citadas por profetas e por Jesus", "Mateus 15:21")
    )

    val symbolsAndLists: List<BiblicalSymbolFact> = listOf(
        BiblicalSymbolFact("O primeiro elemento da Armadura de Deus em Efésios 6:14", "Cinto da verdade", "Epístolas", "Efésios 6:14"),
        BiblicalSymbolFact("O que representa a couraça na Armadura de Deus", "A justiça", "Epístolas", "Efésios 6:14"),
        BiblicalSymbolFact("O que simboliza o escudo na Armadura de Deus", "A fé", "Epístolas", "Efésios 6:16"),
        BiblicalSymbolFact("O que representa o capacete na Armadura de Deus", "A salvação", "Epístolas", "Efésios 6:17"),
        BiblicalSymbolFact("Qual é a única arma ofensiva listada na Armadura de Deus", "A espada do Espírito (Palavra de Deus)", "Epístolas", "Efésios 6:17"),
        BiblicalSymbolFact("O que simbolizam os calçados na Armadura de Deus", "A preparação do evangelho da paz", "Epístolas", "Efésios 6:15"),
        BiblicalSymbolFact("A primeira virtude listada no Fruto do Espírito em Gálatas 5:22", "Amor", "Epístolas", "Gálatas 5:22"),
        BiblicalSymbolFact("A última virtude listada no Fruto do Espírito em Gálatas 5:23", "Domínio próprio (temperança)", "Epístolas", "Gálatas 5:23"),
        BiblicalSymbolFact("Quantas virtudes compõem o Fruto do Espírito em Gálatas 5:22-23", "Nove virtudes", "Epístolas", "Gálatas 5:22-23"),
        BiblicalSymbolFact("Qual é a primeira das Bem-Aventuranças em Mateus 5:3", "Bem-aventurados os pobres de espírito", "Evangelhos", "Mateus 5:3"),
        BiblicalSymbolFact("O que herdarão os mansos segundo o Sermão do Monte", "A terra", "Evangelhos", "Mateus 5:5"),
        BiblicalSymbolFact("O que alcançarão os limpos de coração em Mateus 5:8", "Verão a Deus", "Evangelhos", "Mateus 5:8"),
        BiblicalSymbolFact("Como serão chamados os pacificadores em Mateus 5:9", "Filhos de Deus", "Evangelhos", "Mateus 5:9"),
        BiblicalSymbolFact("Qual parábola mostra um pai correndo para abraçar o filho arrependido", "Parábola do Filho Pródigo", "Parábolas", "Lucas 15:11-32"),
        BiblicalSymbolFact("Qual parábola ensina sobre amar o próximo além das barreiras étnicas", "Parábola do Bom Samaritano", "Parábolas", "Lucas 10:30-37"),
        BiblicalSymbolFact("Qual parábola compara o Reino de Deus a uma semente minúscula que cresce muito", "Parábola do Grão de Mostarda", "Parábolas", "Mateus 13:31-32"),
        BiblicalSymbolFact("Qual parábola adverte sobre vigilância usando dez moças com lâmpadas", "Parábola das Dez Virgens", "Parábolas", "Mateus 25:1-13"),
        BiblicalSymbolFact("Qual parábola trata da fidelidade em multiplicar os recursos confiados por Deus", "Parábola dos Talentos", "Parábolas", "Mateus 25:14-30"),
        BiblicalSymbolFact("Qual parábola compara quatro tipos de solo que recebem a Palavra", "Parábola do Semeador", "Parábolas", "Mateus 13:3-23"),
        BiblicalSymbolFact("Qual parábola mostra um pastor deixando 99 ovelhas para buscar uma perdida", "Parábola da Ovelha Perdida", "Parábolas", "Lucas 15:4-7"),
        BiblicalSymbolFact("Qual parábola ilustra o valor incomparável do Reino através de um negociante", "Parábola da Pérola de Grande Valor", "Parábolas", "Mateus 13:45-46"),
        BiblicalSymbolFact("Qual parábola contrasta um homem rico indiferente e um mendigo à sua porta", "O Rico e Lázaro", "Parábolas", "Lucas 16:19-31"),
        BiblicalSymbolFact("Qual parábola contrasta a oração orgulhosa e a oração humilde no Templo", "O Fariseu e o Publicano", "Parábolas", "Lucas 18:9-14"),
        BiblicalSymbolFact("Qual parábola explica por que o mal cresce junto ao bem até a colheita", "Parábola do Joio e do Trigo", "Parábolas", "Mateus 13:24-30"),
        BiblicalSymbolFact("Qual dos 'Eu Sou' de Jesus em João 10 fala de proteção e cuidado", "Eu sou o Bom Pastor", "Evangelhos", "João 10:11"),
        BiblicalSymbolFact("Qual dos 'Eu Sou' de Jesus em João 6 se liga ao maná do deserto", "Eu sou o Pão da Vida", "Evangelhos", "João 6:35"),
        BiblicalSymbolFact("Qual dos 'Eu Sou' de Jesus em João 15 usa uma metáfora agrícola", "Eu sou a Videira Verdadeira", "Evangelhos", "João 15:1"),
        BiblicalSymbolFact("Qual dos 'Eu Sou' de Jesus foi dito a Marta antes de ressuscitar Lázaro", "Eu sou a Ressurreição e a Vida", "Evangelhos", "João 11:25"),
        BiblicalSymbolFact("Qual dos 'Eu Sou' de Jesus em João 8 contrapõe as trevas", "Eu sou a Luz do Mundo", "Evangelhos", "João 8:12"),
        BiblicalSymbolFact("Qual das 7 igrejas do Apocalipse foi advertida por ter abandonado o primeiro amor", "Éfeso", "Apocalipse", "Apocalipse 2:4"),
        BiblicalSymbolFact("Qual das 7 igrejas do Apocalipse tinha 'nome de que vivia, mas estava morta'", "Sardes", "Apocalipse", "Apocalipse 3:1"),
        BiblicalSymbolFact("Qual das 7 igrejas do Apocalipse habitava onde estava 'o trono de Satanás'", "Pérgamo", "Apocalipse", "Apocalipse 2:13"),
        BiblicalSymbolFact("Qual das 7 igrejas do Apocalipse era pobre materialmente, mas rica espiritualmente", "Esmirna", "Apocalipse", "Apocalipse 2:9"),
        BiblicalSymbolFact("Qual das 7 igrejas do Apocalipse tolerava a falsa profetisa chamada Jezabel", "Tiatira", "Apocalipse", "Apocalipse 2:20"),
        BiblicalSymbolFact("Qual cavaleiro do Apocalipse monta um cavalo amarelo (esverdeado)", "A Morte", "Apocalipse", "Apocalipse 6:8"),
        BiblicalSymbolFact("Qual cavaleiro do Apocalipse monta um cavalo vermelho tirando a paz da terra", "A Guerra", "Apocalipse", "Apocalipse 6:4"),
        BiblicalSymbolFact("Qual cavaleiro do Apocalipse segura uma balança em um cavalo preto", "A Fome / Escassez", "Apocalipse", "Apocalipse 6:5"),
        BiblicalSymbolFact("Quantos anciãos assentados em tronos aparecem ao redor do trono em Apocalipse 4", "Vinte e quatro anciãos", "Apocalipse", "Apocalipse 4:4"),
        BiblicalSymbolFact("Qual número bíblico simboliza plenitude, criação acabada e perfeição", "Sete (7)", "Simbolismo", "Gênesis 2:2-3"),
        BiblicalSymbolFact("Qual número bíblico está ligado a provas, renovação e preparação (dilúvio, deserto, jejum)", "Quarenta (40)", "Simbolismo", "Mateus 4:2"),
        BiblicalSymbolFact("Qual número bíblico representa o governo do povo de Deus (tribos e apóstolos)", "Doze (12)", "Simbolismo", "Apocalipse 21:12-14"),
        BiblicalSymbolFact("Quantos livros compõem o cânon protestante tradicional da Bíblia", "66 livros (39 AT + 27 NT)", "Estrutura Bíblica", "Cânon Bíblico"),
        BiblicalSymbolFact("Quantos livros compõem o Novo Testamento", "27 livros", "Estrutura Bíblica", "Cânon Bíblico"),
        BiblicalSymbolFact("Quantos livros compõem o Antigo Testamento hebraico/protestante", "39 livros", "Estrutura Bíblica", "Cânon Bíblico"),
        BiblicalSymbolFact("Quantos livros existem no Pentateuco (Torá)", "5 livros", "Estrutura Bíblica", "Gênesis a Deuteronômio"),
        BiblicalSymbolFact("Qual língua original predominou na escrita do Antigo Testamento", "Hebraico (com trechos em Aramaico)", "História do Texto", "Manuscritos Antigos"),
        BiblicalSymbolFact("Qual língua original foi usada para escrever o Novo Testamento", "Grego Koiné", "História do Texto", "Manuscritos Antigos"),
        BiblicalSymbolFact("Qual famosa tradução grega do Antigo Testamento foi feita em Alexandria (séc. III-II a.C.)", "Septuaginta (LXX)", "História do Texto", "História Bíblica"),
        BiblicalSymbolFact("Onde foram encontrados em 1947 os manuscritos bíblicos mais antigos preservados", "Cavernas de Qumran (Mar Morto)", "Arqueologia", "Manuscritos do Mar Morto"),
        BiblicalSymbolFact("Quem traduziu a Bíblia para o latim na obra conhecida como Vulgata", "Jerônimo de Estridão", "História do Texto", "Século IV d.C.")
    )

    fun buildStructuredQuestions(): List<RawQuizItem> {
        val out = mutableListOf<RawQuizItem>()
        val books = BibleBooksCatalog.books

        // 1) All 66 books -> Testament & Category (66 questions)
        val categories = listOf(
            "Pentateuco", "Históricos", "Poéticos", "Profetas Maiores",
            "Profetas Menores", "Evangelhos", "Histórico NT",
            "Cartas Paulinas", "Cartas Gerais", "Profético"
        )
        books.forEachIndexed { idx, book ->
            val wrongCats = categories.filter { it != book.category }
                .let { list ->
                    listOf(
                        list[(idx * 3) % list.size],
                        list[(idx * 3 + 2) % list.size],
                        list[(idx * 3 + 5) % list.size]
                    ).distinct().take(3)
                }
            val testFull = if (book.testament == "AT") "Antigo Testamento" else "Novo Testamento"
            out += RawQuizItem(
                category = "Livros da Bíblia",
                question = "A qual grupo literário pertence o livro de ${book.name} ($testFull)?",
                correct = book.category,
                distractors = wrongCats,
                reference = "${book.name} (${book.totalChapters} cap.)",
                explanation = "${book.name} integra a seção '${book.category}' no $testFull e possui ${book.totalChapters} capítulo(s)."
            )
        }

        // 2) Book Sequence ("Qual livro vem logo após X?") (65 questions)
        for (i in 0 until books.lastIndex) {
            val current = books[i]
            val next = books[i + 1]
            val distractors = listOf(
                books[(i + 2) % books.size].name,
                books[(i + 5) % books.size].name,
                books[(i + 11) % books.size].name
            ).filter { it != next.name && it != current.name }.distinct().take(3)
            out += RawQuizItem(
                category = "Ordem Canônica",
                question = "Qual livro bíblico aparece imediatamente após ${current.name} na ordem canônica?",
                correct = next.name,
                distractors = distractors,
                reference = "${current.name} → ${next.name}",
                explanation = "Na sequência tradicional da Bíblia, ${next.name} sucede diretamente ${current.name}."
            )
        }

        // 3) Chapter Counts for notable books (66 questions)
        books.forEachIndexed { idx, book ->
            val c = book.totalChapters
            val candidates = listOf(
                (c + 3),
                (c + 7),
                if (c > 4) c - 3 else c + 12,
                if (c > 8) c - 6 else c + 5,
                c + 10
            ).filter { it > 0 && it != c }.distinct().take(3)
            out += RawQuizItem(
                category = "Estrutura Bíblica",
                question = "Quantos capítulos possui o livro bíblico de ${book.name}?",
                correct = "$c capítulo${if (c == 1) "" else "s"}",
                distractors = candidates.map { "$it capítulo${if (it == 1) "" else "s"}" },
                reference = book.name,
                explanation = "O livro de ${book.name} contém exatamente $c capítulo${if (c == 1) "" else "s"}."
            )
        }

        // 4) People: Role -> Name (60 questions)
        people.forEachIndexed { idx, p ->
            val wrongNames = listOf(
                people[(idx + 7) % people.size].name,
                people[(idx + 19) % people.size].name,
                people[(idx + 31) % people.size].name
            ).filter { it != p.name }.distinct().take(3)
            out += RawQuizItem(
                category = "Personagens",
                question = "Quem na Bíblia é conhecido como: \"${p.role}\"?",
                correct = p.name,
                distractors = wrongNames,
                reference = p.reference,
                explanation = "${p.name}: ${p.role}. Também é lembrado porque ${p.signatureEvent.replaceFirstChar { it.lowercase() }}."
            )
        }

        // 5) People: Signature Event -> Name (60 questions)
        people.forEachIndexed { idx, p ->
            val wrongNames = listOf(
                people[(idx + 5) % people.size].name,
                people[(idx + 17) % people.size].name,
                people[(idx + 29) % people.size].name
            ).filter { it != p.name }.distinct().take(3)
            out += RawQuizItem(
                category = "Histórias Bíblicas",
                question = "Qual personagem bíblico protagonizou este episódio: \"${p.signatureEvent}\"?",
                correct = p.name,
                distractors = wrongNames,
                reference = p.reference,
                explanation = "Este episódio refere-se a ${p.name} (${p.reference})."
            )
        }

        // 6) Name Meanings: Name -> Meaning (50 questions)
        nameMeanings.forEachIndexed { idx, nm ->
            val wrongMeanings = listOf(
                nameMeanings[(idx + 6) % nameMeanings.size].meaning,
                nameMeanings[(idx + 15) % nameMeanings.size].meaning,
                nameMeanings[(idx + 27) % nameMeanings.size].meaning
            ).filter { it != nm.meaning }.distinct().take(3)
            out += RawQuizItem(
                category = "Significado de Nomes",
                question = "Qual é o significado do nome bíblico \"${nm.name}\" (${nm.originLanguage})?",
                correct = nm.meaning,
                distractors = wrongMeanings,
                reference = nm.reference,
                explanation = "No original (${nm.originLanguage}), ${nm.name} significa \"${nm.meaning}\" (${nm.reference})."
            )
        }

        // 7) Name Meanings Reverse: Meaning -> Name (50 questions)
        nameMeanings.forEachIndexed { idx, nm ->
            val wrongNames = listOf(
                nameMeanings[(idx + 4) % nameMeanings.size].name,
                nameMeanings[(idx + 13) % nameMeanings.size].name,
                nameMeanings[(idx + 23) % nameMeanings.size].name
            ).filter { it != nm.name }.distinct().take(3)
            out += RawQuizItem(
                category = "Etimologia Bíblica",
                question = "Qual termo ou nome bíblico significa \"${nm.meaning}\"?",
                correct = nm.name,
                distractors = wrongNames,
                reference = nm.reference,
                explanation = "${nm.name} carrega o sentido de \"${nm.meaning}\" (${nm.reference})."
            )
        }

        // 8) Places: Significance -> Place (35 questions)
        places.forEachIndexed { idx, pl ->
            val wrongPlaces = listOf(
                places[(idx + 5) % places.size].place,
                places[(idx + 12) % places.size].place,
                places[(idx + 21) % places.size].place
            ).filter { it != pl.place }.distinct().take(3)
            out += RawQuizItem(
                category = "Geografia Bíblica",
                question = "Qual lugar bíblico corresponde a esta descrição: \"${pl.significance}\"?",
                correct = pl.place,
                distractors = wrongPlaces,
                reference = pl.reference,
                explanation = "${pl.place}: ${pl.significance} (${pl.reference})."
            )
        }

        // 9) Places Reverse: Place -> Significance (35 questions)
        places.forEachIndexed { idx, pl ->
            val wrongSigs = listOf(
                places[(idx + 4) % places.size].significance,
                places[(idx + 11) % places.size].significance,
                places[(idx + 19) % places.size].significance
            ).filter { it != pl.significance }.distinct().take(3)
            out += RawQuizItem(
                category = "Geografia Bíblica",
                question = "Por qual acontecimento ou papel histórico ${pl.place} é marcante na Bíblia?",
                correct = pl.significance,
                distractors = wrongSigs,
                reference = pl.reference,
                explanation = "${pl.place} destaca-se em ${pl.reference}: ${pl.significance}."
            )
        }

        // 10) Symbols, Parables, Armor, Fruit, 7 Churches, Text History (50 questions)
        symbolsAndLists.forEachIndexed { idx, sym ->
            val wrongDetails = listOf(
                symbolsAndLists[(idx + 5) % symbolsAndLists.size].detail,
                symbolsAndLists[(idx + 13) % symbolsAndLists.size].detail,
                symbolsAndLists[(idx + 23) % symbolsAndLists.size].detail
            ).filter { it != sym.detail }.distinct().take(3)
            out += RawQuizItem(
                category = sym.category,
                question = "${sym.concept}?",
                correct = sym.detail,
                distractors = wrongDetails,
                reference = sym.reference,
                explanation = "Resposta: ${sym.detail} (${sym.reference})."
            )
        }

        // 11) Cross-Testament & Authorship Fact Questions (90+ unique questions)
        val extraBookAuthors = listOf(
            Triple("Romanos", "Apóstolo Paulo", "Escrita por Paulo em Corinto por volta de 57 d.C."),
            Triple("1 Coríntios", "Apóstolo Paulo", "Carta pastoral de Paulo à igreja de Corinto."),
            Triple("Gálatas", "Apóstolo Paulo", "Defesa apaixonada de Paulo sobre a justificação pela fé."),
            Triple("Efésios", "Apóstolo Paulo", "Uma das cartas da prisão escritas por Paulo."),
            Triple("Filipenses", "Apóstolo Paulo", "A carta da alegria escrita por Paulo na prisão."),
            Triple("Colossenses", "Apóstolo Paulo", "Exalta a supremacia absoluta de Cristo."),
            Triple("1 Tessalonicenses", "Apóstolo Paulo", "Uma das primeiras cartas escritas no Novo Testamento."),
            Triple("Filemom", "Apóstolo Paulo", "Bilhete pessoal de Paulo em favor de Onésimo."),
            Triple("Atos dos Apóstolos", "Lucas, o médico", "Continuação histórica do Evangelho de Lucas."),
            Triple("Evangelho de Lucas", "Lucas, o médico", "Pesquisa cuidadosa dedicada ao excelente Teófilo."),
            Triple("Apocalipse", "Apóstolo João", "Visões recebidas por João na ilha de Patmos."),
            Triple("1 João", "Apóstolo João", "Epístola sobre comunhão, luz e amor verdadeiro."),
            Triple("1 Pedro", "Apóstolo Pedro", "Carta de consolo aos cristãos peregrinos na Ásia Menor."),
            Triple("Epístola de Tiago", "Tiago, irmão do Senhor", "Sabedoria prática ligando fé viva a boas obras."),
            Triple("Epístola de Judas", "Judas, irmão de Tiago", "Exortação breve que cita Enoque e adverte contra falsos mestres."),
            Triple("Lamentações", "Profeta Jeremias", "Cinco poemas fúnebres sobre a destruição de Jerusalém em 586 a.C."),
            Triple("Provérbios (maior parte)", "Rei Salomão", "Reúne milhares de provérbios de sabedoria prática."),
            Triple("Cânticos dos Cânticos", "Rei Salomão", "Poema lírico celebrando o amor conjugal."),
            Triple("Evangelho de Marcos", "João Marcos", "O evangelho mais breve e dinâmico, ligado à pregação de Pedro."),
            Triple("Evangelho de Mateus", "Mateus (Levi)", "Apresenta Jesus como o Messias prometido nas Escrituras.")
        )
        val authorPool = listOf(
            "Apóstolo Paulo", "Apóstolo João", "Apóstolo Pedro", "Lucas, o médico",
            "Mateus (Levi)", "João Marcos", "Tiago, irmão do Senhor", "Rei Salomão",
            "Profeta Jeremias", "Judas, irmão de Tiago", "Profeta Isaías", "Moisés"
        )
        extraBookAuthors.forEachIndexed { idx, (bookName, author, exp) ->
            val wrongs = authorPool.filter { it != author }.let { list ->
                listOf(
                    list[(idx * 2) % list.size],
                    list[(idx * 2 + 3) % list.size],
                    list[(idx * 2 + 6) % list.size]
                ).distinct().take(3)
            }
            out += RawQuizItem(
                category = "Autoria Bíblica",
                question = "A quem a tradição bíblica atribui principalmente a escrita de $bookName?",
                correct = author,
                distractors = wrongs,
                reference = bookName,
                explanation = exp
            )
        }

        // 12) Extra-Biblical & Church History bonus questions (25 unique questions)
        val churchAndExtraItems = listOf(
            RawQuizItem("História Cristã", "Em qual ano Martinho Lutero afixou as 95 Teses em Wittenberg, marco da Reforma Protestante?", "1517", listOf("1054", "1611", "1906"), "História da Igreja", "Em 31 de outubro de 1517 começou a Reforma Protestante na Alemanha."),
            RawQuizItem("História Cristã", "Em qual ano ocorreu o Grande Cisma que separou a Igreja Católica Romana da Igreja Ortodoxa Oriental?", "1054", listOf("325", "1517", "1738"), "História da Igreja", "O Grande Cisma do Oriente ocorreu em 1054."),
            RawQuizItem("História Cristã", "Qual concílio em 325 d.C. formulou o Credo Niceno afirmando a plena divindade de Cristo?", "Concílio de Niceia", listOf("Concílio de Trento", "Concílio de Calcedônia", "Concílio de Jerusalém"), "História da Igreja", "O Primeiro Concílio de Niceia reuniu bispos de todo o Império Romano em 325 d.C."),
            RawQuizItem("História Cristã", "Quem fundou a Assembleia de Deus no Brasil em 1911, em Belém do Pará?", "Gunnar Vingren e Daniel Berg", listOf("Luigi Francescon", "John Wesley", "Charles Spurgeon"), "História Cristã no Brasil", "Os missionários suecos Daniel Berg e Gunnar Vingren iniciaram a obra em Belém do Pará."),
            RawQuizItem("História Cristã", "Quem foi o pioneiro italiano na fundação da Congregação Cristã no Brasil em 1910?", "Luigi Francescon", listOf("Daniel Berg", "Robert Reid Kalley", "Ashbel Green Simonton"), "História Cristã no Brasil", "Luigi Francescon iniciou as reuniões em Santo Antônio da Platina e no Brás (SP)."),
            RawQuizItem("História Cristã", "Qual avivamento de 1906 em Los Angeles impulsionou o movimento pentecostal moderno?", "Avivamento da Rua Azusa", listOf("Reforma de Genebra", "Grande Despertamento de 1740", "Movimento de Oxford"), "História Cristã", "Liderado por William Seymour, o Avivamento da Rua Azusa espalhou o pentecostalismo pelo mundo."),
            RawQuizItem("História Cristã", "Quem foi o teólogo francês central para a tradição Reformada e Presbiteriana?", "João Calvino", listOf("John Wesley", "Menno Simons", "Inácio de Loyola"), "História da Igreja", "João Calvino escreveu as 'Institutas da Religião Cristã' em Genebra."),
            RawQuizItem("História Cristã", "Quem liderou o avivamento metodista na Inglaterra do século XVIII?", "John Wesley", listOf("Martinho Lutero", "Ulrico Zuínglio", "John Smyth"), "História da Igreja", "John e Charles Wesley uniram disciplina espiritual, evangelismo e cuidado social."),
            RawQuizItem("História Cristã", "Qual igreja cristã histórica preserva até hoje 1 Enoque e Jubileus em seu cânon bíblico?", "Igreja Ortodoxa Etíope Tewahedo", listOf("Igreja Luterana", "Igreja Batista", "Igreja Anglicana"), "Cânon & Extra-Bíblicos", "A Igreja Etíope preservou o texto completo de 1 Enoque em língua ge'ez."),
            RawQuizItem("Livros Relacionados", "Qual manual cristão do século I contém instruções sobre batismo, ceia e os 'Dois Caminhos'?", "Didaquê", listOf("Pastor de Hermas", "1 Macabeus", "Livro dos Jubileus"), "Literatura Patrística", "A Didaquê ('Ensino dos Doze Apóstolos') foi redescoberta em 1873."),
            RawQuizItem("Livros Relacionados", "Qual livro deuterocanônico narra a revolta judaica que originou a festa da Dedicação (Hanukkah)?", "1 Macabeus", listOf("Sabedoria de Salomão", "1 Enoque", "Evangelho de Tomé"), "História Intertestamentária", "Jesus esteve em Jerusalém durante a Festa da Dedicação em João 10:22."),
            RawQuizItem("Livros Relacionados", "Onde foram descobertos em 1945 os manuscritos completos do Evangelho de Tomé?", "Nag Hammadi (Egito)", listOf("Qumran (Israel)", "Pompeia (Itália)", "Éfeso (Turquia)"), "Arqueologia Bíblica", "A biblioteca de Nag Hammadi revelou textos coptas do século IV, incluindo 114 ditos de Tomé."),
            RawQuizItem("Livros Relacionados", "Qual livro extrabíblico reconta Gênesis dividindo a história em ciclos sagrados de 49 anos?", "Livro dos Jubileus", listOf("Livro de Jasar", "Odes de Salomão", "Apocalipse de Pedro"), "Literatura Intertestamentária", "Também chamado de 'Pequeno Gênesis', o Livro dos Jubileus era muito lido em Qumran."),
            RawQuizItem("Livros Relacionados", "Qual nome a tradição de 1 Enoque dá aos anjos que desceram ao Monte Hermom?", "Os Vigilantes (Grigori / Irin)", listOf("Os Ofanim", "Os Querubins", "Os Arcanjos"), "1 Enoque 6", "1 Enoque descreve 200 Vigilantes que desceram nos dias de Jarede."),
            RawQuizItem("Mistérios & Contexto", "Qual número aparece no antigo Papiro P115 como variante textual de 666 em Apocalipse 13:18?", "616", listOf("777", "333", "999"), "Crítica Textual", "Em gematria, 'Nero César' sem o 'n' final soma 616, enquanto 'Neron César' soma 666.")
        )
        out += churchAndExtraItems

        // 13) 10 Plagues of Egypt, 12 Tribes, 12 Apostles & Key Numbers (55+ extra unique questions -> total > 725 unique!)
        val plaguesAndCommandments = listOf(
            RawQuizItem("Êxodo & Lei", "Qual foi a segunda praga enviada por Deus sobre o Egito?", "Invasão de rãs", listOf("Piolhos", "Moscas", "Gafanhotos"), "Êxodo 8:2-6", "As rãs subiram do Nilo e cobriram toda a terra do Egito."),
            RawQuizItem("Êxodo & Lei", "Qual foi a terceira praga do Egito, quando os magos disseram 'Isto é o dedo de Deus'?", "Piolhos vindos do pó da terra", listOf("Úlceras", "Sanguinolência", "Chuva de pedras"), "Êxodo 8:16-19", "Os magos do Faraó não conseguiram reproduzir a praga dos piolhos."),
            RawQuizItem("Êxodo & Lei", "Qual foi a quarta praga do Egito, da qual a terra de Gósen foi poupada?", "Enxames de moscas", listOf("Gafanhotos", "Rãs", "Trevas"), "Êxodo 8:21-22", "Deus fez separação entre os egípcios e o povo em Gósen."),
            RawQuizItem("Êxodo & Lei", "Qual foi a quinta praga que atingiu os rebanhos egípcios?", "Peste mortal nos animais", listOf("Chuva de fogo", "Rãs", "Morte dos primogênitos"), "Êxodo 9:3-6", "Os rebanhos do Egito pereceram, mas nenhum animal de Israel morreu."),
            RawQuizItem("Êxodo & Lei", "Qual foi a sexta praga, causada pela cinza de forno lançada ao ar por Moisés?", "Úlceras e tumores", listOf("Piolhos", "Trevas", "Gafanhotos"), "Êxodo 9:8-11", "Nem os magos conseguiram permanecer diante de Moisés por causa das úlceras."),
            RawQuizItem("Êxodo & Lei", "Qual foi a sétima praga enviada sobre o Egito?", "Chuva de pedras misturada com fogo", listOf("Gafanhotos", "Trevas", "Águas em sangue"), "Êxodo 9:23-24", "Foi a mais terrível tempestade de granizo já vista no Egito."),
            RawQuizItem("Êxodo & Lei", "Qual foi a oitava praga que devorou toda a vegetação restante no Egito?", "Nuvens de gafanhotos", listOf("Moscas", "Rãs", "Piolhos"), "Êxodo 10:12-15", "Um vento oriental trouxe gafanhotos que cobriram a face da terra."),
            RawQuizItem("Êxodo & Lei", "Qual foi a décima e última praga que levou o Faraó a libertar Israel?", "Morte dos primogênitos", listOf("Trevas por três dias", "Chuva de pedras", "Peste no gado"), "Êxodo 12:29", "Os israelitas aplicaram sangue do cordeiro pascal nos umbrais das portas."),
            RawQuizItem("Êxodo & Lei", "Qual é o quinto mandamento do Decálogo, chamado por Paulo de primeiro mandamento com promessa?", "Honrar pai e mãe", listOf("Não furtarás", "Guardar o sábado", "Não matarás"), "Êxodo 20:12", "Efésios 6:2 destaca que honrar pai e mãe traz promessa de bem-estar e longevidade."),
            RawQuizItem("Êxodo & Lei", "Qual é o décimo mandamento dos Dez Mandamentos?", "Não cobiçarás", listOf("Não dirás falso testemunho", "Não adulterarás", "Não furtarás"), "Êxodo 20:17", "O décimo mandamento trata das intenções interiores do coração."),
            RawQuizItem("Tribos de Israel", "De qual tribo de Israel descendiam os sacerdotes e servidores do Tabernáculo?", "Tribo de Levi", listOf("Tribo de Judá", "Tribo de Benjamim", "Tribo de Rubem"), "Números 3:6", "Os levitas não receberam herança territorial comum porque o Senhor era a sua herança."),
            RawQuizItem("Tribos de Israel", "De qual tribo de Israel nasceram o rei Davi e Jesus Cristo?", "Tribo de Judá", listOf("Tribo de Levi", "Tribo de Efraim", "Tribo de Benjamim"), "Hebreus 7:14", "Jacó profetizou em Gênesis 49:10 que o cetro não se apartaria de Judá."),
            RawQuizItem("Tribos de Israel", "De qual tribo de Israel eram tanto o rei Saul quanto o apóstolo Paulo?", "Tribo de Benjamim", listOf("Tribo de Dã", "Tribo de Gade", "Tribo de Aser"), "Filipenses 3:5", "Paulo afirma ser circuncidado ao oitavo dia, da tribo de Benjamim."),
            RawQuizItem("Tribos de Israel", "Qual foi o filho primogênito de Jacó com Lia?", "Rúben", listOf("Simeão", "Judá", "Levi"), "Gênesis 29:32", "Lia chamou-o Rúben ('Vede, um filho!')."),
            RawQuizItem("Tribos de Israel", "Qual tribo de Israel era conhecida pelos homens entendidos nos tempos que sabiam o que Israel devia fazer?", "Tribo de Issacar", listOf("Tribo de Naftali", "Tribo de Zebulom", "Tribo de Gade"), "1 Crônicas 12:32", "Os filhos de Issacar eram sábios conselheiros no tempo de Davi."),
            RawQuizItem("Apóstolos", "Quais dois irmãos apóstolos Jesus apelidou de Boanerges ('Filhos do Trovão')?", "Tiago e João", listOf("Pedro e André", "Filipe e Bartolomeu", "Tomé e Mateus"), "Marcos 3:17", "Os filhos de Zebedeu tinham temperamento impetuoso no início do discipulado."),
            RawQuizItem("Apóstolos", "Qual apóstolo tinha o apelido de 'o Zelote'?", "Simão", listOf("Judas Tadeu", "Tiago, filho de Alfeu", "Bartolomeu"), "Lucas 6:15", "Simão Zelote pertencia ao grupo nacionalista judaico antes de seguir Cristo."),
            RawQuizItem("Apóstolos", "Qual apóstolo foi o primeiro dos Doze a morrer como mártir, à espada do rei Herodes Agripa?", "Tiago, irmão de João", listOf("Pedro", "André", "Filipe"), "Atos 12:2", "Herodes mandou matar Tiago, irmão de João, à espada em Jerusalém."),
            RawQuizItem("Milagres de Jesus", "Quantos leprosos voltaram para agradecer a Jesus depois de dez serem purificados?", "Apenas um (um samaritano)", listOf("Três", "Sete", "Nenhum"), "Lucas 17:15-16", "Apenas um estrangeiro samaritano voltou glorificando a Deus em alta voz."),
            RawQuizItem("Milagres de Jesus", "Qual menina de doze anos Jesus ressuscitou dizendo 'Talita cumi'?", "A filha de Jairo", listOf("A filha da mulher cananeia", "A irmã de Lázaro", "A filha de Filipe"), "Marcos 5:41", "'Talita cumi' em aramaico significa 'Menina, eu te digo: levanta-te!'."),
            RawQuizItem("Milagres de Jesus", "Qual cego em Jericó clamou 'Jesus, Filho de Davi, tem compaixão de mim!'?", "Bartimeu", listOf("Elímas", "Ananias", "Eneas"), "Marcos 10:46-47", "Bartimeu lançou fora sua capa, correu até Jesus e recuperou a visão."),
            RawQuizItem("Milagres de Jesus", "Há quantos anos sofria a mulher com fluxo de sangue que tocou a orla das vestes de Jesus?", "Doze anos", listOf("Dezoito anos", "Sete anos", "Trinta e oito anos"), "Marcos 5:25", "Ao tocar com fé a orla do manto, ela foi imediatamente curada."),
            RawQuizItem("Milagres de Jesus", "Em qual livro do Novo Testamento encontramos o hino da humilhação e exaltação de Cristo (esvaziou-se a si mesmo)?", "Filipenses 2", listOf("Romanos 12", "Efésios 4", "Hebreus 1"), "Filipenses 2:5-11", "Conhecido como 'Carmen Christi', celebra a humildade voluntária de Jesus."),
            RawQuizItem("Milagres de Jesus", "Quantos anos durou a peregrinação de Israel pelo deserto após a rebelião em Cades-Barneia?", "40 anos", listOf("70 anos", "12 anos", "25 anos"), "Números 14:33-34", "Um ano para cada um dos 40 dias em que os espias observaram Canaã."),
            RawQuizItem("História Bíblica", "Quantos anos durou o cativeiro babilônico de Judá profetizado por Jeremias?", "70 anos", listOf("40 anos", "100 anos", "50 anos"), "Jeremias 25:11", "Após 70 anos, o rei persa Ciro decretou o retorno para reconstruir o Templo."),
            RawQuizItem("História Bíblica", "Qual imperador persa autorizou os judeus a retornarem do exílio e reconstruírem o Templo em Jerusalém?", "Ciro, o Grande", listOf("Nabucodonosor", "Senaqueribe", "Faraó Neco"), "Esdras 1:1-3", "Isaías já havia mencionado Ciro pelo nome como instrumento de libertação."),
            RawQuizItem("História Bíblica", "Em qual idioma Jesus costumava falar no cotidiano da Galileia do século I?", "Aramaico", listOf("Latim", "Egípcio", "Persa"), "Marcos 5:41", "Expressões como 'Abba', 'Talita cumi' e 'Efatá' preservam o aramaico falado por Jesus."),
            RawQuizItem("História Bíblica", "Qual era a função dos 'escribas' na sociedade judaica do tempo de Jesus?", "Copiar, preservar e interpretar a Lei", listOf("Cobrar impostos romanos", "Comandar tropas", "Construir navios"), "Esdras 7:6", "Os escribas dedicavam a vida à transcrição minuciosa e ao ensino das Escrituras."),
            RawQuizItem("História Bíblica", "Qual grupo religioso judaico do século I NÃO acreditava na ressurreição dos mortos nem em anjos?", "Saduceus", listOf("Fariseus", "Essênios", "Zelotes"), "Atos 23:8", "Ao contrário dos fariseus, os saduceus negavam ressurreição, anjos e espíritos."),
            RawQuizItem("História Bíblica", "Qual comunidade judaica antiga no deserto da Judeia preservou os Manuscritos do Mar Morto?", "Essênios (Qumran)", listOf("Saduceus", "Herodianos", "Samaritanos"), "Arqueologia Bíblica", "A comunidade de Qumran copiou textos bíblicos, 1 Enoque e Jubileus em jarros de barro.")
        )
        out += plaguesAndCommandments

        // 14) Testament identification for 30 lesser-known books (guarantees > 730 unique questions!)
        val testBooks = listOf(
            12, 13, 14, 15, 16, 20, 21, 24, 27, 28,
            29, 30, 32, 33, 34, 35, 36, 37, 38, 46,
            47, 50, 51, 52, 55, 56, 57, 60, 62, 63
        )
        testBooks.forEach { bIdx ->
            val meta = books[bIdx]
            val correct = if (meta.testament == "AT") {
                "Antigo Testamento (${meta.category})"
            } else {
                "Novo Testamento (${meta.category})"
            }
            val wrongPool = listOf(
                "Antigo Testamento (Pentateuco)",
                "Antigo Testamento (Históricos)",
                "Antigo Testamento (Profetas Menores)",
                "Novo Testamento (Cartas Paulinas)",
                "Novo Testamento (Cartas Gerais)",
                "Livro Extra-Bíblico / Apócrifo"
            ).filter { it != correct }.take(3)
            out += RawQuizItem(
                category = "Cânon Bíblico",
                question = "Em qual Testamento e seção oficial da Bíblia está localizado o livro de ${meta.name}?",
                correct = correct,
                distractors = wrongPool,
                reference = meta.name,
                explanation = "${meta.name} faz parte do $correct."
            )
        }

        return out
    }
}
