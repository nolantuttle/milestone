# Store Simulator Application
This project is one of the first applications I ever created while in Grand Canyon University's Software Engineering program. This is a terminal-based shopping simulator built in Java for CST-239. The store lets you browse, add, and remove items from your cart across three product categories — Weapons, Armor, and Health items. Inventory is persistent, so whatever state you leave it in, it'll be there when you come back.

Comes with a separate Admin application that connects to the store over a local socket, letting you view and update inventory without touching the store directly.

The project is a demonstration of core OOP principles, particularly abstraction through a shared `SalableProduct` base class and separation of concerns across the store, inventory, cart, and service layers.

# UML Class Diagram
![UML Class Diagram](docs/UMLClassDiagram.png)

# Logic Flowchart
![Flowchart](docs/Flowchart.png)
