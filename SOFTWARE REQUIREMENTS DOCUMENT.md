

## SOFTWARE REQUIREMENTS DOCUMENT (SRD)

Project Name: KALAVIDARA-BALAGA  MindMatrix Industry Readiness
Programme · Android App Development using GenAI Internship
## Document Control
Document Title: Software Requirements Document (SRD) —  Kalavidara-
Balaga (Folk Artist Talent)
Document ID: SRD-KB-001
Version: v1.0 (Initial Draft)
Status: DRAFT
Prepared By:RISHIKA.N
Reviewed By External guide: Mr Tirumal Mutalikdesai
## Date Prepared: 27-04-26
Status at Preparation: Week 1 planning

- Introduction and Purpose
Traditional folk artists are an important part of India’s cultural heritage, but they
often lack visibility and consistent work opportunities. Most artists depend on
seasonal events and have limited access to digital platforms.
Kalavidara-Balaga is an Android-based application designed to provide a digital
platform for folk artists to showcase their talent, connect with clients, and
receive booking opportunities. It helps bridge the gap between rural artists and
urban event organizers.
## 1.1 Purpose
This document defines complete, testable requirements for the Kutira-Kushala
Android application, including:

Functional Requirements (FR-KK-XX)
Non-Functional Requirements (NFR)
## Use Cases
## Database Schema
UI Requirements
## Traceability Matrix
## 1.2 Scope
## In Scope:
- Artist profile creation
- Display of artist details (name, art form, contact)
- Portfolio display
- Direct contact (call feature)
- Basic browsing of artists
Out of Scope:
- Online booking system
- Payment integration
- Real-time database
- User authentication
## 1.3 Intended Audience
- Developers → To implement the system
- Guides → To review and evaluate
- Evaluators → To assess project completion

- Stakeholders and User Personas
## 2.1 Stakeholders
- Artists → Need visibility and opportunities
- Event Organizers → Need performers
- Developers → Build application
- Guides → Evaluate project
## 2.2 User Personas
## Persona 1: Folk Artist
- Goal: Get performance opportunities
- Problem: No exposure
- Expectation: Simple platform to showcase talent
## Persona 2: Event Organizer
- Goal: Find artists
- Problem: Hard to discover rural talent
- Expectation: Easy browsing and contact

## 3. System Architecture
- Frontend: XML-based UI
- Backend: Kotlin logic
- Communication: Android Intent API (call feature)
- Data: Static data (prototype level)

## Layer Components Role
UI XML Layouts Display user interface
Controller Activities (Kotlin) Handle user interactions
Logic Kotlin Classes Application logic & flow
Communication Android Intent API Enable calling feature
Data Static Data Store and display artist info

## 4. Functional Requirements
## SYSTEM REQUIREMENTS
## 1. Hardware Requirements
- Processor: Intel i3 or higher
- RAM: Minimum 4 GB
- Storage: At least 10 GB free space
- Device: Android smartphone (for testing)

## 2. Software Requirements
- Operating System: Windows 10/11 or macOS
## • Development Tool: Android Studio
## • Programming Language: Kotlin
- UI Design: XML
- SDK: Android SDK

- Emulator/Device: Android Emulator or Physical Device

## 3. Functional Requirements
- System should display list of artists
- System should show artist details (name, art form, contact)
- System should allow users to view artist profiles
- System should provide a call button to contact artists
- System should use simple navigation between screens

- Non-Functional Requirements
- Application should be user-friendly
- System should have fast response time
- App should be compatible with Android devices
- Interface should be simple and easy to understand
- System should be reliable for basic operations
## 5. Constraints
- Uses static data (no real-time database)
- No user authentication system
- Limited to basic features (prototype level)
- No payment or booking system

- Non-Functional Requirements


NFR ID Requirement Description
NFR-01 Application should be simple and easy to use
NFR-02 System should have minimal loading time
NFR-03 Compatible with Android devices
NFR-04 Provides reliable basic functionality
NFR-05 User-friendly interface

## 6. Use Case Register
UC ID Use Case Name Actor
UC-KB-01 View Artist Profiles User
UC-KB-02 Browse Artists User
UC-KB-03 Contact Artist User

## 7. Data Requirements
## Field Name Data Type Description
Name String Name of the artist
Art Form String Type of folk art performed
Contact Number String Phone number of the artist
Basic Details String Additional information about artist


- UI / UX Requirements
- Simple and clean design
- Easy navigation
- Minimal complexity
- Accessible for rural users

## 9. Requirements Traceability Matrix
## • Profile → Artist Display Screen
## • Contact → Call Feature
## • Listing → Home Screen

## 10. Acceptance Criteria & Sign-off
- All features implemented
- Application works without errors
- UI is user-friendly
- Functional requirements satisfied








