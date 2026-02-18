# Box Factory Management (JavaBasics_Task_121_V0.1)

## 📖 Description
This project demonstrates the use of the `this` keyword in Java to resolve naming conflicts between instance variables and method parameters.

The implementation follows a strict decoupled architecture with meaningful class naming to ensure that each component's purpose is clear.

## 📋 Requirements Compliance

**Task:** Set a box size using a method where parameter names overlap with field names.

**Key requirements:**
- Main class: `BoxFactoryApp`
- Account class: `FactoryBox`
- Method: `setDimensions(int boxSize)` using `this` keyword
- Logic: Instantiate `productBox`, call `setDimensions(10)`, and print the result
- Output chain: `init` → `logic` → `format` → `print`

## 🚀 Architectural Stack
- **Clean Chain Pattern**: `Init` → `Logic` → `Format` → `Print`
- **Shadowing Resolution**: Explicit use of `this`
- **Meaningful Naming**: All classes and methods named according to business domain (Box Factory)

## 🏗️ Implementation Details
- `BoxFactoryApp` serves as the starting trigger.
- `DataInitializer` handles the wiring of components.
- `FactoryBox` contains the state and the crucial `this` logic to avoid variable shadowing.

## 📋 Expected result

```text
Box size: 10
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── runner/
                    │   └── BoxFactoryApp.java
                    ├── init/
                    │   └── DataInitializer.java
                    ├── logic/
                    │   └── FactoryService.java
                    ├── model/
                    │   └── FactoryBox.java
                    ├── format/
                    │   └── ResultFormatter.java
                    └── print/
                        └── ConsolePrinter.java

Code
```java
package com.yurii.pavlenko.runner;

import com.yurii.pavlenko.init.DataInitializer;

public class BoxFactoryApp {
    public static void main(String[] args) {
        DataInitializer.startProductionProcess();
    }
}
```
```java
package com.yurii.pavlenko.model;

public class FactoryBox {
    public int boxSize;
    public void setDimensions(int boxSize) {
        this.boxSize = boxSize;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
