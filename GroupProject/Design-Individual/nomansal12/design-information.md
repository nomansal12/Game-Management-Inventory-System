Requirements

1. As a user of the system I want to be able to see the store’s offering and the
amount of product in stock (read-only view) 
    
    **To realize this requirement, I added to the design Class InstoreGames with attributes Game and GameStockAmount. Class InstoreGames is a reference to Class Game.** 
    
2. The application must allow employees to add new products to the system. As
well as delete and edit them. (read-write)
    
    **To realize this requirement, I added to the design Class StoreInventoryManagement with an attribute availableGames: List<InStoreGames>, which is essentially a list of all the games in Class InStoreGames. I added operations addGame: (game: Game, amount: int): void, editGame (updatedgame: Game, uniqueID: int): void, deleteGame(uniqueID: int): void, which are all methods to add, edit and delete a game.** 
    
3. The different categories of games are video, board and card.
    
    **To realize this requirement, I added to the design three separate classes called “VideoGames”, “BoardGames”, and “CardGames”**
    
4. The application must contain a database (DB) of games
    
    **To realize this requirement, I added to the design Class InstoreGames with attributes Game and GameStockAmount. Class InstoreGames is a reference to Class Game.** 
    
5. Users must be able to search for products by picking from a hierarchical list of
filters.
    
    **To realize this requirement, I added an operation filterGameSpecifics(filter: Filter):  List<InStoreGames> to Class StoreInventoryManagement**
    
6. Users must also be able to specify an item by typing its name (search
functionality).
    
    **To realize this requirement, I added an operation searchByGame(gameName: string): List <InStoreGames> to Class StoreInventoryManagement.** 
    
7. All games regardless of their category have an associated name, brand, genre,
age, multiplayer (amount of player, e.g. 1, 2-4, 4+), difficulty, average play length,
description, price, unique id (UPC), SKU, image
    
    **To realize this requirement, I added to the design a Class Game with attributes name, brand, genre, age, multiplayer, difficulty, averagePlayLength, description, price, uniqueID, sku, and image. Class Game is a parent of Class VideoGames, Class BoardGames, and Class CardGames,** 
    
8. Category video games have attributes - format, supported consoles (platform),
multiplayer type (local, online, hybrid), ESRB rating, publisher, developer,
condition (new, used), edition
    
    **To realize this requirement, I added to the design a Class VideoGames with attributes format, supportedConsoles, multiplayerType, esrbRating, publisher, developer, condition, and edition. Class VideoGames has a relationship with Class Game, where is CardGames is classified as a category for Game.**
    
9. Category board games have attributes - mechanics, subdomain, skills utilized
    
    **To realize this requirement, I added to the design a Class BoardGames with attributes mechanics, subdomain, and skillsUtilized. Class BoardGames has a relationship with Class Game, where is CardGames is classified as a category for Game.**
    
10. Category card games have attributes - card type and size
    
    **To realize this requirement, I added to the design a Class CardGames with attributes cardType and size. Class CardGames has a relationship with Class Game, where is CardGames is classified as a category for Game.**
    
11. The User Interface (UI) must be intuitive and responsive.
    
    **This is not considered because it doesn’t directly affect the design of the system**
    
12. CRUD operations must persist automatically and immediately after they are
modified.
    
    **This is not considered because it doesn’t directly affect the design of the system**
    
13. The application must present the items in a list grouped by category
    
    **To realize this requirement, I added to an operation called gameByCategory to Class StoreInventoryManagement that uses a list created from the Class inStoreGames**
