\# ExpenseMate – Mini Expense Tracker



\## Project Overview

ExpenseMate is a mini expense tracking web application that helps users manage their income and expenses. It provides features to add, edit, delete, search, filter, and sort transactions while displaying a summary of their financial activity.



This project also includes Selenium automation testing using Java, Selenium WebDriver, TestNG, and Maven.



\## Technologies Used



\### Website

\- HTML

\- CSS

\- JavaScript

\- LocalStorage

\- SessionStorage



\### Automation Testing

\- Java

\- Selenium WebDriver

\- TestNG

\- Maven

\- Eclipse IDE

\- Google Chrome



\## Website Features

\- Demo login and logout

\- Add income and expense transactions

\- Edit and delete transactions

\- Dynamic transaction categories

\- Search transactions

\- Filter transactions by type

\- Sort transactions by amount

\- Automatic income, expense, and balance calculations

\- Store transactions using LocalStorage



\## Demo Login Credentials



\- \*\*Email:\*\* test@example.com

\- \*\*Password:\*\* Test@123



\## Selenium Automation Testing



The Selenium project contains six test classes:



1\. ExpenseMateLaunchTest – Website launch verification

2\. LoginTest – Valid and invalid login testing

3\. DashboardTest – Dashboard access and logout testing

4\. TransactionTest – Add, edit, and delete transaction testing

5\. SearchFilterTest – Search and filter testing

6\. SortingSummaryTest – Sorting and summary calculation testing



\## Test Execution Results



| Test Result | Count |

|---|---:|

| Total Tests | 13 |

| Passed | 13 |

| Failed | 0 |

| Skipped | 0 |



All 13 automation test cases passed successfully.



\## How to Run the Website



1\. Open the Website folder.

2\. Double-click `index.html`.

3\. Log in using the demo credentials.



\## How to Run Selenium Tests



1\. Open Eclipse IDE.

2\. Import the `Selenium-Automation` folder as an existing Maven project.

3\. Allow Maven to download the required dependencies.

4\. Open `testng.xml`.

5\. Right-click and select \*\*Run As → TestNG Suite\*\*.



The TestNG execution report is generated in the `test-output` folder.



\## Project Structure



```text

ExpenseMate-Project/

├── Website/

├── Selenium-Automation/

│   ├── src/

│   ├── test-output/

│   ├── pom.xml

│   └── testng.xml

├── Test Reports/

├── ScreenShots/

├── README.md

└── .gitignore

```



\## Author

Tanushka Chougule

