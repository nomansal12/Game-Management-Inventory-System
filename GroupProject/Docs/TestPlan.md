# Test Plan

**Author**: Theophilus Bassaw

## 1 Testing Strategy

### 1.1 Overall strategy
Unit testing will be done at isolation with each class that is made. Integration testing will be done with the classes that interact with each. System testing will be done with how the App will interact with the server. Each test will be done manually at first but will eventually setup an automated process to make it easier.

### 1.2 Test Selection
White-box techniques will be done with unit and integration testing while black-box techniques will be applied with system testing. White-box techniques will include Path testing and Input and Output validation.  Black-box technique used is functional testing.

### 1.3 Adequacy Criterion
Both white-box and black-box techniques should able to test all functionality in the code and is able to do so without any regression when adding new code.

### 1.4 Bug Tracking
All bugs and enhancement requests will be tracked on Github.

### 1.5 Technology
JUnit is being used to do all unit, integration, and system testing.

## 2 Test Cases
| Test | Purpose | Steps | Expected Result | Actual Result | Pass/fail |
| ---- | ------- | ----- | --------------- | ------------- | --------- |
| User - setUserID | Userid should be set correctly | Set a userid and check if that's the correct one | Tom |||
| User - getUserID | Should be able to get the correct userid | Set a userid and check if that's the correct one | Jerry |
| User - setUsername | Username should be set correctly | Set a username and check if that's the correct one | tom_a_star |
| User - getUsername | Should be able to get the correct username | Set a username and check if that's the correct one | jerry_a_hero |
| User - setPassword | Password should be set correctly | Set a password and check if that's the correct one | hyperK!ng |
| User - getPassword | Should be able to get the correct password | Set a password and check if that's the correct one | aut0m@t0n |
| User - searchProductbyname | Should be returned the correct product by searching by it's name | search a product name, and check to see if the correct product was recieved | Product object named Elden Ring