# Overview

I wrote this terminal-based schedule-planner in Java to practice how to use the language and also I added support to notifications for linux using the package included by some linux distributions called `libnotify-bin`, calling it with the command `notify-send [title] [message]`.

This software allowed me to practice how to call system's libraries on linux since a lot of the internet infrastructure runs on linux.

My purpose with this software is to help people to add, update and remove tasks, and generates a report of completed and failed tasks, allowing them to track their habits and improve themselves while I also learn how to create programs for linux. 

[Software Demo Video](https://www.loom.com/share/7cf7eb6c06074b53837ea25bcb013421)

# Development Environment

## Tools
- javac 25.0.5.1 (compiler for linux)
- java | openjdk 25.0.5.1 (runtime for linux)

## Programming language
- Java

## System Libraries
I used `libnotify-bin` to send notifications on linux.

# Useful Websites

- [w3schools](https://www.w3schools.com/java/)
- [dev.java](https://dev.java/learn/)

# Future Work

- Support for native notifications on Windows
- Support for native notifications on MacOs
- Save tasks in a database intead of a csv file
