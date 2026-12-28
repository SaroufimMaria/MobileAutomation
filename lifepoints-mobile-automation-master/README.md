# lifepoints-mobile-automation

## About The Project

### Technical Aspect
#### Tools & Technologies
The project is using:
- **Cucumber** as the BDD Framework and for Reporting.
- **Gherkin** to write the cucumber scenarios in a _Business Readable, Domain Specific Language_
- **Appium** as the mobile automation library
- **Java** as a programming language
- **Maven** as a building automation tool
- **Log4J2** as a logging framework
- **JUnit and TestNG** as the unit test management tool
- **IntelliJ** IDE to write and run the code

#### Framework Plan
The project is designed using **Page Object Model** to support both Android and iOS. It is **behavioral driven**, and supports **CI/CD integration** as well as **parallel execution** and parallel logging.

To debug fast, failed scenario will be screen-captured and screen-recorded, and will be saved in a folder. Moreover, the project supports **Cucumber-HTML-Reporter plugin** for detailed reporting.

On another hand, the project can be executed from the command line using Maven, and the Appium server starts programmatically.

### Business Aspect
This project is created for testing the LifePoints Mobile app on both iOS and Android platforms.

It goes through all the app's features, and test all the translations, APIs, deepLinks, and webViews. 

## Pre-Installations
### On Mac
Install Appium + node + npm + node + uiAutomator2 
+ developer mode on for both

## Setting Up iOS and Android devices
### iOS Real Device Setup - Configure WebDriverAgent
#### (Make sure developer mode is activated)

1. *On the command line* run % brew install libimobiledevice --HEAD
2. *On the command line* run % npm install -g ios-deploy
3. *On the command line* run % Open /usr/local/lib/node_modules/appium/node_modules/appium-xcuitest-driver/WebDriverAgent 
4. Open the “WebDriverAgent.xcodeproj” file using Xcode 
5. In the files section,  double-click on the “WebDriverAgent Project” project to open the configuration file 
6. In the target section at the left of the file, select the “WebDriverAgentLib” target 
7. In the “Signing & Capabilities” tab, check the “Automatically manage signing” checkbox 
8. In the build settings at the top, chose the “WebDriverAgentLib” runner and the selected device 
9. Run the project 
10. In the target section at the left of the file, select the “WebDriverAgentRunner” target 
11. In the “Signing & Capabilities” tab, check the “Automatically manage signing” checkbox 
12. Select the “LIGHSPEED ONLINE RESEARCH LLC” team 
13. In the build settings at the top, chose the “WebDriverAgentRunner” runner and the selected device 
14. Run the project 
15. Install the LifePoints App on the device
16. *On the CLI* run % appium

P.S.: Check for the versions in the next sections

Now you can run this project successfully on iOS.

### Android Real Device Setup
#### (Make sure developer mode is activated)

... To be added ... 

##  Versions

#### This project works for the below versions:
> appium version 2.0.0beta and above

> Xcode version is 14.2
 
> iOS device version is 16.2
 
> appium java-client 8.3.0

## APPIUM PORTS

#### iOS:
- Running the appium CLI - “http://0.0.0.0:4723” port

#### Android:
- Running the appium desktop - “http://0.0.0.0:4724/wd/hub” port

##  Desired  Capabilities 

### iOS
The inserted capabilities should be filled depending on the used devices.

>{ 
> 
> “platformName”: “iOS”,
> 
>“platformVersion”: “”,
> 
>“deviceName”: “”,
> 
>“automationName”: “XCUITest”,
> 
>“app”: “”,
> 
>“noReset”: true,
> 
>“udid”: “”,
>
>“xcodeOrgId”: “”,
>
>“xcodeSigningId”: “iPhone Developer”
>
>}


### Android
The inserted capabilities should be filled depending on the used devices. 

>{
> 
> “platformName”: “Android”,
> 
>“deviceName”: “”,
> 
>“automationName”: “UiAutomator2”,
> 
>“udid”: “”,
> 
>“app”: “”
> 
>}
