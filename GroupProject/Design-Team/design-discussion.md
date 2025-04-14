## Design 1 - nkong007
![image](https://github.com/user-attachments/assets/e8f65c0e-d1e2-40f8-befa-461e836ec0db)

Pros
+ (Theo) Followed eveyrthing to spec
+ (Noman) All the classes have correct attributes and Design has get operations

Cons
- (Theo) Doesn't show how the users and employees may interact with the system.
- (Noman) missing key operations such as add product, edit product, and delete product, search functionality. Design had dice class, which was not mentioned in the project requirement

## Design 2 - nomansal12
![image](https://github.com/user-attachments/assets/a0df2cb7-2f5f-4d1a-8e95-6127e3dc604d)

Pros
+  (Theo) I liked the consideration that Users has a username and password, otherwise how else can they get permissions to the system. We could also consider a Guest User that only needs to supply an email.
+  (Nicholas) being able to add multiple of the same game

Cons
- (Theo) Not to sure about a storeInventoryManagement class but I'm not against it. I'm more worried with the methods the class contains because it means that any user can delete a Game but maybe we just need select users to perform those actions.
- (Nicholas) need to assign category to inventory management

## Design 3 - TheoBassaw
![image](https://github.com/user-attachments/assets/44ab3092-3a7f-4158-8e28-b188124b8547)

Pros
+ (Noman) i like the product class because it can represent something in the store tat may not be a game, but perhaps an accesscory
+ (Nicholas) Good idea having a product id. Correct use of aggregation among relationships among the classes

Cons
- (Noman) no operation for grouping items by category
- (Nicholas) expand on stock variable. Prevent user from ordering an item that is out of stock

## Design 4 - thomasperez37
![image](https://github.com/user-attachments/assets/c606dd35-f22e-47cc-b019-c94d47fcc856)

Pros
+ (Noman) Has all the correct attributes for the most part.
+ (Theo) Implemented everything else to spec
+ (Nicholas) I like how you demonstrate the distinct role of what a user and employee can do

Cons
- (Noman) Database Class is unnesscary, as well as Read-Only and Read-Write. No parameters for operations
- (Theo) Doesn't show how the users and employees may interact with the system.
- (Nicholas) missing  data types

## Team Design
![image](https://github.com/user-attachments/assets/c322db5c-805d-4fb3-9ec0-91a0cc228b88)

The main commonalities between the Team Design and the Individual Design is defining the attributes of a game, as well as some of the classes. The differences is we included the addition of a Product Class in case there is a need to expand on the type of Products that are being inventoried, how we establish the association among the classes, and how the operations were unique to each design. We decided to expand on theo's design with an account login design. This team design encompasses all the requirements that has to be meet. We didn't included how the system may interact with databases, or how the UI may interact with the system but this will be revisited. As for now, we need to understand how classes in the system may interact. This design is simple enough but leaves room for expansion. 

## Summary
We learned that the idea of adding other types of Products have to be considered. We may have to include some kind of connector class for the UI to use to interact with the system though this is something we can understand as we proceed. We also need to understand how the system will interact with a database as well. Other than that we do agree that the current classes encompasses the current requirements at this time.
