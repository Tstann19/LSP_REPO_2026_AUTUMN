### Explain why your proposed design is an improvement over the original implementation. Your explanation must reference your proposed CRC cards and address the design deficiencies identified in Part A.

This proposal design is significantly better than the original implementation because:

- It resolves the single responsibility as many of these cards are separated into classes. So, the the main code ReservationProcessor.java doesn't have to be changed if other code needs to be edited.
- It resolves adding new types to conditional statements as whether the facility or requester changes it's separated into it's own class so other conditionals aren't changed (CRC Facility & CRC Requester). 
- It resolves unit testing as the services are sent to respositiories and console statements are separated from each other.
- It resolves validation as each class would validate proper information accordingly.
- Lastly it resolves types are strings since each type can be defined in the class it is delgated to.