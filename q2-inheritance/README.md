# Question 2: Inheritance (Transport Fares)

## Class Hierarchy

The following diagram shows the inheritance structure of the vehicle classes:

```text
                 Vehicle
                    |
        -------------------------
        |           |           |
      Trotro       Taxi    IntercityBus
                                |
                              VipBus
```

## Explanation of Inheritance

Vehicle is the parent class containing common properties such as registration number, capacity and base fare.

Trotro, Taxi and IntercityBus inherit from Vehicle.

VipBus inherits from IntercityBus, which means it also inherits the properties and methods of Vehicle.

## Method Overriding

Method overriding allows a subclass to provide its own implementation of a method inherited from its parent class.

For example:
- Trotro overrides calculateFare() to use GHS 0.80 per kilometre.
- Taxi overrides calculateFare() to add 20% for air-conditioned taxis.
- VipBus overrides calculateFare() to charge 1.5 times the normal fare.

IntercityBus does not override calculateFare() because it uses the calculation provided by Vehicle.

## Why getRegistrationNumber() Cannot Be Overridden

The getRegistrationNumber() method in Vehicle is declared using the final keyword.

```java
public final String getRegistrationNumber() {
    return registrationNumber;
}
```

The final keyword prevents subclasses from overriding this method.

### Attempted Override in Taxi

```java
@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}
```

### Compiler Error

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

### Explanation

The compiler produces this error because the getRegistrationNumber() method was declared final in the Vehicle class.

In Java, a final method cannot be overridden by any subclass.

This ensures that all vehicle subclasses use the original registration number method defined in the parent class.

## Conclusion

Inheritance reduces code duplication by allowing subclasses to reuse properties and methods from a parent class.

Method overriding allows different vehicle types to calculate fares according to their own requirements.

Polymorphism allows different vehicle objects to be stored in the same Vehicle array and use their own implementations of calculateFare().