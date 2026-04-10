# BookMyFlight

A flight booking web application built with Spring Boot, Thymeleaf, and MySQL.

## Features

- Search flights by origin, destination, and travel date
- Book flights with passenger details
- Booking confirmation page
- Admin panel to manage flight deals (add, edit, delete)

## Tech Stack

- **Backend:** Spring Boot 3.2, Spring MVC, Spring Data JPA
- **Frontend:** Thymeleaf, HTML/CSS
- **Database:** MySQL

## Prerequisites

- Java 17+
- Maven
- MySQL

## Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/<your-username>/BookMyFlight.git
   cd BookMyFlight
   ```

2. **Configure the database**

   The app connects to MySQL on `localhost:3306`. Set your credentials via environment variables:
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=yourpassword
   ```
   Or edit `src/main/resources/application.properties` directly.

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Open in browser**
   ```
   http://localhost:5050
   ```

## Screenshots

| Home | Search Results | Booking |
|------|---------------|---------|
| ![Home](screenshots/ss1_home.png) | ![Search](screenshots/ss2_search.png) | ![Booking](screenshots/ss3_booking.png) |

| Confirmation | Admin - Deals List | Admin - Deal Form |
|-------------|--------------------|--------------------|
| ![Confirmation](screenshots/ss4_confirmation.png) | ![Admin List](screenshots/ss5_admin_list.png) | ![Admin Form](screenshots/ss6_admin_form.png) |

## Project Structure

```
src/main/java/com/bookmyflight/
  ├── BookMyFlightApplication.java
  ├── controller/
  │   ├── HomeController.java
  │   ├── BookingController.java
  │   └── AdminController.java
  ├── model/
  │   ├── Booking.java
  │   ├── City.java
  │   └── Deal.java
  ├── repository/
  │   ├── BookingRepository.java
  │   ├── CityRepository.java
  │   └── DealRepository.java
  └── service/
      ├── BookingService.java
      └── DealService.java
```
