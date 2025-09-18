# North Sussex Judo Calculator

## Overview
**North Sussex Judo Calculator** is a Java console application that helps athletes, coaches, and administrators efficiently manage training plans, competition participation, private coaching sessions, and weight category compliance. Users can enter athlete details, select training plans, log competitions, and track private coaching hours. The program calculates monthly costs for training, competitions, and private coaching, while validating athlete weight against official competition categories. It generates a detailed summary displaying costs, weight status, and training plan information, making it a practical tool for planning, budgeting, and monitoring athlete performance.

## Features
- **User-Friendly Interface:** Displays a welcome message, training plan prices, and weight categories in tables.
- **Training Plan Management:** Choose from Beginner, Intermediate, or Elite plans with automatic monthly cost calculation.
- **Competition Tracking:** Logs competition entries for Intermediate and Elite athletes with fee calculation.
- **Private Coaching Management:** Tracks private coaching hours (max 20 per month) and calculates fees.
- **Weight Category Compliance:** Verifies athlete weight against chosen competition category and shows status.
- **Input Validation:** Ensures numeric fields are correctly entered and enforces limits for weight, competitions, and coaching hours.

## Classes

### `AthleteInfo`
- Stores core athlete information:
  - `name` – athlete's full name
  - `trainingPlan` – chosen training plan
  - `perMonth` – number of training sessions per month
  - `weight` – athlete’s weight in kg
  - `category` – selected competition category
  - `competition` – number of competitions entered
  - `privateCoaching` – hours of private coaching

### `Plan` (extends `AthleteInfo`)
- Manages training plan selection and cost calculation.
- Overrides `setTrainingPlan()` to validate input and update monthly cost and rank.

### `Category` (extends `AthleteInfo`)
- Handles competition weight categories.
- Overrides `setCategory()` to validate input and set the corresponding weight limit.
- Provides methods to retrieve assigned category and weight limit.

### `Main`
- Runs the program by:
  - Displaying welcome message, training plan prices, and weight categories.
  - Collecting athlete details.
  - Calculating total monthly costs.
  - Checking weight category compliance.
  - Outputting a detailed monthly summary.

## Getting Started
### Prerequisites
- Java Development Kit (JDK) 8 or higher installed.
- A Java IDE or command-line environment to compile and run the program.
