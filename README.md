zetflix-java
A streaming platform simulation built in Java, designed to demonstrate core Object-Oriented Programming concepts including abstraction, encapsulation, inheritance, polymorphism, and interfaces.

About the Project
Zetflix is a console-based application that simulates a streaming service. Users can be registered on the platform, a catalog of content can be managed, and content can be played back — all structured around solid OOP principles.
The project was built as an academic exercise to apply the following concepts in a practical and cohesive context.

OOP Concepts Applied
ConceptWhere it appearsAbstract classConteudo — base for all content typesInheritanceFilme, Serie, Documentario extend ConteudoInterfaceReproduzivel and Avaliar define behavioral contractsPolymorphismreproduzir() behaves differently per content typeEncapsulationAll attributes are private with public gettersConstructorEvery class initializes its state via constructorsEnumPlanoAssinatura defines fixed subscription tiersCollectionsCatalogo uses ArrayList<Conteudo> to manage content

Project Structure
src/
├── catalogo/
│   ├── Conteudo.java          # Abstract base class
│   ├── Filme.java             # Movie content
│   ├── Serie.java             # Series content
│   ├── Documentario.java      # Documentary content
│   └── Catalogo.java          # Content catalog manager
├── usuario/
│   ├── Usuario.java           # Platform user
│   └── PlanoAssinatura.java   # Subscription plan enum
├── plataforma/
│   └── Plataforma.java        # Main platform controller
├── interfacee/
│   ├── Reproduzivel.java      # Playback contract
│   └── Avaliar.java           # Rating contract
└── main/
    └── Main.java              # Entry point

Class Overview
Conteudo (Abstract Class)
The foundation of all content in the catalog. Holds shared attributes such as id, titulo, duracao, and avaliacao. Declares the abstract method exibirDetalhes(), which each subclass must implement in its own way.
Filme, Serie, Documentario
Each extends Conteudo and implements Reproduzivel. They override exibirDetalhes() and reproduzir() with behavior specific to their type — this is where polymorphism is most visible.
Reproduzivel (Interface)
Defines the contract reproduzir() and pausar(). Any content class that can be played must implement this interface.
Avaliar (Interface)
Defines the contract avaliar(Conteudo, int nota). Implemented by Usuario to allow rating content after watching.
Catalogo
Manages a list of Conteudo objects. Provides methods to add content, search by title, and list all entries.
Usuario
Represents a registered user. Holds a PlanoAssinatura and can watch and rate content.
PlanoAssinatura (Enum)
Defines the three available subscription tiers: BASICO, STANDARD, and PREMIUM.
Plataforma
The central controller. Owns a Catalogo and a list of Usuario objects. Coordinates all platform operations including registration, content addition, playback, and catalog display.

How to Run
Requirements: Java 11 or higher
bash# Clone the repository
git clone https://github.com/your-username/zetflix-java.git

# Navigate to the project folder
cd zetflix-java

# Compile
javac -d out src/**/*.java

# Run
java -cp out main.Main

Sample Output
============================== 
   Adding to catalog         
==============================
Inception added to catalog.
Breaking Bad added to catalog.
...

==============================
   Registering users        
==============================
User Joao registered on the platform.
...

==============================
        Reproducing...       
==============================
Joao chose to watch:
Playing movie: Inception

==============================
   Watching and rating      
==============================
Content watched: Inception | User: Joao | Rating: 10 points.

Author
José Pedro
