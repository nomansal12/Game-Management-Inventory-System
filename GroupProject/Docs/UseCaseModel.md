# Use Case Model
**Author**: Nicholas Kong
## 1 Use Case Diagram
[![use-Case-Diagram.png](https://i.postimg.cc/T3Sdfckv/use-Case-Diagram.png)](https://postimg.cc/dh2P9GP5)

## 2 Use Case Descriptions

## Manage Game Orders

## This use case describes how a customer interacts with the system to create an account, log in, search for games, view product details, and manage their shopping cart.

## 1. Requirements:

    The system must allow a user to create a new account with a username and password.

    The system must allow a registered user to log in securely using their credentials.

    The system must allow a logged-in user to search for games by title.

    The system must allow a logged-in user to view detailed information about a selected game,  description, price, and availability.

    The system must allow a logged-in user to add games to their shopping cart.

    The system must allow a logged-in user to view the contents of their shopping cart, including the quantity price of each item.

    The system must allow a logged-in user to see the total price of each order in the shopping cart.

## 2. Pre-conditions:

    The game catalog and product database are readily available.

    The user is running the APK using their smartphone to access the application.

    For login: The user has an existing account or must create a new account

    For viewing shopping cart: The user has already added items to their cart.

## 3. Post-conditions:

    A new user account is created and stored in the system.

    The user is successfully logged in.

    The user is presented with search results matching their query.

    The user is shown the detailed product information.

    The user's shopping cart is updated with the selected game.

    The user can view their shopping cart with accurate product details and total price.

## 4. Scenarios:

## Scenario 1: Account Creation and Successful Login

    Actor: Customer

    Trigger: Customer wants to purchase games.

    Main Flow:

        Customer navigates to the registration page.

        System displays the registration form.

        Customer enters their details (username, password).

        System validates the entered data.

        System creates a new account and stores it.

        System displays a success message.

        Customer navigates to the login page.

        System displays the login form.

        Customer enters their username and password.

        System verifies the credentials against the stored account.

        System logs the customer in.

        System displays the game search page and the shopping cart button

## Scenario 2: Failed Login (Incorrect Password)

    Actor: Customer / Employee

    Trigger: Customer / Employee attempts to log in with incorrect credentials.

    Alternate Flow:

        Customer navigates to the login page.

        System displays the login form.

        Customer enters their username and password.

        System verifies the credentials against the stored account.

        System detects that the password is incorrect.

        System displays an error message indicating invalid credentials.

        System prompts the customer or employee to re-enter their password.

        Customer may choose to re-enter the password.

## Scenario 3: Search for Games and View Details

    Actor: Customer

    Trigger: Customer wants to find a specific game.

    Main Flow:

        Customer navigates to the game search page.

        System displays the search input field.

        Customer enters a search query (e.g., "Zelda," "Mario," "Pok").

        System processes the search query.

        System retrieves matching games from the database.

        System displays the search results as a list of games.

        Customer clicks on a game title to view details.

        System retrieves the detailed information for the selected game.

        System displays the game details page.

## Scenario 4: Add Game to Shopping Cart and View Cart

    Actor: Customer

    Trigger: Customer wants to purchase a game.

    Main Flow:

        Customer views the game details page.

        System displays the "Add to Cart" button.

        Customer clicks the "Add to Cart" button.

        System adds the game to the customer's shopping cart.

        Customer clicks on the "View Cart" button.

        System retrieves the contents of the customer's shopping cart.

        System displays the cart contents, including:

            List of games in the cart.

            Quantity of each game.

            Price of each game.

            Subtotal for each game (quantity * price).

## Use Case: Employee Login

## The system must allow an employee to securely log in to gain access to the inventory management system. Once logged in, the employee will be able to view the current game inventory, add new games to the inventory, update details of existing games, and remove games from the inventory.

## Pre-conditions:

    The system is created.
    The employee attempting to log in has a pre-registered user account with a valid username and password in the system's database.
    

Post-conditions:

    Successful Login:
        The employee is authenticated and granted access to the inventory management functionalities.
        The system displays the page from which inventory operations can be initiated.
        
    Unsuccessful Login:
        The employee remains unauthenticated.
        An appropriate error message is displayed to the employee (e.g., "Invalid username or password").
       

Scenarios:

Normal Flow: Successful Employee Login

    The employee navigates to the system's login page.
    The system displays the login interface, which includes fields for username and password, and a "Login" button.
    The employee enters their correct registered username into the "Username" field.
    The employee enters their correct password into the "Password" field.
    The employee clicks the "Login" button.
    The system validates the entered credentials against its user database.
    Upon successful validation, the system authenticates the employee.
    The system redirects the employee to the main inventory management dashboard, granting them access to view, add, update, and remove games.
