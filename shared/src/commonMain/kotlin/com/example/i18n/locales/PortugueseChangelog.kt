/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.i18n.locales

import com.example.i18n.ChangelogStrings
import com.example.i18n.LocalizedReleaseHighlight
import com.example.i18n.LocalizedReleaseStrings
import com.example.i18n.ReleaseBadgeKind

/**
 * Portuguese release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val PortugueseChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Notas de Lançamento",
        screenSubtitle = "Novidades e melhorias no PlantHub",
        dialogTitle = "Registro de Versões",
        dialogSubtitle = "Histórico & atualizações de arquitetura",
        closeButton = "Fechar Registro",
        architectureHeader = "Arquitetura",
        statusCurrent = "ATUAL",
        statusStable = "ESTÁVEL",
        statusFoundation = "BASE",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Modo Adaptativo Automático para Tablet e Dobrável, Dobradiça Segura e Multicoluna",
                date = "Dezembro de 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Motor Adaptativo Automático sem Alternadores",
                        description = "Adicionado AdaptiveWindowSpec KMP integrado ao Jetpack WindowManager WindowInfoTracker para alternar automaticamente entre layouts Compact, Medium (>= 600dp), Expanded (>= 840dp), Book e Tabletop sem configurações manuais."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Frota de Plantas e Rastreador Lado a Lado",
                        description = "Exibe lista e rastreador lado a lado em tablets e dobráveis Book, oculta seletores duplicados, aplica 2 colunas em telas Medium e divide controles na dobra Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cofre de Fotos, Ajustes e Idiomas Multicoluna",
                        description = "Grades responsivas de 2 e 3 colunas no Cofre com métricas lado a lado, Ajustes em duas colunas equilibradas e grade expandida para idiomas e Lightbox."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barra Flutuante Segura, Inversão RTL e Quebra de Pílulas",
                        description = "Barra inferior alargada e dividida na dobradiça vertical, painéis Book invertidos em RTL, fallback FlowRow para pílulas estreitas e proteção de dobra no tour e bloqueio biométrico."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correções de Layout e Suíte de Testes",
                        description = "Corrigida referência de postura em Ajustes, fechamentos de blocos e espaçamento das abas Book, validados pelos novos testes AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Frota + Rastreador Paralelos • Cofre & Ajustes Multicoluna • RTL Dobrável • Versão 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Localização em 28 idiomas, RTL real, bloqueio biométrico e pílulas sem borda externa",
                date = "Dezembro de 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Localização completa em 28 idiomas",
                        description = "Todas as telas, notificações, chip ao vivo, tour, privacidade e changelog traduzidos em 28 idiomas com detecção automática, ordenação local e formatos 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "RTL real ponta a ponta e proteção cursiva",
                        description = "Sincronização ao vivo para árabe e persa, medidores e gráficos espelhados, isolamento Bidi para telemetria mista e ícone de play universal preservado."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bloqueio biométrico do app e cofre de fotos",
                        description = "Proteção por digital, rosto ou senha do dispositivo para o cofre de fotos e todo o app, com bloqueio automático em segundo plano e escudo FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Seletores em pílula elásticos sem barreira externa",
                        description = "Tema, Monet, Alertas e Chip ao Vivo agora usam pílulas arredondadas com mola e transição de cor, sem a borda externa para um visual mais limpo."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Limpeza de versão estável e permissões automáticas",
                        description = "Removidos alertas de teste Beta e plantas iniciais para um começo vazio limpo, solicitando permissão de notificação automaticamente ao ativar alertas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correções, comentários e segredos discretos",
                        description = "Corrigidas condições de corrida ao fechar o banco e toques em gráficos RTL, documentação ampliada e alguns segredinhos escondidos discretamente nos bastidores."
                    )
                ),
                architecturalSummary = "i18n KMP 28 idiomas • RTL Real & Bidi • BiometricPrompt & FLAG_SECURE • Pílulas M3 sem borda • Início limpo • Versão 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Edição de Emergência, Desempenho Completo & Estabilidade",
                date = "Novembro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Edição de Emergência no Rastreador",
                        description = "Substituiu o botão Compartilhar por uma confirmação em duas etapas Material 3 Expressive para ajustar Identificador, Genética e Dia sem perder registros ou fotos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Restauração em Lote",
                        description = "Ativado Write-Ahead Logging e cache em memória no Room, transações atômicas JSON/CSV/ZIP e backups automáticos gravados com arquivos temporários .tmp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ticker Sob Demanda & UI Isolada",
                        description = "O ticker de 1 segundo não acorda coroutines quando não há ciclos ativos e LivePhotoperiodSection isola recomposições."
                    ),
                    LocalizedReleaseHighlight(
                        title = "E/S em Segundo Plano & Fotos Otimizadas",
                        description = "Importações, verificações e exportações movidas para threads em segundo plano com decodificação dimensionada das miniaturas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Formatadores em Cache & Buffers de Canvas",
                        description = "Formatadores ThreadLocal (NSDateFormatter no iOS), matriz limitada à janela e reutilização de Path/PathEffect."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correções & Polimento Discreto",
                        description = "Corrigida falha NoSuchMethodError em FlowRow dos Ajustes, layout refinado e escondido discretamente sob o capô um pequeno segredo visual ciente do sistema."
                    )
                ),
                architecturalSummary = "Edição Emergência • SQLite WAL & Batch TX • Ticker Sob Demanda • Coil Otimizado • Formatadores em Cache • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Arquitetura KMP, Auditoria de Segurança, Licença MIT & Polimento",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Núcleo Kotlin Multiplatform (KMP) & Compose Multiplatform",
                        description = "Room SQLite (BundledSQLiteDriver), modelos e UI compartilhada migrados para :shared visando Android, Desktop e iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tour Reformulado & Alinhamento Limpo",
                        description = "Tour guiado com cartões objetivos e seções separadas de Guia Simples e Detalhes Técnicos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Documentação Técnica no Código",
                        description = "Comentários KDoc detalhando timers módulo 24h, compensação de época e consultas de 48h."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verificação 100% Offline & Licença MIT",
                        description = "Auditoria confirmando zero permissões de rede, zero telemetria e licença MIT oficial."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Modo Escuro Alto Contraste & Monet",
                        description = "Contêineres de alto contraste (#261900 / #00210B) no Cofre e nos estágios."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Tour Reformulado • KDoc Técnico • Contraste Monet AAA • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Tour Interativo, Central Exportar/Importar & Alto Contraste",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Backup ZIP Completo com Fotos HD",
                        description = "Exporte e restaure o banco completo com fotos originais em arquivos .zip portáteis."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Detecção Universal de CSV",
                        description = "Identifica tabelas CSV independentes e normaliza cabeçalhos e vínculos de plantas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Carrossel Inicial Interativo",
                        description = "Tour passo a passo reutilizável a qualquer momento pelos Ajustes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Jardim Limpo na Primeira Abertura",
                        description = "Sem plantas de exemplo pré-carregadas, com botão direto para adicionar a primeira planta."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Central Retrátil Exportar/Importar",
                        description = "Unificou backups manuais e ZIP em um único cartão animado."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Refinamento do Perfil de Cultivar",
                        description = "Ícones em ordem alfabética, lista segmentada de substratos e botão Cancelar em pílula vermelha."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Contraste Melhorado Dark & Monet",
                        description = "Leitura aprimorada na barra flutuante, Cofre e diálogo de estágios."
                    )
                ),
                architecturalSummary = "ZIP com Fotos HD • Detecção CSV • Carrossel de Tour • Central Retrátil • Alto Contraste"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Motor de Importação JSON & CSV Multi-Tabelas",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Botões de Importação Manual",
                        description = "Linha dedicada em Ajustes para Importar JSON e Importar CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Detecção CSV Multi-Tabelas",
                        description = "Analisa seções # TABLE e arquivos CSV individuais."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Compatibilidade Multi-Esquema JSON",
                        description = "Aceita diferentes nomes de chaves e objetos encapsulados."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vínculo Automático de Chaves Estrangeiras",
                        description = "Preserva 100% dos registros ligando IDs órfãos à primeira cultivar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Marcadores Botânicos Resilientes",
                        description = "Exibe cartões completos mesmo se a foto original estiver ausente."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Prévia Segura Antes da Restauração",
                        description = "Mostra contagem exata de registros antes de substituir o banco."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Expansão Imediata do Histórico",
                        description = "Ativa automaticamente a visualização completa após importar."
                    )
                ),
                architecturalSummary = "Importação JSON & CSV • Seletor SAF • Remapeamento de IDs • Prévia Segura"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Grupos M3 Expressive & Serviço em Segundo Plano",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Grupos de Botões Conectados M3 Expressive",
                        description = "Contêiner com borda, divisores internos e morphing animado ao pressionar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Serviço Contínuo do Chip ao Vivo",
                        description = "LightCycleTickerService atualiza a contagem regressiva Android 16 sem congelar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Grupos Unificados nos Ajustes",
                        description = "Alertas e chip convertidos em grupos conectados padronizados."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Seletor de Estágio Compacto",
                        description = "Linhas em pílula com emblemas de fotoperíodo."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ações Rápidas Refinadas",
                        description = "Cartões compactos com cantos arredondados."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Diálogos e Botões Arredondados",
                        description = "Estilo consistente CircleShape em todos os diálogos."
                    )
                ),
                architecturalSummary = "Grupos M3 Expressive • LightCycleTickerService • Diálogos Arredondados"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Alarmes Exatos",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ProgressStyle Ondulado Android 16",
                        description = "Notification.ProgressStyle (API 36) com segmentos de fase."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Grupos Conectados Material 3",
                        description = "Tema e Monet com animação física de seleção."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Controles Arredondados no Rastreador",
                        description = "Botões de timer e chips em formato de pílula."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Chip Sol & Lua com Contagem",
                        description = "Ícones claros de dia e noite na barra de status."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Transições Exatas via AlarmManager",
                        description = "Alternância precisa de fase sem contagens negativas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Notificações Compactas de Uma Linha",
                        description = "Alertas de 48h e manutenção limpos e diretos."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager Exato • Chip Sol/Lua"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Chip, Exportação DB, Pausa de Manutenção & Estágios",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Notificação e Chip Live Update",
                        description = "Contagem regressiva na barra de status e tela de bloqueio."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Exportação JSON & CSV",
                        description = "Backup completo do banco local via SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pausa Automática de Manutenção",
                        description = "Pausa o ciclo ao fim da fase escura para cuidados."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Alertas de Rega a Cada 48h",
                        description = "Monitoramento local do intervalo desde a última rega."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Histórico Diário por Padrão",
                        description = "Foco nos cuidados de hoje com opção de histórico completo."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Diálogo Seguro de Estágio",
                        description = "Evita alterações acidentais nos cartões."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Seletor Híbrido de Substrato",
                        description = "Lista padrão com suporte a receitas personalizadas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Seletor de Hora Material 3",
                        description = "TimePicker moderno para horário de iluminação."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Curva de Dias Decorridos",
                        description = "Análise visual interativa no Cofre de Fotos."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • Exportadores SAF • Pausa Manutenção • Alertas 48h"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Câmera Privada, Trava de 7 Dias & M3 Expressive",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Armazenamento Privado da Câmera",
                        description = "Fotos isoladas dentro da sandbox interna do app."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Registro Automático no Room",
                        description = "Vincula cada foto a planta, data, estágio e altura."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Comparação de Marcos de 7 Dias",
                        description = "Foco em marcos semanais após a primeira semana."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Redesign M3 Expressive",
                        description = "Ajustes e Cofre renovados."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Preservação em Atualizações",
                        description = "Suas cultivares são mantidas ao atualizar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "FAB Câmera Expansível",
                        description = "Botão único para anexar ou fotografar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Acordeão de Privacidade",
                        description = "Destaques expansíveis e termo completo."
                    )
                ),
                architecturalSummary = "Sandbox Privada • Trava 7 Dias • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Ícone Botânico, Navegação Fluida & Formulários",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ícone Cannabis Material Symbols",
                        description = "Vetorial nativo compatível com ícones temáticos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barra Flutuante com Física de Mola",
                        description = "Transições suaves entre 4 abas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "FABs Elevados",
                        description = "Sem colisão com a barra de navegação."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Formulário de Cultivar Polido",
                        description = "Grade 2x2 e botões totalmente arredondados."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Notas de Versão Integradas",
                        description = "Acessíveis diretamente pelos Ajustes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Motor de Notificações & Persistência",
                        description = "Tema escuro e Monet salvos localmente."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Zero Dependências Externas"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Lançamento & UI Expressive",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Cofre Interativo de Fotos",
                        description = "Comparações semanais antes e depois."
                    ),
                    LocalizedReleaseHighlight(
                        title = "HUD do Ciclo de Luz",
                        description = "Cronômetros 18/6, 12/12 e 20/4 em tempo real."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Matriz de Cuidados GitHub",
                        description = "Grades visuais de 16 semanas, mensais e anuais."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Exportador de Relatório TXT",
                        description = "Compartilhe relatórios offline."
                    )
                ),
                architecturalSummary = "100% Local • Sem Nuvem • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Motor Fotoperíodo & Alertas",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Predefinições de Ciclo",
                        description = "Rotinas para Muda, Veg, Floração e Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Alarmes Locais Precisos",
                        description = "Alertas offline para água e luz."
                    )
                ),
                architecturalSummary = "Sincronizado com o relógio do sistema."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Fundação & Tema Monet",
                date = "Outubro 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Barra Flutuante",
                        description = "Uso confortável com uma mão."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cores Dinâmicas & Modo Escuro",
                        description = "Suporte completo ao Android 12+."
                    )
                ),
                architecturalSummary = "Superfícies planas contrastadas • Tipografia Material 3."
            )
        )
    )
}
