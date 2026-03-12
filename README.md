# Cron Job Scheduler
[![Build Status](https://travis-ci.org/travis-ci/travis-web.svg?branch=master)](https://travis-ci.org/travis-ci/travis-web)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.travis-ci/travis-web.svg)](https://mvnrepository.com/artifact/io.github.travis-ci/travis-web)

## Overview
A production-ready Java project for scheduling and managing cron jobs.

## Installation
1. Clone the repository
2. Build the project using `./gradlew build`
3. Run the application using `java -jar build/libs/CronJobScheduler-1.0.jar`

## Usage
1. Configure the cron jobs in the `config.properties` file
2. Run the application and the scheduled jobs will be executed

## API Documentation
The API provides the following endpoints:
* `GET /jobs`: Retrieves a list of all scheduled jobs
* `POST /jobs`: Creates a new scheduled job
* `GET /jobs/{id}`: Retrieves a specific scheduled job
* `PUT /jobs/{id}`: Updates a specific scheduled job
* `DELETE /jobs/{id}`: Deletes a specific scheduled job

## Dependencies
The project uses the following dependencies:
* Java 11
* Spring Boot 2.5.4
* Apache Commons Lang 3.12.0
* JUnit 5.8.2