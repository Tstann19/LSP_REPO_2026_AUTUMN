### Evaluate the object-oriented design of the ReservationProcessor class based on the principles and design heuristics discussed in class. Identify the design deficiencies in the existing implementation and explain why they represent poor object-oriented design decisions. Your evaluation must reference specific aspects of the supplied implementation. Focus on object-oriented design rather than coding style, missing functionality, or potential runtime errors.

Design Deficiencies:
- Has single responsibility in the code
- You need to add new types to conditional statements
- There is no validation 
- Can't Unit test
- Types are strings

These represent poor object-oriented design decisions because they relies on editing the entire code manually everytime a new type is introduced, which can result in errors that can't be properly checked.
Having single responsibility in code and basically an open/closed violation can result in changing all the code as it's a continuous conditional statement.
Having no validation can make values incorrect such as hours can be negative due to no validation.
Since everything is dependent on console and read/write controls Unit testing our implementation is difficult and having types as strings can result in miss-spelling which can destroy much of the implementation. 