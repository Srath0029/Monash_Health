# Monash Patient Management System (MPMS)

## Project Overview

The Monash Patient Management System (MPMS) is a Java-based text-interface patient management system that implements core functionalities including patient appointment management, administrative features, and report generation.

## Implemented Features

### Feature 1: Authentication System
- ✅ Patient Login (patient1@student.monash.edu / patient2@student.monash.edu, Password: Monash1234!)
- ✅ Administrator Login (admin@monash.edu, Password: Admin1234!)

### Feature 2: Appointment Scheduling and Booking
- ✅ View available appointment slots
- ✅ Filter by date, GP, clinic suburb
- ✅ Appointment booking functionality
- ✅ Booking confirmation and process
- ✅ Conflict detection

### Feature 3: Patient Profile and Appointment Management
- ✅ Review upcoming appointments (Feature 3-2)
- ✅ Appointment cancellation (Feature 3-3)
- ✅ Review previous appointments (Feature 3-4)

### Feature 4: Status Dashboard (New Implementation)
- ✅ Feature 4.2: Clinic Patient Report
- ✅ Feature 4.3: Appointment Reason Distribution Report


### Feature 5: Administrative Management (New Implementation)
- ✅ Clinic and GP management
- ✅ Capacity and availability management
- ✅ Appointment cancellation
- ✅ Appointment slot management
- ✅ Availability statistics

## System Architecture

### Core Class Structure

1. **User Management**
    - `User` (Abstract base class)
    - `Patient` (Patient class)
    - `Admin` (Administrator class)

2. **Medical Entities**
    - `Clinic` (Clinic class)
    - `GP` (General Practitioner class)
    - `Appointment` (Appointment class)

3. **Controller Classes**
    - `AuthController` (Authentication controller)
    - `ApplicationController` (Application controller)
    - `ReportController` (Report controller)
    - `AdminController` (Administrator controller)

4. **Utility Classes**
    - `Constants` (Constants class)
    - `CancellationResult` (Cancellation result class)
    - `ListOfClinics` (Clinic list utility class)

## Installation and Setup Guide

### System Requirements
- Java 17 or higher
- Recommended IDE: IntelliJ IDEA or Eclipse

### Installation Steps

1. **Download Project Files**
   ```
   Ensure all Java files are in the same directory
   ```

2. **Compile the Project**
   ```bash
   javac *.java
   ```

3. **Run the System**
   ```bash
   java MPMSystem
   ```

### Test Accounts

#### Patient Accounts
- Email: `patient1@student.monash.edu`
- Password: `Monash1234!`

- Email: `patient2@student.monash.edu`
- Password: `Monash1234!`

#### Administrator Account
- Email: `admin@monash.edu`
- Password: `Admin1234!`

## User Guide

### Patient Features
1. **Login** - Use provided patient credentials to log in
2. **Appointment Booking** - Browse available slots and book appointments
3. **My Appointments** - View upcoming and previous appointments
4. **Cancel Appointments** - Cancel upcoming appointments

### Administrator Features
1. **Login** - Use administrator credentials to log in
2. **Status Dashboard** - Generate various reports
    - GP Patient Reports
    - Clinic Patient Reports
    - Appointment Reason Distribution Reports
3. **Administrative Management**
    - Clinic Management (Create, Update, Delete)
    - GP Management (Create, Update, Delete, Assign)
    - Appointment Slot Management
    - View Availability Statistics
4. **Cancel Patient Appointments** - Administrators can cancel patient appointments

## Key Features

### Reporting System
- **GP Patient Report**: Shows number of patients handled by each GP within specified time periods
- **Clinic Patient Report**: Shows patient handling statistics and peak hour analysis for each clinic
- **Appointment Reason Distribution**: Shows percentage distribution of different appointment reasons
- **Export Functionality**: Supports CSV and TXT format exports

### Administrative Functions
- **Clinic Management**: Complete CRUD operations
- **GP Management**: Including specialization, availability and other detailed information management
- **Appointment Slots**: Flexible slot creation and management
- **Statistical Analysis**: Real-time availability statistics

### Data Validation
- Appointment conflict detection
- Time window validation (2-hour booking cutoff time)
- Cancellation policy enforcement (24-hour free cancellation)

## File Structure
```
MPMS/
├── Admin.java
├── AdminController.java
├── Appointment.java
├── ApplicationController.java
├── AuthController.java
├── CancellationResult.java
├── Clinic.java
├── Constants.java
├── GP.java
├── ListOfClinics.java
├── MPMSystem.java
├── Patient.java
├── ReportController.java
├── User.java
└── README.md
```

## Troubleshooting

### Common Issues

1. **Compilation Errors**
    - Ensure you are using Java 17 or higher
    - Check that all files are in the same directory

2. **Login Failures**
    - Confirm you are using the correct email and password
    - Note that passwords are case-sensitive

3. **Appointment Conflicts**
    - The system automatically detects time conflicts
    - Ensure appointment time is at least 2 hours in the future

4. **Report Export Failures**
    - Check file write permissions
    - Ensure sufficient disk space

### Technical Support
If you encounter issues, please check:
1. Java version compatibility
2. File permission settings
3. Error messages in console output

## Development Notes

### Design Patterns
- **MVC Architecture**: Clear separation of model, view, and controller
- **Singleton Pattern**: Unified management of controller classes
- **Factory Pattern**: Standardized object creation

### Code Standards
- Complete Javadoc documentation
- Exception handling
- Input validation
- Modular design

### Extensibility
The system design supports:
- Adding new user types
- Extending report types
- Adding new validation rules
- Integration with external APIs

## Project Status
- ✅ Feature 1: Authentication System
- ✅ Feature 2: Appointment Scheduling and Booking
- ✅ Feature 3: Patient Profile and Appointment Management (Partial)
- ✅ Feature 4: Status Dashboard (Complete Implementation)
- ✅ Feature 5: Administrative Management (Complete Implementation)

Unimplemented Features:
- Feature 1-1: Patient Registration
- Feature 3-1: Edit Patient Profile
- Feature 3-5: Inbox Center

## Known Issues
- Lambda expressions may require variables to be declared as `final` or effectively final
- Some date parsing operations may need additional validation
- File export operations require appropriate system permissions
