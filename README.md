# Smart Consumer Glasses

## Introduction
A comprehensive project combining hardware and software components to create an intelligent consumer data collection and processing system.

This project integrates **ESP32-CAM video streaming** capabilities to read product barcodes and get information. And compare it with the same product on online via **Web crawling** so consumer can make reasonable decision.

## Project Overview

This project consists of two main components:
- **Hardware Module**: ESP32-CAM based video streaming and sensor data collection
- **Software Module**: Web crawling system for consumer data collection and processing

## Features

### Hardware Components
- **ESP32-CAM Video Streaming**: AI Thinker-based camera module with Wi-Fi streaming capabilities
- **Sensor Integration**: DHT11 temperature and humidity sensor with Wi-Fi to test data transmission ()
- **Real-time Data Transmission**: HTTP-based sensor data transmission to remote server

### Software Components
- **Web Crawling**: Java-based Android application for scraping consumer product data
- **Data Extraction**: Automated extraction of product reviews, ratings, prices, and specifications from e-commerce platforms
- **Multi-threaded Processing**: Efficient data collection using background threads

## Technology Stack

### Hardware Development
- **Platform**: Arduino IDE
- **Microcontroller**: ESP32-CAM (AI Thinker)
- **Sensors**: DHT11 (Temperature & Humidity)
- **Communication**: Wi-Fi (802.11 b/g/n)
- **Libraries**: 
  - ESP32 Camera Library
  - ESP8266WiFi
  - DHT Sensor Library

### Software Development
- **Language**: Java
- **Platform**: Android
- **Libraries**: 
  - Jsoup (HTML parsing)
  - Android SDK

### Development Tools
- Java
- Arduino
- Git
- Trello

## Project Structure

```
smart-consumer-glasses/
├── arduino/
│   ├── video_streaming.ino          # ESP32-CAM video streaming implementation
│   ├── wifi_sense_test.ino          # Wi-Fi sensor data transmission
│   ├── circuit.PNG                  # Circuit diagram
│   ├── conceptual drawing.PNG       # Conceptual design
│   └── video_steaming_test.jpg     # Video streaming test result
├── crawling/
│   ├── crawling.java                # Web crawling implementation
│   ├── crawling test 1.PNG         # Test result screenshot
│   └── crawling test 2.png         # Test result screenshot
└── README.md
```