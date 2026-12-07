# Observer Pattern: Weather Station

This folder demonstrates the Observer pattern with a weather station and two display devices. The station is the subject (publisher); displays are observers (subscribers). When the station's weather changes, it pushes the new value to every observer currently registered with it.

## Classes and responsibilities

- `Subject` defines the operations for registering and removing observers and notifying them.
- `Observer` defines the `update(String weather)` callback that a subject uses to deliver a weather update.
- `WeatherStation` implements `Subject`. It stores observers in a list, holds the current weather string, and notifies each observer when `setWeather` is called.
- `PhoneDisplay` and `TVDisplay` implement `Observer`. Each stores the received weather and prints a display-specific message.
- `WeatherApp` wires the objects together and demonstrates registration, updates, and removal.

## How an update flows

1. `WeatherApp` creates a `WeatherStation` and registers a `PhoneDisplay` and a `TVDisplay`.
2. Each call to `setWeather` changes the station's weather and immediately calls `notifyObservers`.
3. The station iterates its observer list and calls `update` on each observer, passing the new weather string.
4. Each display saves the new value and prints it.
5. After the TV display is removed, later updates are delivered only to the phone display.

The app sends `Sunny`, `Rainy`, and `Cloudy` while both displays are registered, then removes the TV and sends `Windy`. This produces seven lines: one from each display for the first three updates, followed by one from the phone display for the last update. For example:

```text
Phone Display: Weather updated - Sunny
TV Display: Weather updated - Sunny
```

The remaining lines follow the same format for `Rainy`, `Cloudy`, and `Windy`; the TV does not print the final update.

## Pattern takeaways and example limitations

- The station depends on the `Observer` interface rather than specific display classes, so other observer implementations can be added without changing its notification logic.
- Observers receive updates only after registration and stop receiving them after removal. The station does not send its current value automatically when an observer is added.
- Notification is synchronous and follows list order; `setWeather` does not return until the observers' `update` methods finish.
- This teaching example does not validate `null` observers or weather values, prevent duplicate registrations, or handle observers changing the list during notification. It is not designed as a thread-safe event system.

Run the example by executing `BehaviouralDesignPattern.ObserverPattern.WeatherApp` after compiling the project.