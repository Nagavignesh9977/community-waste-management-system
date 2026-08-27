# ♻️ Community Waste Management System

A Java-based console application for managing household recycling activities and encouraging sustainable waste management through an Eco-Points reward system.

## 📌 Overview

The Community Waste Management System allows users to register households, record recycling activities, calculate Eco-Points based on recyclable waste, view household recycling information, and generate community-level reports.

The system supports recyclable materials such as:

- Plastic
- Glass
- Metal
- Paper

Each recycling event records the material type, weight, date, and Eco-Points earned.

## 🎯 Objectives

- Manage household registration within a community.
- Track household recycling activities.
- Calculate Eco-Points for recyclable waste.
- Monitor the total recyclable waste collected.
- Identify households with the highest Eco-Points.
- Generate community recycling reports.
- Save household data using Java serialization.

## 🚀 Features

### 🏠 Household Registration

Users can register households using:

- Household ID
- Household Name
- Address

The system automatically records the household joining date and prevents duplicate household IDs.

### ♻️ Recycling Event Tracking

Users can record recycling events for registered households.

Supported materials:

- Plastic
- Glass
- Metal
- Paper

Each recycling event contains:

- Material Type
- Weight in Kilograms
- Recycling Date
- Eco-Points

### ⭐ Eco-Points System

Eco-Points are calculated according to the recyclable waste weight.

```text
Eco-Points = Weight × 10
