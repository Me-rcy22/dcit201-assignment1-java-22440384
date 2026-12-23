## Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.

The `calculateBonus()` method has two overloaded versions:

1. `calculateBonus(Employee e)` calculates a bonus of 10% of the employee's pay.
2. `calculateBonus(Employee e, double percent)` calculates a bonus using a percentage provided by the user.

Java determines which method to execute based on the number and type of arguments supplied. This is known as compile-time polymorphism.

## Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses.

The following methods are overridden:

- `calculatePay()` in `HourlyEmployee` and `CommissionEmployee`.
- `getRole()` in `HourlyEmployee`, `CommissionEmployee` and `Intern`.

Each subclass provides its own implementation of these methods.

Java determines which implementation to execute at runtime based on the actual object created.

## Why Each Employee Prints the Correct Role in an Employee[] Array

All employee objects are stored in an `Employee[]` array because `HourlyEmployee`, `CommissionEmployee` and `Intern` inherit from the `Employee` class.

Although the array reference type is `Employee`, each element can hold an object of a subclass.

When `toString()` is called, it uses `getRole()` and `calculatePay()` to obtain the employee's role and pay.

Because of runtime polymorphism, Java automatically calls the overridden methods belonging to the actual object rather than simply using the methods in the parent class.

For example:

- An `Employee` object displays **Salaried**.
- An `HourlyEmployee` object displays **Hourly**.
- A `CommissionEmployee` object displays **Commission**.
- An `Intern` object displays **Intern**.

Therefore, each employee displays the correct role and salary even though all the objects are stored in an `Employee[]` array.

## Conclusion

Compile-time polymorphism is achieved through method overloading, while run-time polymorphism is achieved through method overriding.

Polymorphism makes the payroll system flexible, reusable and easier to maintain.