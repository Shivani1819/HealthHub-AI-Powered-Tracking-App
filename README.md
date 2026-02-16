HealthHub is an AI-powered health tracking application built using an event-driven microservices architecture. The system is designed with loosely coupled services that communicate asynchronously using Kafka, ensuring scalability, flexibility, and real-time processing.
The platform analyzes user activity data such as calories burned, activity type, and duration, and provides intelligent health suggestions using Gemini AI.

🚀 Key Features
🏗 Event-Driven Microservices Architecture
🔄 Loosely Coupled Services
📡 Real-Time Data Processing using Kafka
🤖 AI-Based Health Recommendations using Gemini
🧭 Service Discovery with Eureka Server
🌐 API Gateway for Routing
🔐 Authentication & Authorization
📊 Activity Tracking (Calories Burned, Duration, Activity Type)

🏛 Architecture Overview
HealthHub follows a distributed microservices architecture where each service operates independently and communicates through events.
Core Components:-
Eureka Server:
Used for service registration and discovery.
API Gateway:
Handles routing of requests to appropriate microservices.
Manages authentication and authorization.
User Service:
Manages user registration, login, and profile data.
Activity Service:
Tracks health metrics such as:
Calories burned
Activity type
Duration
Recommendation Service:
Integrates with Gemini AI to generate personalized health suggestions.
Kafka:
Enables real-time messaging between services using event-driven communication.
