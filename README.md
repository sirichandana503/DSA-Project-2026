\# SafeChat – Message Moderation System



\## Project Description

SafeChat is a Java-based message moderation system that detects predefined inappropriate words and repeated-word spam patterns in user messages.



\## Features

\- Message processing and normalization.

\- Restricted word detection using HashSet.

\- Repeated-word spam detection.

\- Risk score calculation using Prefix Sum.

\- Automatic moderation result.



\## Technologies Used

\- Java

\- HashSet

\- Arrays and Strings

\- Prefix Sum

\- Sliding Window



\## Project Structure

\- src/ – Java source files.

\- bin/ – Compiled class files.

\- doc/ – Project abstract.



\## Team Members

1\. K. Keerthi Sagar – 2620030018

2\. Chinthapalli Siri Chandana – 2620030346



Section: 14

\## How to Run the Project



\*\*1. Compile the Java files\*\*



```cmd

javac -d bin src\\\*.java

```



\*\*2. Run the project\*\*



```cmd

java -cp bin Main

```



\## Sample Output



\*\*Input:\*\* `hello hello hello`



```text

Processed Message: hello hello hello

Restricted Word Found: false

Spam Detected: true

Risk Score: 3

Risk Level: Low Risk

Final Status: SPAM MESSAGE

```



\## Project Team



\- K. Keerthi Sagar – 2620030018

\- Chinthapalli Siri Chandana – 2620030346



\*\*Section:\*\* 14
## Safe Message Test Case

**Input:** `Hello everyone welcome to SafeChat`

**Expected Output:**

```text
Processed Message: hello everyone welcome to safechat
Restricted Word Found: false
Spam Detected: false
Risk Score: 0
Risk Level: Low Risk
Final Status: SAFE MESSAGE
```## Project Architecture

The SafeChat system consists of five Java classes.

1. **Main.java** – Takes user input and displays the moderation result.
2. **MessageProcessor.java** – Converts messages to lowercase, removes special characters and splits words.
3. **WordFilter.java** – Checks for predefined restricted words using HashSet.
4. **SpamDetector.java** – Detects three consecutive repeated words.
5. **RiskAnalyzer.java** – Calculates the risk score and determines the risk level.

## Processing Flow

User Input → Message Processing → Restricted Word Detection → Spam Detection → Risk Analysis → Final Moderation Result

## Algorithmic Approach

SafeChat uses different Data Structures and Algorithms to moderate messages efficiently.

1. **Message Normalization:** Converts the input into lowercase text and removes unnecessary special characters.
2. **HashSet Searching:** Uses a HashSet to check whether message words match predefined restricted words.
3. **Sliding Window:** Checks consecutive words to identify repeated-word spam patterns.
4. **Prefix Sum:** Helps calculate cumulative risk values.
5. **Final Classification:** Uses the detected patterns and risk score to produce the moderation result.

## Project Scope

The current version uses predefined restricted words and basic repeated-word detection. It is a rule-based Java application and does not currently use machine learning or advanced AI moderation.

## Java Class Responsibilities

### 1. Main.java
- Acts as the main entry point of the application.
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
