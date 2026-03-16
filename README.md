# Lab2-sw-quality - ISO/IEC 25010 Evaluation System

This project is a software quality measurement tool developed for **SENG 272 Lab 2**. It evaluates software systems based on the **ISO/IEC 25010** standard using **ISO/IEC 25023** metrics.

## Project Structure
- `src/`: Java source files.
- `Criterion.java`: Models individual metrics with score calculation.
- `QualityDimension.java`: Groups related criteria (ArrayList usage).
- `SWSystem.java`: Manages quality dimensions and overall score.
- `SWSystemData.java`: Factory class managing system data (HashMap usage).

## How to Run
1. Open the project in VS Code.
2. Navigate to `src/Main.java`.
3. Click **Run** to see the formatted Quality Evaluation Report.