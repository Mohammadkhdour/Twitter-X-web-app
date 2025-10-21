# Twitter-X Web Application

[![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)](https://www.oracle.com/java/)
[![Javalin](https://img.shields.io/badge/Javalin-6.7.0-blue?style=flat-square)](https://javalin.io/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-red?style=flat-square&logo=apache-maven)](https://maven.apache.org/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)](https://www.mysql.com/)
[![HTMX](https://img.shields.io/badge/HTMX-2.0.7-purple?style=flat-square&logo=htmx)](https://htmx.org/)
[![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.3-purple?style=flat-square&logo=bootstrap)](https://getbootstrap.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=flat-square)](https://opensource.org/licenses/MIT)
[![GitHub stars](https://img.shields.io/github/stars/Mohammadkhdour/Twitter-X-web-app?style=flat-square)](https://github.com/Mohammadkhdour/Twitter-X-web-app/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/Mohammadkhdour/Twitter-X-web-app?style=flat-square)](https://github.com/Mohammadkhdour/Twitter-X-web-app/network)
[![GitHub issues](https://img.shields.io/github/issues/Mohammadkhdour/Twitter-X-web-app?style=flat-square)](https://github.com/Mohammadkhdour/Twitter-X-web-app/issues)

A modern, feature-rich social media platform built with Java, inspired by Twitter/X functionality.

## 🚀 Overview

This is a full-stack web application that replicates core Twitter functionality, including posting tweets, liking, retweeting, commenting, user profiles, and real-time interactions. Built with modern Java technologies and following clean architecture principles, this project implemented as a server side app.

## ✨ Features

### Core Features
- **User Authentication** - Secure login and registration system
- **Tweet Management** - Create, edit, delete, and view tweets
- **Social Interactions** - Like, retweet, and comment on tweets
- **User Profiles** - Customizable profiles with bio and profile images
- **Media Upload** - Support for images, videos, and audio files
- **Real-time Feed** - Infinite scroll timeline with dynamic loading
- **Search Functionality** - Find users and content
- **Responsive Design** - Mobile-friendly interface

### Advanced Features
- **Retweet with Comments** - Quote tweets with personal commentary
- **Thread Support** - Nested comment system
- **Media Preview** - Rich media display and preview
- **Dark/Light Mode** - Theme switching capability
- **HTMX Integration** - Dynamic content loading without page refreshes
- **File Management** - Organized media storage and serving

## 🛠️ Technology Stack

### Backend
- **Java 21** - Modern Java with latest features
- **Javalin 6.7.0** - Lightweight web framework
- **JDBI 3.49.5** - SQL object mapping framework
- **MySQL 8.0** - Relational database
- **Flyway** - Database migration management
- **Google Guice 7.0** - Dependency injection framework
- **HikariCP 5.1.0** - High-performance connection pooling
- **Lombok** - Boilerplate code reduction

### Frontend
- **Pebble Templates 3.2.4** - Server-side templating engine
- **HTMX 2.0.7** - Dynamic HTML interactions
- **Bootstrap 5.3.3** - CSS framework and components
- **Bootstrap Icons** - Icon library

### Development Tools
- **Maven** - Build automation and dependency management
- **VS Code** - Development environment with Java extensions

## 📁 Project Structure

```
twitter/
├── src/main/java/com/khdour/
│   ├── controllers/
│   │   ├── twitterController.java     # Main REST API endpoints
│   │   ├── controllerMethod.java      # Additional controller methods
│   │   └── pebbleController.java      # Template rendering controller
│   ├── models/
│   │   ├── Account.java               # User account entity
│   │   ├── Tweet.java                 # Tweet entity
│   │   ├── Comment.java               # Comment entity
│   │   ├── TweetLike.java            # Like relationship entity
│   │   └── TweetMedia.java           # Media attachment entity
│   ├── dto/
│   │   ├── DtoTweet.java             # Tweet data transfer object
│   │   ├── DtoComment.java           # Comment data transfer object
│   │   └── DtoTweetResponse.java     # Tweet response aggregation
│   ├── services/
│   │   ├── AccountService.java        # User account business logic
│   │   ├── TweetService.java         # Tweet management
│   │   ├── CommentService.java       # Comment operations
│   │   ├── TweetLikeService.java     # Like/unlike functionality
│   │   └── TweetMediaService.java    # Media handling
│   ├── dao/
│   │   ├── DaoAccount.java           # Account data access
│   │   ├── DaoTweet.java            # Tweet data access
│   │   ├── DaoComment.java          # Comment data access
│   │   ├── DaoTweetLike.java        # Like data access
│   │   └── DaoTweetMedia.java       # Media data access
│   ├── config/
│   │   ├── DataSourceConfig.java     # Database configuration
│   │   ├── twitterModule.java        # Guice dependency injection
│   │   └── flywayMigration.java      # Database migration setup
│   └── App.java                      # Application entry point
├── src/main/resources/
│   ├── db/migration/                 # Flyway SQL migration files
│   ├── templates/pebble/             # Server-side templates
│   └── webapp/                       # Static web assets
│       ├── css/
│       ├── js/
│       └── img/
└── pom.xml                          # Maven configuration
```

## 🏗️ Architecture

### Layered Architecture

The application follows a clean, layered architecture pattern:

1. **Presentation Layer** (`Controllers`)
   - RESTful API endpoints
   - Request/response handling
   - Template rendering
   - HTMX integration

2. **Business Logic Layer** (`Services`)
   - Core business rules
   - Data validation
   - Transaction management
   - Cross-cutting concerns

3. **Data Access Layer** (`DAOs`)
   - Database operations
   - SQL query management
   - Data mapping
   - Connection handling

4. **Data Transfer Layer** (`DTOs`)
   - API response objects
   - Data aggregation
   - View-specific data structures

### Database Schema

```sql
-- Core Tables
Account (aid, username, password, email, bio, userImage_url, created_at)
Tweet (tid, aid, content, created_at, reTweetId)
Comment (cid, aid, tid, parent_cid, content, created_at)
TweetLike (lid, aid, tid)
TweetMedia (mid, tid, media_type, media_url)
TweetImage (iid, tid, name, media)
```

### Key Design Patterns

- **Dependency Injection** - Google Guice for loose coupling
- **Repository Pattern** - DAO layer for data access abstraction
- **DTO Pattern** - Clean data transfer between layers
- **MVC Pattern** - Separation of concerns
- **Builder Pattern** - Object construction (via Lombok)
- **Factory Pattern** - Service instantiation

## 🚦 Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6+
- MySQL 8.0+
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Mohammadkhdour/Twitter-X-web-app.git
   cd Twitter-X-web-app/twitter
   ```

2. **Set up MySQL Database**
   ```sql
   CREATE DATABASE twitter;
   CREATE USER 'your_user'@'localhost' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON twitter.* TO 'your_user'@'localhost';
   ```

3. **Configure Database Connection**
   Update `DataSourceConfig.java` with your database credentials:
   ```java
   DataSourceConfig.getDataSource(
       "jdbc:mysql://localhost:3306/twitter",
       "your_user", 
       "your_password"
   );
   ```

4. **Build and Run**
   ```bash
   mvn clean compile
   java -cp target/classes com.khdour.App
   ```

5. **Access Application**
   Open your browser to `http://localhost:8080`

### Development Setup

1. **IDE Configuration**
   - Install Lombok plugin
   - Configure annotation processing
   - Set Java 21 as project SDK

2. **Database Migrations**
   - Flyway automatically runs migrations on startup
   - Add new migrations to `src/main/resources/db/migration/`

## 📖 API Documentation

### Authentication Endpoints
- `POST /login` - User authentication
- `POST /signup` - User registration

### Tweet Endpoints
- `GET /tweets?page={n}` - Get paginated tweets
- `POST /newTweet` - Create new tweet
- `PUT /tweet/update/{id}` - Update tweet content
- `DELETE /tweet/{id}` - Delete tweet
- `POST /tweet/{id}/like` - Toggle tweet like
- `POST /tweet/retweet/{id}` - Create retweet
- `GET /tweet/showComments?tweetId={id}` - Get tweet comments

### User Endpoints
- `GET /user/{username}` - Get user profile
- `PATCH /user/{username}/image` - Update profile image
- `PUT /user/{username}/updateProfile` - Update user profile
- `PUT /user/{username}/updatePassword` - Change password

### Media Endpoints
- `POST /uploads` - Upload media files
- `GET /img/{filename}` - Serve uploaded images


## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Mohammad Khdour**
- GitHub: [@Mohammadkhdour](https://github.com/Mohammadkhdour)
- Project Link: [https://github.com/Mohammadkhdour/Twitter-X-web-app](https://github.com/Mohammadkhdour/Twitter-X-web-app)

## 🙏 Acknowledgments

- Inspired by Twitter/X functionality and design
- Built as a learning project for modern Java web development
- Special thanks to the open-source community for the amazing tools and libraries
