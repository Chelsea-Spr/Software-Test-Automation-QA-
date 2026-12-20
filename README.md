# Software-Test-Automation-QA-
How can I ensure that my code, program, or software is functional and secure?

I ensure code is functional and secure by enforcing strict input validation at class boundaries before state changes occur. In Contact, contactId is final, firstName and lastName reject null values and strings over 10 characters, phone requires an exact 10-digit numeric pattern, and address caps at 30 characters. ContactService guards additions, updates, and deletions against null, duplicate, or missing keys by throwing IllegalArgumentException. Paired JUnit 5 tests verify both valid behavior and exception paths, while production hardening in a live application would add parameterized queries, authentication, and transport security.

How do I interpret user needs and incorporate them into a program?

I translate written requirements into explicit invariants and negative test cases so every acceptance rule has a verifiable check. For the contact service, customer ID, name, phone format, and address rules map directly to constructor and setter guards as well as ContactServiceTest assertions. Reviewing the finished code against the original requirements also helps catch small gaps, such as missing exact-maximum boundary checks or null-add cases.

How do I approach designing software?

I design modular components with single responsibilities and predictable contracts, separating model invariants in Contact from collection management in ContactService. Centralizing validation logic keeps constructors and setters in sync without duplicating checks. Using a HashMap keyed by an immutable ID keeps service operations fast at O(1) average time and straightforward to test in isolation.
