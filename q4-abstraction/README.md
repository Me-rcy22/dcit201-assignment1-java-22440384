## 1. Why Notification Cannot Be Instantiated

I tried creating an object of the Notification class in the main method using:

```java
Notification notification = new Notification(
    "0241234567",
    "Hello student"
);
```

**Compiler Error:**

```text
Notification is abstract; cannot be instantiated
```

**Explanation:**

The error occurs because Notification is declared as an abstract class. Abstract classes cannot be used to create objects directly.

The Notification class also contains abstract methods such as getChannel(), isValidRecipient() and getCost(), which do not have implementations in the parent class.

Instead, objects must be created using its concrete subclasses, such as SmsNotification, EmailNotification and PushNotification.

## 2. Why Notification Is an Abstract Class While Schedulable Is an Interface

**Notification as an Abstract Class**

Notification is an abstract class because all notification types share common properties and behaviours. These include the recipient, message, constructor, getters and send() method.

Using an abstract class allows these common features to be defined once and inherited by the different notification subclasses.

**Schedulable as an Interface**

Schedulable is an interface because it represents a capability that certain notification types can perform.

SMS and Email notifications can be scheduled, but PushNotification cannot.

An interface allows SmsNotification and EmailNotification to implement the scheduling functionality without forcing PushNotification to support it.

**Conclusion:**

The abstract class Notification provides common properties and behaviours, while the Schedulable interface defines an additional capability that only certain notification classes need.