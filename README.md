# Document Publishing System

This project implements the State design pattern in Java to manage the lifecycle of a document.

A document can be in three states: Draft, InReview and Published. The available operations depend on its current state.

## Implementation

The Document class delegates operations to the DocumentState interface. Each concrete state defines its own behavior and manages transitions to other states.

Invalid operations throw an IllegalStateException without changing the state, title or content of the document.

## Class diagram

![Class diagram](diagrams/class-diagram.png)

## State-transition diagram

![State-transition diagram](diagrams/state-diagram.png)

## Running the project

Run the Main class to demonstrate the document lifecycle.

## Testing

The project includes 18 JUnit 5 tests covering valid and invalid operations, the initial state, a complete publishing cycle and independent documents.

The tests can be run directly from IntelliJ IDEA by running the DocumentTest class or by using the Maven command:

`mvn test`