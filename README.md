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

