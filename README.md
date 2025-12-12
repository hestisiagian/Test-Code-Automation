
Katalon Sample Project — RESTful API + Kafka Consumer
====================================================

Contents
--------
- README.md (this file)
- scripts/
  - RESTfulApiTest.groovy        -> Katalon test case script for REST API (producer & consumer style)
  - KafkaConsumerTest.groovy     -> Groovy script that connects to Kafka as consumer (for Katalon or standalone Groovy)
- gradle/
  - build.gradle                 -> Optional: Gradle file to run Kafka consumer outside Katalon
- .gitignore

What I cannot do
----------------
I cannot push code to GitHub/GitLab for you or create a public repository from here.
You must create the repo yourself and push the generated project. Instructions below show how.

How to use these scripts in Katalon Studio
------------------------------------------
1. Open Katalon Studio.
2. Create a new Project (File -> New -> Project).
3. In the Project Explorer, right-click 'Test Cases' -> New -> Test Case. Give it a name (e.g., "RESTfulApiTest").
4. Open the test case, switch to 'Script' view and replace the automatically created content with the contents of scripts/RESTfulApiTest.groovy.
5. For KafkaConsumerTest.groovy: add Kafka client libraries (Kafka and SLF4J) to Katalon project's 'Drivers' folder:
   - Download kafka-clients and slf4j jars and place them in <KatalonProject>/Drivers
   - Restart Katalon Studio so it loads the jars.
6. Create a Test Suite and add the test cases, then Run.

Notes about RESTfulApiTest.groovy
--------------------------------
- Uses built-in Katalon keywords (com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords).
- Adjust endpoint URLs and payloads to match your API.
- Demonstrates "producer" (POST create) and "consumer" (GET verify).

Notes about KafkaConsumerTest.groovy
-----------------------------------
- Demonstrates a simple Kafka consumer using org.apache.kafka:kafka-clients.
- Can be run inside Katalon if kafka-clients jar is added to Drivers.
- Alternatively, use the gradle/ build.gradle to run it outside Katalon (requires Gradle and internet to download dependencies).

How to push to GitHub
---------------------
1. On GitHub, create a new repository (public).
2. In your local machine copy this project folder, then run:

   git init
   git add .
   git commit -m "Add sample Katalon REST + Kafka tests"
   git branch -M main
   git remote add origin https://github.com/<your-username>/<repo-name>.git
   git push -u origin main

3. Paste the GitHub repository link in your submission.

Files included are templates — adjust endpoints, topics, credentials to match your environment.

