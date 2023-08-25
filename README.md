# FoodTruckChallenge

The goal of this exercise is to write a simple Android Application that will display information
about currently open
food trucks, given a source of food truck data from the City and County of San Francisco’s API.

## Data

The San Francisco City website hosts a public data source of food
trucks (https://data.sfgov.org/Economy-and-Community/Mobile-Food-Schedule/jjew-r69b). The data can
be accessed in a
number of forms, including JSON, CSV, and XML. How you access the data is up to you, but you can
find some useful
information about making an API request to this data source
here (https://dev.socrata.com/foundry/data.sfgov.org/bbb8-hzi6).

## The Problem

Write an Android application that connects to the data source provided above and displays the data.
Work through the
steps below to implement the application in stages. It’s worth reading through all the steps even if
you don’t make it
to the end. You should spend 3-4hrs on the task including writeup. We don’t necessarily expect you
to make it to the end
and prefer you concentrate on the quality of your implementation rather than completing all the
tasks.

1. Connect up to the data source and retrieve the data. We suggest you think carefully about how you
   architect this in
   order to achieve the following steps.
2. On the first screen, show a list of food trucks that are currently open. For example, if I opened
   the app at noon on
   a Friday, I would see a list with the details of all the food trucks that are open then. *In this
   list, please
   display the food truck name, address, description, and the times that they are open.*
3. Sort the list alphabetically by food truck name. Your app should launch to this list screen.
4. Add a second screen, display the currently open food trucks on a map. The map should be zoomed to
   fit all of the pins
   on the map. When a user selects a pin on the map, show them the details about the corresponding
   food truck. These
   details will again include the food truck name, address, description, and the times that they are
   open. The user
   should always be able to switch between this screen and the previous list view.

## Additional notes

- Use the screenshots provided in the example below as a model for what your UI should look like.
  There should be no
  need for you to create any icons or to design the UI yourself.
- Use of any external libraries or packages is permitted and encouraged.
- The only requirement is that the minimum sdk is set to 24.
- Kotlin is strongly preferred, if you are more comfortable in Java that’s also okay.

 <p align="center">
  <img src="screenshots/foodTrucksList.png" width="32%" />
  <img src="screenshots/foodTrucksMap.png" width="32%" /> 
  <img src="screenshots/foodTruckMapDetail.png" width="32%" />
</p>

## Nice to have

Include a few tests (anywhere from 2 - 5 test cases should suffice) demonstrating the testability
of your code.
**Tips**: Write code in such a way that it is easy to test in the first place. You can use
dependency
injection, protocols/interfaces to make your code more testable.

We’d like to be respectful of your time. And so as stated above, a few tests should suffice. This
is a nice to have and so your submission will not be penalized in case you run out of time and
couldn’t add tests

*Helpful Documentation*
https://developers.google.com/maps/documentation/android-sdk/start

## Solution

### Compile instructions

Open the  `local.properties`  in your project level directory, and then add the following code.
Replace  `YOUR_API_KEY`  with your API key.

`MAPS_API_KEY=YOUR_API_KEY`

### Implementation

- The architecture implemented is MVVM following the rules and principles of Clean
  Architecture. This is a good choice for Android projects that need to be maintainable, testable,
  and scalable
- All requirements have been developed
- Unit tests added
- Configuration changes are supported
- Libraries: Jetpack Navigation, Retrofit2, Google Maps, Flows, Coroutines, Dagger2

https://github.com/lucasgriotto/FoodTrucksChallenge-2023/assets/44008863/7f7581ae-3c65-47e2-9b46-64bc9bbe8bc4

### Features to implement

- Implementation of swipe refresh adding DiffUtil to the list adapter.

## Feedback of the process

I received
this: `I wanted to let you know I've received very positive feedback on your take home assignment and we'd like to set you up for the final interview series.`

After the technical and behavioural
interview: ` I wanted to let you know that we have completed our interviews and you are part of the final shortlist`

Final result: `I got the job`

## Developed By

* Lucas Griotto - <griottolucas@gmail.com>
