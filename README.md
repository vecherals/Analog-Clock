# Analog-Clock
OverviewA fully working analog clock simulation built using Java Graphics. The program draws a complete clock face with numbers and dynamically updates the hour, minute, and second hands in real time based on the system time. This project serves as a practical demonstration of fundamental Object-Oriented Programming (OOP) concepts, including inheritance, polymorphism, abstraction, and composition.

Features
Real-Time Display: Accurately retrieves and displays the current system time using java.time.LocalTime.

Manual Threading Animation: Creates a precise 1-second "tick" effect using a custom thread and manual Runnable implementation rather than a standard Timer.

Dynamic Graphics: Utilizes paintComponent and Graphics2D to smoothly redraw the moving hands dynamically as time passes


Technical Architecture & OOP Design
Abstraction and Inheritance: * The core is an abstract ClockHand class that stores shared properties such as length, width, color, and angle

It features a shared draw() method but leaves the calculateAngle() method abstract.

Specific subclasses (HourHand, MinuteHand, and SecondHand) extend this base class, inheriting the drawing logic but implementing their own unique rules for how their angles move.

Polymorphism: * The ClockPanel stores all the hands through their base ClockHand type.
The panel uniformly calls calculateAngle() and draw() on each object without needing to know its specific subclass, allowing Java's polymorphism to execute the correct overriding method.

Composition: * The ClockPanel acts as the main controller that brings the application together.

It is composed of one ClockFace object and three ClockHand objects.


Implementation Details
Geometry Calculations: Hand angles are mathematically calculated based on the time (e.g., seconds × 6°, minutes × 6°). The calculated angles are converted to radians and shifted by -90° to ensure the hands correctly originate at the 12 o'clock position at the top of the panel. Endpoints are then determined from the center using Math.cos() and Math.sin()

Threading Logic: Animation is handled manually inside the ClockPanel constructor by starting a new Thread. The run() method contains an infinite while(true) loop that fetches the current time, recalculates all angles, triggers repaint(), and then calls Thread.sleep(1000) to pause for exactly one second before the next update.
