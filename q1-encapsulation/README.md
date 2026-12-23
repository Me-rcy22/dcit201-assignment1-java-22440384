# Question 1: Encapsulation (Mobile Money Wallet)

## Description

This project implements a simple Mobile Money Wallet using Java. It demonstrates the concept of encapsulation by keeping important wallet information private and allowing access through controlled methods.

## Why there is no setBalance()

The class does not have a `setBalance()` method because the balance should not be changed directly from outside the class.

Instead, the balance is updated through methods such as `deposit()`, `withdraw()` and `transfer()`. These methods check the rules before allowing any changes.

This prevents unauthorized changes and ensures that the wallet balance remains accurate.

## Why there is no getPin()

There is no `getPin()` method because the PIN is confidential information.

Allowing other classes to read the PIN could expose the owner's account to unauthorized access. Instead, the PIN is checked internally whenever a withdrawal or PIN change is requested.

## What could go wrong if balance were public?

If the balance were public, any other class could change it directly without following the wallet's rules.

For example, someone could increase their balance without depositing money or change their balance to a negative value.

This would make the wallet insecure and unreliable.

Therefore, making the balance private protects the wallet and ensures that all transactions follow the required rules.

## Conclusion

Encapsulation helps protect sensitive information, prevents unauthorized modifications and ensures that the wallet operates correctly.