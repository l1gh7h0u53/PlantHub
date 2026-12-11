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
 * French release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val FrenchChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Notes de Version",
        screenSubtitle = "Nouveautés et améliorations dans PlantHub",
        dialogTitle = "Journal des Versions",
        dialogSubtitle = "Historique & évolutions architecturales",
        closeButton = "Fermer le Journal",
        architectureHeader = "Architecture",
        statusCurrent = "ACTUELLE",
        statusStable = "STABLE",
        statusFoundation = "FONDATION",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Mode Adaptatif Tablette & Pliable Automatique, Charnière Sûre & Multi-Colonnes",
                date = "Décembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Moteur Adaptatif Automatique sans Réglage",
                        description = "Ajout d'un moteur AdaptiveWindowSpec couplé à Jetpack WindowManager WindowInfoTracker pour activer automatiquement les dispositions Compact, Medium (>= 600dp), Expanded (>= 840dp), Book et Tabletop sans option manuelle."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flotte de Plantes & Suivi Lumineux Côte à Côte",
                        description = "Affiche la liste et le suivi lumineux côte à côte sur tablettes et pliables en mode Book, masque les puces redondantes, passe l'accueil Medium sur 2 colonnes et sépare proprement les contrôles en mode Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Coffre Photo, Paramètres & Langues Multi-Colonnes",
                        description = "Passage du Coffre Photo en grilles à 2 ou 3 colonnes avec analytiques élargies, réorganisation des Paramètres en deux colonnes équilibrées et grille multi-colonnes pour le sélecteur de langue."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barre Flottante Sûre, Inversion RTL & Retour à la Ligne",
                        description = "Élargissement et séparation de la barre flottante autour des charnières verticales, inversion RTL des volets Book, repli FlowRow pour les groupes de pilules et protection de l'accueil et du verrou biométrique."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correctifs Adaptatifs & Suite de Tests",
                        description = "Correction des propriétés de posture, des blocs de Paramètres et des espacements Book, le tout vérifié par les nouveaux tests unitaires et Robolectric d'AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Flotte + Suivi Parallèles • Coffre & Paramètres Multi-Colonnes • RTL Pliable • Version 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Localisation 28 langues, vrai RTL, verrou biométrique et boutons pilules épurés",
                date = "Décembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Suite complète en 28 langues",
                        description = "Chaque écran, notification, puce en direct, visite guidée, note de confidentialité et journal traduit en 28 langues avec détection locale, tri actif et formats 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Véritable RTL et respect des écritures cursives",
                        description = "Synchronisation système en arabe et persan, jauges et graphiques inversés, isolation Bidi des mesures mixtes et icône lecture universelle conservée."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verrouillage biométrique de l'app et du coffre",
                        description = "Protection par empreinte, reconnaissance faciale ou code appareil pour l'app et le coffre photo, avec reverrouillage en arrière-plan et écran FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Boutons pilules rebondissants sans bordure externe",
                        description = "Les sélecteurs Thème, Monet, Alertes et Puce en direct adoptent une animation à ressort fluide sans contour englobant pour alléger les paramètres."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nettoyage version stable et permissions auto",
                        description = "Suppression des alertes de test bêta et des plantes d'exemple pour un démarrage vierge, avec demande automatique de permission lors de l'activation."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correctifs, commentaires et clins d'œil cachés",
                        description = "Correction de fermetures SQLite concurrentes et du ciblage tactile RTL, documentation enrichie et quelques secrets glissés discrètement sous le capot."
                    )
                ),
                architecturalSummary = "i18n KMP 28 langues • Vrai RTL & Bidi • BiometricPrompt & FLAG_SECURE • Pilules M3 sans bordure • Démarrage vierge • Version 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Édition d'Urgence, Performance Complète & Stabilité",
                date = "Novembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Édition d'Urgence dans le Suivi",
                        description = "Remplacement du bouton Partager par une double confirmation Material 3 Expressive pour corriger l'identifiant, la variété et le compteur de jours sans effacer les soins ni les photos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Restauration par Lots",
                        description = "Activation du mode Write-Ahead Logging et du stockage temporaire en mémoire pour Room, transactions atomiques JSON/CSV/ZIP et sauvegardes automatiques via fichiers temporaires .tmp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Minuteur Zéro Gaspillage & UI Isolée",
                        description = "Le minuteur 1 seconde ne réveille aucune coroutine lorsque le jardin est inactif, les états sont évalués en mémoire et LivePhotoperiodSection est isolé des recompositions."
                    ),
                    LocalizedReleaseHighlight(
                        title = "E/S Hors Thread Principal & Miniatures Optimisées",
                        description = "Déplacement des imports photo, sauvegardes différées et flux export/import en arrière-plan avec décodage dimensionné des images du Coffre."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Formateurs en Cache, Matrices Bornées & Tampons Canvas",
                        description = "Formateurs de dates ThreadLocal (NSDateFormatter sur iOS), calcul de matrice borné à la fenêtre et réutilisation des tampons Path/PathEffect."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correctifs & Finitions Discrètes",
                        description = "Correction d'un crash NoSuchMethodError dans Settings FlowRow, affinage de la mise en page et ajout discret d'un petit secret visuel sensible au système sous le capot."
                    )
                ),
                architecturalSummary = "Édition d'Urgence • SQLite WAL & Transactions par Lots • Minuteur à la Demande • Décodage Coil Optimisé • Formateurs en Cache • App v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Architecture KMP, Audit de Sécurité, Licence MIT & Finitions",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Noyau Kotlin Multiplatform (KMP) & Compose Multiplatform",
                        description = "Migration de la base Room SQLite (BundledSQLiteDriver), des modèles, du moteur photopériode et des composants UI partagés dans :shared pour Android, Desktop et iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Visite Guidée Repensée & Alignement Propre",
                        description = "Refonte de la visite guidée avec cartes à puces claires, sections Guide Simple / Détails Techniques et meilleure répartition des en-têtes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Documentation Technique & Notes Mathématiques",
                        description = "Ajout de KDoc et explications détaillées dans les DAO Room, LightCycleEngine et PlantViewModel sur les minuteurs modulo 24h et index 48h."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vérification 100% Hors Ligne & Licence MIT",
                        description = "Audit confirmant zéro permission réseau, zéro télémétrie, bac à sable photo/SQLite strict et publication sous licence MIT."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mode Sombre Contraste Élevé & Monet",
                        description = "Conteneurs vifs à texte sombre très contrasté (#261900 / #00210B) sur les bannières du Coffre et les stades de croissance."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Visite Guidée Repensée • Documentation Technique • Contraste Monet AAA • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Visite Interactive, Hub Export/Import & Contraste Amélioré",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Sauvegarde ZIP Complète avec Photos HD",
                        description = "Exportez et restaurez la base complète avec les photos jalons en pleine résolution dans une archive .zip portable."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Détection Universelle CSV",
                        description = "Reconnaissance automatique des tableaux CSV autonomes, normalisation des en-têtes et liaison automatique au cultivar principal."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Carrousel d'Accueil Interactif",
                        description = "Visite multi-étapes expliquant photopériode, journaux, coffre photo et sauvegardes, rejouable à tout moment depuis les Paramètres."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Jardin Vierge au Premier Lancement",
                        description = "Suppression des plantes d'exemple automatiques au démarrage avec bouton centré « Ajouter une Plante »."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hub Export/Import Repliable",
                        description = "Regroupement des exports manuels, sauvegardes ZIP et restaurations dans une carte animée unique."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Améliorations de Création de Cultivar",
                        description = "Icônes botaniques classées par ordre alphabétique, liste de substrats M3 segmentée et bouton Annuler en pilule rouge."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Refonte du Contraste Sombre & Monet",
                        description = "Contraste renforcé sur la barre de navigation flottante, les cartes du Coffre et le sélecteur de stade."
                    )
                ),
                architecturalSummary = "ZIP avec Photos HD • Détection CSV Universelle • Carrousel d'Accueil • Hub Repliable • Contraste Sombre/Monet"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Moteur d'Importation JSON & CSV Multi-Tables",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Boutons d'Import Manuel dans les Paramètres",
                        description = "Ajout d'une rangée dédiée pour Importer JSON et Importer CSV directement sous les options d'export."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Détection Multi-Tables CSV",
                        description = "Analyse des sections # TABLE: PLANTS, CARE_LOGS, PHOTOS et REMINDER_SETTINGS ainsi que des CSV simples."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Compatibilité Multi-Schémas JSON",
                        description = "Prise en charge transparente des variantes careLogs/logs, photos/photoEntries et structures encapsulées."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Réassociation Automatique des Clés Étrangères",
                        description = "Préserve 100% des journaux et photos orphelins en les liant au premier cultivar restauré."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cartes Photo de Remplacement Résilientes",
                        description = "Affiche des cartes botaniques complètes même si le fichier image source n'est pas présent."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Aperçu de Sécurité Avant Restauration",
                        description = "Affiche le nombre exact de plantes, soins et photos détectés avant de remplacer la base locale."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Expansion Automatique de l'Historique",
                        description = "Bascule automatiquement le suivi sur tout l'historique après une restauration."
                    )
                ),
                architecturalSummary = "Import JSON & CSV Multi-Tables • Sélecteur SAF • Réassociation d'IDs • Aperçu Avant Restauration"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Groupes Connectés M3 Expressive & Service en Arrière-Plan",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Groupes de Boutons Connectés M3 Expressive",
                        description = "Conteneur à contour, séparateurs internes et morphing de forme animé entre rond et carré."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Service Continu de Puce de Minuteur",
                        description = "LightCycleTickerService maintient à jour le compte à rebours Android 16 sans figer à la fermeture."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Groupes Unifiés dans les Paramètres",
                        description = "Conversion des contrôles d'alertes et de puce en groupes de boutons connectés harmonisés."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sélecteur de Stade Compact",
                        description = "Lignes en pilule compactes avec badges horaires adjacents."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Actions de Soin Affinées",
                        description = "Tuiles ergonomiques aux contours arrondis 24dp/26dp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Boîtes de Dialogue & Boutons Arrondis",
                        description = "Uniformisation de tous les dialogues et boutons d'action en forme pilule CircleShape."
                    )
                ),
                architecturalSummary = "Groupes M3 Expressive • Service LightCycleTickerService • Dialogues Arrondis • Reprise Instantanée"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ProgressStyle Ondulé Android 16 & Alarmes Exactes",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Notification ProgressStyle Android 16",
                        description = "Intégration de Notification.ProgressStyle (API 36) avec segments de phase et repli standard."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Groupes de Boutons M3 Expressive",
                        description = "Thème et Monet regroupés avec physique de morphing au toucher."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Esthétique Entièrement Arrondie",
                        description = "Contrôles du minuteur et puces de matrice adoptant des formes pilules harmonieuses."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Puce Soleils & Lunes avec Compte à Rebours",
                        description = "Icônes Soleil et Lune associées au minuteur en direct dans la barre d'état."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Transitions Exactes par AlarmManager",
                        description = "LightCycleAlarmReceiver bascule les phases à la seconde exacte sans valeurs négatives."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Notifications Compactes sur Une Ligne",
                        description = "Alertes d'arrosage 48h et d'entretien épurées et lisibles d'un coup d'œil."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager Exact • Puce Soleil/Lune • Notifications Compactes"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Puce Live Update, Export DB, Pause Entretien & Sélecteur de Stade",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Notification Live Update & Puce d'État",
                        description = "Puce en direct Android 16 affichant le décompte et la phase sur l'écran de verrouillage."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Export JSON & CSV Complet",
                        description = "Exportez toute la base Room via le sélecteur système SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pause Automatique d'Entretien",
                        description = "Les cycles marquent une pause à la fin de la phase sombre pour inspecter les plantes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Alertes d'Hydratation 48h",
                        description = "Surveillance locale des délais depuis le dernier arrosage avec alertes testables."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Chronologie Filtrée au Jour Actuel",
                        description = "Le suivi affiche par défaut les soins du jour avec bascule vers tout l'historique."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sélecteur de Stade Sécurisé",
                        description = "Remplacement des puces accidentelles par une boîte de dialogue dédiée."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sélecteur de Substrat Hybride",
                        description = "Menu de substrats prédéfinis tout en autorisant la saisie personnalisée."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sélecteur d'Heure Material 3",
                        description = "Dialogue TimePicker complet pour l'heure d'allumage."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Courbe Interactive des Jours Écoulés",
                        description = "Carte analytique dépliable dans le Coffre avec inspection des jalons."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • Exportateurs SAF JSON/CSV • Pause Entretien • Rappels 48h"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Caméra Privée, Verrou 7 Jours & Refonte M3 Expressive",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Stockage Caméra Privé",
                        description = "Les photos restent strictement isolées dans le bac à sable de l'application."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Enregistrement Automatique en Base Room",
                        description = "Chaque capture est liée automatiquement au cultivar, au stade et au jour."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verrouillage par Jalons de 7 Jours",
                        description = "Affiche tous les clichés la première semaine puis met en valeur les jalons hebdomadaires."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Refonte M3 Expressive",
                        description = "Cartes Paramètres et Coffre repensées avec badges tonaux et indicateurs locaux."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Préservation Lors des Mises à Jour",
                        description = "Vos plantes personnalisées sont conservées lors de chaque mise à jour."
                    ),
                    LocalizedReleaseHighlight(
                        title = "FAB Caméra à Déploiement Rapide",
                        description = "Un seul bouton morphant pour joindre une photo ou capturer un cliché quotidien."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Accordéon de Confidentialité",
                        description = "Résumé dépliable dans les Paramètres et fenêtre complète de déclaration."
                    )
                ),
                architecturalSummary = "Bac à Sable Photo Privé • Verrou 7 Jours • SQLite Room Hors Ligne • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Icône Botanique Officielle, Navigation Fluide & Formulaires",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Icône Cannabis Material Symbols",
                        description = "Icône vectorielle native compatible avec les icônes thématiques Android 13+."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barre de Navigation Flottante",
                        description = "Physique à ressort dynamique sur 4 onglets ergonomiques."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Boutons d'Action Flottants Surélevés",
                        description = "Positionnement sans collision au-dessus de la barre de navigation."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Formulaire Cultivar Affiné",
                        description = "Grille 2x2 des stades de croissance et boutons entièrement arrondis."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Journal Intégré aux Paramètres",
                        description = "Notes de version accessibles directement dans les Paramètres."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Moteur de Notifications & Thème Persistant",
                        description = "Canal prioritaire dédié et sauvegarde des préférences d'apparence."
                    )
                ),
                architecturalSummary = "Base Room Hors Ligne • Material 3 Expressive • Zéro Dépendance Externe"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Lancement Production & Interface Expressive",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Coffre Photo Interactif",
                        description = "Capturez et comparez l'évolution hebdomadaire avant/après."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Jauge de Cycle Lumineux",
                        description = "Compte à rebours 18/6, 12/12 et 20/4 synchronisé sur l'horloge système."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Matrice d'Activité GitHub",
                        description = "Grilles 16 semaines, mensuelles et annuelles des soins quotidiens."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Exportateur de Rapport Texte",
                        description = "Générez et partagez un rapport complet en texte brut sans compte."
                    )
                ),
                architecturalSummary = "Base Room 100% Locale • Zéro Cloud • Design Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Moteur Photopériode & Alertes Intelligentes",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Préréglages de Cycles",
                        description = "Routines prêtes à l'emploi pour Semis, Croissance (18/6), Floraison (12/12) et Auto (20/4)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Alarmes Locales Précises",
                        description = "Notifications hors ligne pour l'arrosage et les transitions de lumière."
                    )
                ),
                architecturalSummary = "Synchronisé avec l'horloge système Android pour un suivi fiable."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Fondations & Thème Monet",
                date = "Octobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Barre de Menu Flottante",
                        description = "Navigation ergonomique à une main libérant l'espace d'affichage."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Couleurs Dynamiques & Mode Sombre",
                        description = "Prise en charge du mode sombre, clair et des couleurs Android 12+."
                    )
                ),
                architecturalSummary = "Surfaces planes contrastées • Typographie Material 3 épurée."
            )
        )
    )
}
