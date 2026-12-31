# SAFECHAT – MESSAGE MODERATION SYSTEM

## Project Overview

SafeChat is a Java-based Message Moderation System designed to identify inappropriate messages and repeated-word spam patterns.

The system processes user messages, checks predefined restricted words, detects spam, calculates a risk score, and displays the final moderation result.

## Team Members

1. K. Keerthi Sagar – 2620030018
2. Chinthapalli Siri Chandana – 2620030346

**Section:** 14

## Objectives

- Identify inappropriate words in user messages.
- Detect repeated-word spam patterns.
- Calculate a risk score for messages.
- Classify messages based on moderation rules.
- Provide a simple and understandable moderation system.

## Technologies Used

- Programming Language: Java
- IDE: Visual Studio Code
- Version Control: Git and GitHub
- Data Structures: HashSet and Arrays
- Algorithms: Sliding Window and Prefix Sum

## Key Features

1. Message normalization.
2. Restricted-word detection.
3. Repeated-word spam detection.
4. Risk score calculation.
5. Risk level classification.
6. Final moderation result.

## Folder Structure

```text
DSA-Project-2026/
│
├── src/
│   ├── Main.java
│   ├── MessageProcessor.java
│   ├── WordFilter.java
│   ├── SpamDetector.java
│   └── RiskAnalyzer.java
│
├── bin/
│   ├── Main.class
│   ├── MessageProcessor.class
│   ├── WordFilter.class
│   ├── SpamDetector.class
│   └── RiskAnalyzer.class
│
├── doc/
│   └── Abstract.pdf
│
└── README.md
```

## Algorithmic Approach

### 1. Message Normalization
- Converts the message into lowercase.
- Removes unnecessary special characters.
- Splits the processed message into individual words.

### 2. Restricted Word Detection
- Uses a HashSet to store predefined restricted words.
- Checks each word against the HashSet.
- Identifies messages containing restricted words.

### 3. Spam Detection
- Uses a window-based approach.
- Checks for three consecutive identical words.
- Identifies repeated-word spam patterns.

### 4. Risk Score Calculation
- Uses the Prefix Sum technique.
- Calculates the cumulative risk score from individual word risk values.
- Determines the overall risk level.

### 5. Final Classification
- Displays the moderation result based on restricted-word and spam detection.
- Displays the calculated risk score and risk level.

## Java Class Responsibilities

### 1. Main.java
- Acts as the main entry point of the application.
- Accepts user input.
- Coordinates message processing, restricted-word detection, spam detection, and risk analysis.
- Displays the final moderation result.

### 2. MessageProcessor.java
- Converts messages into lowercase.
- Removes unnecessary special characters.
- Splits the processed message into words.

### 3. WordFilter.java
- Uses a HashSet to store predefined restricted words.
- Checks whether the message contains restricted words.

### 4. SpamDetector.java
- Uses a window-based approach to detect three consecutive identical words.
- Identifies repeated-word spam patterns.

### 5. RiskAnalyzer.java
- Uses the Prefix Sum technique to calculate the total risk score.
- Classifies messages into Low Risk, Medium Risk, or High Risk.

## Project Architecture

### System Workflow

```text
                 USER
                   |
                   v
               Main.java
                   |
                   v
          MessageProcessor.java
                   |
                   v
             Split Message
                   |
                   v
               Main.java
                   |
          +--------+--------+
          |        |        |
          v        v        v
      WordFilter  SpamDetector  Risk Values
          |        |        |
          +--------+        |
                   |        |
                   v        v
                 Main.java
                   |
                   v
              RiskAnalyzer
                   |
                   v
           Risk Score and Level
                   |
                   v
              Main.java
                   |
                   v
          Moderation Result
```

### Module Interaction

1. **Main.java:** Accepts user input and coordinates all modules.
2. **MessageProcessor.java:** Normalizes the message and splits it into words.
3. **WordFilter.java:** Checks for predefined restricted words using HashSet.
4. **SpamDetector.java:** Detects three consecutive identical words.
5. **Main.java:** Creates risk values based on restricted words and spam detection.
6. **RiskAnalyzer.java:** Calculates the total risk score using Prefix Sum and determines the risk level.
7. **Final Output:** Main.java displays the moderation result, risk score, and risk level.

## Risk Classification

| Risk Score | Risk Level |
|---|---|
| 0–4 | Low Risk |
| 5–9 | Medium Risk |
| 10 and above | High Risk |

## Project Scope

The current version uses predefined restricted words and basic repeated-word detection. It is a rule-based Java application and does not use machine learning or advanced AI moderation techniques.

## How to Run the Project

1. Clone the GitHub repository.
2. Open the project folder.
3. Compile the Java source files.
4. Run the Main class.

### Commands

```cmd
javac -d bin src\*.java
java -cp bin Main
```

## Future Enhancements

- Add a larger restricted-word database.
- Improve spam detection techniques.
- Introduce more advanced message analysis.
- Develop a graphical user interface.
- Explore machine-learning-based moderation.

## Conclusion

SafeChat demonstrates how Java programming, data structures, and algorithms can be used to build a basic message moderation system. It combines message processing, restricted-word detection, spam detection, and risk analysis to identify potentially inappropriate messages.