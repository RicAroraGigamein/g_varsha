1. Amazon – E-Commerce Product Categorization
Scenario
Amazon has multiple product categories — Electronics, Books, Clothing, etc.
Each product must have:

A common base structure (name, price, description)

A way to apply category-specific discounts

A shipping cost calculation that varies by category

Question

Create an abstract base class Product with common fields and abstract methods calculateDiscount() and calculateShippingCost().

Extend this into classes like Electronics, Book, and Clothing, each implementing the methods differently.

In a main() method, create a List<Product> containing different product types and calculate final prices for each.

2. Netflix – Content Recommendation System
Scenario
Netflix offers Movies, TV Shows, and Documentaries.
All content:

Has a play() method

Tracks duration and rating

Can be recommended based on user preferences

Question

Create a parent class Content with common attributes and a virtual play() method.

Create subclasses Movie, TVShow, and Documentary.

Implement method overriding for play() to show category-specific playback messages.

Add an interface Recommendable with boolean isRecommendedFor(User user) and implement it in all subclasses.

3. Google – Employee Role Management
Scenario
Google has different employee types — Developer, Manager, Intern.

All employees share a name and salary

Salary calculation differs (bonuses for Managers, overtime for Developers, stipend for Interns)

Some employees can approve leave requests (only Managers)

Question

Create an abstract class Employee with calculatePay() and getRole() methods.

Create subclasses implementing specific salary logic.

Add an interface LeaveApprover and implement it only in Manager.

4. Apple – Device Manufacturing
Scenario
Apple manufactures different devices — iPhone, MacBook, iPad.

All have a manufacturing process (design → assemble → test → ship)

Steps vary slightly for each device type

Devices may implement additional capabilities like FaceID, ApplePencilSupport

Question

Create an abstract class AppleDevice with manufacture() method that calls abstract steps (design(), assemble(), etc.).

Create device-specific subclasses overriding these steps.

Create multiple interfaces for special features.

5. Facebook (Meta) – Social Media Post System
Scenario
Facebook allows different types of posts — TextPost, ImagePost, VideoPost.

All have a publish() method

Some posts support tagging, some support filter effects

Video posts allow live streaming

Question

Create a base class Post with publish()

Extend it for TextPost, ImagePost, and VideoPost with overrides

Create interfaces Taggable, Filterable, and LiveStreamable implemented by the relevant classes







### Faang Companies sinterview questions






1. Interfaces
Explain multiple inheritance in Java using interfaces. Give an example where it solves a diamond problem.

Can an interface have default and static methods? Show a code example and explain.

Suppose you have two interfaces with the same default method. How will you resolve the conflict in an implementing class?

Can an interface have private methods? Why would you use them?

Write an interface for a PaymentGateway that supports pay() for multiple currencies. Implement it for PayPal and Stripe.

2. Polymorphism
Explain runtime polymorphism with a real-world scenario (e.g., a ride-hailing app with different vehicle types).

Given a Shape superclass and Circle and Rectangle subclasses, how will polymorphism help you in calculating the area without multiple if-else conditions?

In polymorphism, what happens if a subclass adds an overloaded method not present in the superclass? Will it be overridden or not?

Can you achieve polymorphism with interfaces? Provide a code example.

How would you implement method chaining using polymorphism in a builder pattern?

3. Method Overriding
Write an example where method overriding is used to implement custom sorting logic.

What are rules for overriding a method in Java regarding:

Access modifiers

Return types

Exceptions

If a superclass method throws an exception, can the overriding method throw a different exception? Explain with code.

Can you override a private or static method? Why or why not?

How does dynamic method dispatch work internally during overriding?

4. Method Overloading
Can you overload a method by changing only its return type? Why or why not?

Create an overloaded sendNotification method that supports sending notifications via:

Email (String)

SMS (String, int)

Push notification (String, boolean, String)

Write an example where overloading is resolved at compile time, not runtime.

How does autoboxing affect method overloading? Give a tricky example.

Can overloading and overriding happen together in the same class hierarchy? Show an example.

5. Abstract Classes
When would you prefer an abstract class over an interface? Give a real-world example.

Can an abstract class have a constructor? If yes, when is it called?

Create an abstract class Employee with subclasses Manager and Developer having different bonus calculation logic.

Can you have an abstract static method? Explain why or why not.

If an abstract class implements an interface, does it need to override all interface methods? Explain.

6. Final Keyword
What happens if you declare:

a final variable

a final method

a final class
in Java? Give examples for all.

Write a code snippet where making a class final prevents breaking the application logic in a banking system.

Can you modify a final object? Explain with a mutable list example.

Why can’t you override a final method? What’s the compiler error message?

Give a real-world use case for making a final utility class in Java.