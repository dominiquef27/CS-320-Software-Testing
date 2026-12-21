# CS 320 Software Testing, Automation, and Quality Assurance

## Portfolio Artifacts

**From Project One (Contact Service):**
- `Contact.java` is the contact class. The ID can't change, and every field is validated: names up to 10 characters, phone exactly 10 digits, and address up to 30.
- `ContactService.java` adds, deletes, and updates contacts by ID, with a check for unique IDs.
- `ContactTest.java` and `ContactServiceTest.java` are the JUnit 5 tests for every requirement, including the edge cases right at each limit.

**From Project Two:**
- `CS320 Project Two Summary and Reflections.docx` is my report on my unit testing approach, the techniques I used, and the mindset I took as a tester.

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I make sure my code works by testing it against every requirement, not just the happy path. In Project One I wrote 66 JUnit tests across the contact, task, and appointment services, and all of them passed with 80.7% coverage. For each rule I tested right at the limit and one step past it, like a 10-character name versus an 11-character one, because that's where bugs hide. I also tested what happens when things go wrong: null values, duplicate IDs, and IDs that don't exist.

For security, I validate every input before the object accepts it, so bad data never gets stored. The contact ID is `final`, so nobody can change it after it's created. A failed update leaves the old value in place, and my tests check for that. The appointment class stores its own copy of the date, so code outside the class can't change it by accident. Small habits like these close off a lot of problems before they start.

### How do I interpret user needs and incorporate them into a program?

I start by turning each requirement into a clear rule I can test. If the customer says a phone number has to be exactly 10 digits, that becomes a check in the code and at least three tests: too short, too long, and not all digits. I write the tests from the requirements list instead of from my own code. That keeps me focused on what the user actually asked for, not what I assumed they meant. If a requirement isn't clear, I'd rather ask than guess, because a wrong guess built into the code is harder to fix later.

### How do I approach designing software?

I break the problem into small pieces that each do one job. Each service has a class that holds the data and enforces its rules, plus a service class that manages the collection. I keep shared logic in one place, like a single `validateLength` method that every field uses, so a fix only has to happen once. I also design with testing in mind. If a class is hard to test, that usually means it's doing too much. This approach carries over to my career goals in IT project management and systems administration: figure out the requirements first, split the work into clear parts, and check each part before moving on.
