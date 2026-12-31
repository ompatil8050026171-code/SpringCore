# Spring Core - Plane Simulation

A simple Java project that demonstrates **Spring Core (IoC Container)**, **Interface-based Inheritance**, and **Loose Coupling** using three types of aircraft: Cargo, Passenger, and Fighter planes.

---

## Project Structure

```
SpringCore
├── src/main/java
│   ├── com.Main.Class
│   │   └── SpringCore.java          # Entry point, loads Spring container
│   ├── com.Model.Class
│   │   ├── CargoPlane.java          # Implements Plane
│   │   ├── PassengerPlane.java      # Implements Plane
│   │   └── FighterPlane.java        # Implements Plane
│   └── com.Plane.Interfacce
│       └── Plane.java               # Common interface
├── src/main/resources
│   └── beans.xml                    # Spring bean configuration
├── Screenshots
│   ├── MainClass.png
│   ├── CargoPlane.png
│   ├── PassengerPlane.png
│   ├── FighterPlane.png
│   └── Output.png
├── pom.xml                          # Maven dependencies
└── target/
```

---

## Concepts Used

### 1. Interface Inheritance
All plane classes implement the common `Plane` interface, which defines the same contract for every aircraft:

```java
public interface Plane {
    void takeOff();
    void flying();
    void landed();
}
```

Each concrete class provides its own behavior:

![CargoPlane](Screenshots/CargoPlane.png)
![PassengerPlane](Screenshots/PassengerPlane.png)
![FighterPlane](Screenshots/FighterPlane.png)

### 2. Loose Coupling
`SpringCore` never creates plane objects with `new`. It only depends on the `Plane` interface, and Spring decides which concrete object to inject. This means:
- The main class does not know how each plane is implemented.
- A new plane type can be added without changing the main class logic.
- Implementations can be swapped by editing `beans.xml` only.

### 3. Inversion of Control (IoC) with Spring
Spring creates and manages the plane objects based on `beans.xml`. The main class asks the container for a bean instead of instantiating it:

```java
ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
Plane p = context.getBean(CargoPlane.class);
```

---

## Configuration (`beans.xml`)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       https://www.springframework.org/schema/beans/spring-beans.xsd">

    <bean class="com.Model.Class.CargoPlane"/>
    <bean class="com.Model.Class.PassengerPlane"/>
    <bean class="com.Model.Class.FighterPlane"/>

</beans>
```

---

## Main Class

`SpringCore.java` loads the Spring container and runs each plane through its flight cycle:

![Main Class](Screenshots/MainClass.png)

```java
public class SpringCore {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        Plane p = context.getBean(CargoPlane.class);
        p.takeOff();
        p.flying();
        p.landed();

        p = context.getBean(PassengerPlane.class);
        p.takeOff();
        p.flying();
        p.landed();

        p = context.getBean(FighterPlane.class);
        p.takeOff();
        p.flying();
        p.landed();
    }
}
```

---

## Output

![Output](Screenshots/Output.png)

```
CargoPlane took off
CargoPlane is Flying
CargoPlane has Landed Sucessfully
PassengerPlane took off
PassengerPlane is Flying
PassengerPlane has Landed Sucessfully
FighterPlane took off
FighterPlane is Flying
FighterPlane has Landed Sucessfully
```

---

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/SpringCore.git
   ```
2. Open the project in Eclipse or IntelliJ IDEA as a **Maven project**.
3. Let Maven download the dependencies from `pom.xml`.
4. Run `SpringCore.java` as a Java application.

---

## Requirements

- Java 17 (JRE System Library [JavaSE-17])
- Maven
- Spring Framework (Spring Context)

---

## Technologies

- Java
- Spring Core (IoC Container)
- Maven
- XML Configuration

---

## Author

**Your Name**
- GitHub: [@your-username](https://github.com/ompatil8050026171-code)
