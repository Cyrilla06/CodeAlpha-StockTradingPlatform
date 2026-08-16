# CodeAlpha Stock Trading Platform

## Project Description

A console-based Java application that simulates a basic stock trading environment. Users can view market data, buy and sell stocks, manage their portfolio, view account balance, and track transaction history.

## Features

- Display available stock market data
- Buy stocks
- Sell stocks
- Track owned stocks
- Calculate portfolio value
- View account balance
- Maintain transaction history
- Validate stock symbols
- Validate stock quantities
- Prevent purchases when there is insufficient cash
- Prevent selling more shares than the user owns

## OOP Concepts Used

The project uses Object-Oriented Programming concepts through separate classes:

- `Stock` - Represents individual stocks
- `User` - Manages user information and cash balance
- `Transaction` - Records buy and sell transactions
- `Portfolio` - Manages stocks owned and transaction history
- `TradingPlatform` - Manages market data
- `Main` - Provides the console-based user interface

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList
- HashMap
- Scanner
- Git
- GitHub
- Visual Studio Code

## Project Structure

```text
CodeAlpha-StockTradingPlatform
│
├── .gitignore
│
└── src
    ├── Main.java
    ├── Stock.java
    ├── User.java
    ├── Transaction.java
    ├── Portfolio.java
    └── TradingPlatform.java
