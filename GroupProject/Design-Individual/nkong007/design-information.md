1. As a user of the system I want to be able to see the store’s offering and the amount of product in stock (read-only view)

To realize this requirement, the application will need to:

    Display a list of all available products. This list should show the name and image icon of each game.
    Indicate the current stock level for each product using "In Stock" / "Out of Stock" 
    Organize the product list. Grouping by category (Video, Board, Card) 
    Provide layout a clean and easy to navigate layout, allowing users to quickly browse the available games and their stock.

2. The application must allow employees to add new products to the system. As well as delete and edit them. (read-write)

To realize this requirement, the application will need to:

    Implement a secure employee interface only accessible to authorized employees through a login system.
    Develop "Add New Product" functionality. This will involve a form with fields for all the common attributes (name, brand, etc.) and category-specific attributes.
    Develop "Edit Product" functionality. Employees should be able to select an existing product and modify its details through a form, pre-filled with the current information.
    Develop "Delete Product" functionality. Employees should be able to select a product and remove it from the system. This action include a confirmation step to prevent accidental deletions.

3. The different categories of games are video, board and card.

To realize this requirement, the application's data model and user interface will need to:

    Define three distinct categories within the database. Each product will be associated with one of these categories.
    Use these categories to organize data and the user interface. This will be crucial for filtering, displaying, and  managing products.

4. The application must contain a database (DB) of games.

To realize this requirement, the application will need to:

    Select and implement a simpler database abstraction layer using Android Room.
    Design a database schema. This involves defining the tables , their columns, data types and relationships to store all the product information and their attributes.

5. Users must be able to search for products by picking from a hierarchical list of filters.

To realize this requirement, the application will need to:

    Identify the attributes that can be used as filters. These will likely include category, genre, age, multiplayer, difficulty, brand, supported consoles (for video games), mechanics (for board games), etc.
    Structure these filters in a hierarchical manner. For example, a user might first select "Video Games," then "Supported Consoles," and then choose "PlayStation 5."
    Develop a UI component for this hierarchical filtering. This could involve expandable menus, dropdown lists that update in real time.
    Implement the backend logic to query the database based on the selected filters.

6. Users must also be able to specify an item by typing its name (search functionality).

To realize this requirement, the application will need to:

    Implement a search bar in the user interface.
    Develop backend logic to perform text-based searches on product names. This involve using queries.
    Display search results clearly to the user.

7. All games regardless of their category have an associated name, brand, genre, age, multiplayer (amount of player, e.g. 1, 2-4, 4+), difficulty, average play length, description, price, unique id (UPC), SKU, image.

To realize this requirement, the database schema will need to:

    use an object oriented approach to model this association
    

8. Category video games have attributes - format, supported consoles (platform), multiplayer type (local, online, hybrid), ESRB rating, publisher, developer, condition (new, used), edition.

To realize this requirement, the database schema will need to:

    Include additional columns/fields specific to video games. These could be in the same product table with nullable values for non-video game categories, or in a separate table linked to the main product table.
    The "Add New Product" and "Edit Product" functionalities in the employee interface will need to include fields for these video game-specific attributes when the "Video Game" category is selected.

9. Category board games have attributes - mechanics, subdomain, skills utilized.

To realize this requirement, the database schema will need to:

    Include additional columns/fields specific to board games. Similar to video games, these could be in the main table or a linked table.
    The employee interface will need to include fields for these board game-specific attributes when the "Board Game" category is selected.

10. Category card games have attributes - card type and size.

To realize this requirement, the database schema will need to:

    Include additional columns/fields specific to card games.
    The employee interface will need to include fields for these card game-specific attributes when the "Card Game" category is selected.

11. The User Interface (UI) must be intuitive and responsive.

To realize this requirement, the application development will need to focus on:

    Clear and consistent design principles.
    Easy navigation and logical flow.
    

12. CRUD operations must persist automatically and immediately after they are modified.

To realize this requirement, the application's backend logic will need to:

    Execute database write operations (Create, Read, Update, Delete) immediately when an employee performs these actions through the interface.
    Implement appropriate data access methods that ensure changes are saved to the database without explicit manual saving by the user.
    Provide feedback to the employee to confirm that the operation was successful.

13. The application must present the items in a list grouped by category

To realize this requirement, the application's front-end will need to:

    Query the database and retrieve all products.
    Group the retrieved products based on their category (Video, Board, Card).
    Render separate lists or sections in the user interface for each category, displaying the products within that category. This will likely be the default view for users browsing the store's offerings (as per requirement #1).