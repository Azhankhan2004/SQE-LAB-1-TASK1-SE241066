# Test Plan: University Student Portal - Course Registration Module

**Prepared by:** Azhan Khan (SE-241066)

## 1. Introduction

This plan describes how the Course Registration module of the University Student Portal will be tested. The module lets a logged-in student add and drop courses for a semester.

## 2. Objectives

- Check that a student can add a course that is open and has free seats.
- Check that full, closed and duplicate courses cannot be added.
- Check that a student cannot register for more than 6 courses in a semester.
- Check that a course can be dropped only before the drop deadline.

## 3. Scope

**In scope:** adding a course, seat availability check, 6-course limit, duplicate course check, dropping a course before and after the deadline, and the messages shown for each case.

**Out of scope:** login, fee payment, timetable clash checks, transcript, and performance or load testing.

## 4. Requirements to be Tested

| ID | Requirement |
|----|-------------|
| REQ-01 | A logged-in student can add a course that is open and has seats available |
| REQ-02 | A course that is full cannot be added |
| REQ-03 | A student cannot register for more than 6 courses in a semester |
| REQ-04 | The same course cannot be added twice |
| REQ-05 | A student can drop a registered course before the drop deadline |

## 5. Test Approach

- Manual testing using test cases written in a spreadsheet (lab02-course-registration.xlsx).
- Both positive and negative test cases will be written for every area.
- Boundary value testing will be used for the course limit (6th course allowed, 7th course refused) and for seats (last free seat).
- A Requirements Traceability Matrix (RTM) will confirm that every requirement has at least one test case.
- Defects will be recorded in GitHub Issues.

## 6. Test Environment

- Windows laptop with the latest Google Chrome.
- Test site of the Student Portal (not the live site).
- Test account: Student ID S1001 (password Pass@123).
- Test courses: SE-301 (open, free seats), SE-305 (1 seat left), SE-410 (closed), CS-201 (full), MT-202, HU-101 and CS-305.
- A drop deadline date set on the test site so that tests can run before and after it.

## 7. Roles

| Role | Name | Responsibility |
|------|------|----------------|
| Test Lead | Azhan Khan | Prepares the plan and reviews results |
| Tester | Azhan Khan | Writes and runs the test cases and reports defects |

## 8. Schedule

| Activity | Day |
|----------|-----|
| Write the test plan | Day 1 |
| Write test cases and RTM | Day 2 |
| Run the test cases | Day 3 to 4 |
| Report the results | Day 5 |

## 9. Entry and Exit Criteria

**Entry:** requirements approved, test site ready, test account and test courses created, drop deadline configured.

**Exit:** all test cases run, no open High priority defects, and every requirement has at least one test case (100% coverage in the RTM).

## 10. Risks

| Risk | What we will do |
|------|-----------------|
| Test site is not available | Ask the developers for a backup test server |
| Seat counts change while testing | Reset the test courses before each test run |
| Drop deadline cannot be changed on the test site | Ask the admin to set a test deadline or use two test semesters |
| Requirements change | Update the test cases and the RTM |

## 11. Deliverables

Test plan (test-plan.md), test cases and RTM (lab02-course-registration.xlsx), and the defect list.
