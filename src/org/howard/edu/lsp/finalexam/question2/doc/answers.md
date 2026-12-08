### Identify the design patterns used and explain how your implementation demonstrates them. Justify your design choices and explain how the patterns work together. Refer to your actual implementation.

The Factory Method was used for this design and this is shown by DocumentGenerator being reliant on Documents. 

I did it this way as PDF, TEXT, and WORD are all different types of documents so decoupling would've been great to use here, it prevents conditional statements since everything is a type, and it would follow the Open/Closed principle since they are types.

### Suppose Howard University introduces two additional document formats: HTML and CSV. All document generators must continue to share the same document registry. Explain what changes would be necessary in your actual refactored implementation to accommodate these new requirements. Identify the specific classes, interfaces, and methods that would need to be added or modified. You are not required to implement these changes.

The necessary changes that need to occur are adding HTML an CSV to Documents.java so they are valid documents, then add them to DocumentCreator.java so they can be created into a new document, and lastly add them as a type in DocumentGenerator.java. 

Class HTMLDocument
Class CSVDocument etc.