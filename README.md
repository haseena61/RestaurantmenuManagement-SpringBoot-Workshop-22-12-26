# Restaurant Menu Management System

## Project Overview

The Restaurant Menu Management System is a web-based application developed using **Spring Boot, React JS, and MySQL**.

This application helps restaurant administrators manage their food menu items. Users can create, view, update, and delete restaurant menu details through REST API operations.

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST API
- MySQL
- Maven

### Frontend
- React JS
- HTML
- CSS
- JavaScript
- Axios

### Tools
- Eclipse IDE
- MySQL Workbench
- Postman
- Git and GitHub
- VS Code

## Project Architecture

The application follows a client-server architecture.

1. React JS – Frontend user interface.
2. Spring Boot – Backend application.
3. REST API – Communication between frontend and backend.
4. MySQL – Database for storing restaurant menu information.

## REST API Endpoints

Base URL:

`http://localhost:8080/Restaurantmenu`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a new menu item |
| GET | `/getAllrestaurantmenu` | Get all menu items |
| GET | `/getRestaurantmenu/{menuid}` | Get menu item by ID |
| GET | `/getRestaurantmenu/cat/{category}` | Get menu items by category |
| PUT | `/update/{menuid}` | Update menu item |
| DELETE | `/delete/{menuid}` | Delete menu item |
| GET | `/hello` | Welcome message |

## Features

- Add new restaurant menu items.
- View all restaurant menu items.
- Search menu items by ID.
- Filter menu items by category.
- Update existing menu details.
- Delete menu items.
- Manage restaurant food information.

## Sample JSON Request

Example for creating a restaurant menu item:

```json
{
  "itemname": "Chicken Biryani",
  "descripiction": "Delicious chicken biryani",
  "category": "Main Course",
  "price": 250.0,
  "quantity": 20,
  "isAvailable": true,
  "foodtype": "Non-Veg",
  "preparationTime": 30
}
```

## How to Run the Backend

1. Clone the GitHub repository.
2. Open the project in Eclipse IDE.
3. Configure MySQL database settings in `application.properties`.
4. Update the database username and password.
5. Run the Spring Boot application.
6. The backend server will start at:

`http://localhost:8080`

## How to Run the Frontend

1. Open the React project in VS Code.
2. Install the required dependencies:

```bash
npm install
```

3. Start the React application:

```bash
npm start
```

For Vite-based React projects, use:

```bash
npm run dev
```

4. Open the frontend application in your browser.

## Testing

All REST API endpoints can be tested using Postman.

Test the following operations:
- Create Menu
- Get All Menus
- Get Menu By ID
- Get Menu By Category
- Update Menu
- Delete Menu

## Future Enhancements

- Admin login and authentication.
- Search menu items by name.
- Upload food images.
- Online food ordering.
- Customer reviews and ratings.
- Order management system.

## Conclusion

The Restaurant Menu Management System provides an easy way to manage restaurant food menu details using Spring Boot REST APIs and React JS. It demonstrates CRUD operations, database connectivity, and frontend-backend integration.
