
// Scenario
// You are part of a security analytics team for SkySecure Airlines.
// Recently, the airline’s digital boarding pass system detected unusual passenger behavior patterns. You’ve been given large datasets of passenger check-ins, seat assignments, and baggage weights.

// You must investigate potential fraud and suspicious activity hidden in the data.
// The challenge is that time is limited, and you have to process massive datasets without using unnecessary space.

// Dataset Context
// Passenger Boarding Timestamps – array of boarding times (in minutes from start of the day) sorted in ascending order.

// Passenger Seat Codes – alphanumeric seat codes like "12A", "14C", "14D", etc.

// Baggage Weights – array of integers representing weights in kilograms.

// Flight Check-in Logs – large array of passenger IDs in the order they scanned their boarding passes.

// Questions
// Q1.
// Security suspects that on Flight AI203, a group of passengers boarded within a small time gap to avoid detection.
// Given the list of boarding times (sorted) and a time window k minutes, find the maximum number of passengers that boarded within any k-minute period.

// Q2.
// For safety reasons, each passenger’s baggage weight must not exceed a certain limit. But security wants to know if two passengers together carried baggage that exceeded maxWeight.
// Given a sorted array of baggage weights, find if there exists a pair whose combined weight is exactly equal to maxWeight.

// Q3.
// The airline wants to detect seat hijacking attempts where two passengers swap seats during boarding. Given the boarding seat codes in the order passengers boarded, and knowing that the correct seat order is sorted alphanumerically, find how many swaps occurred.

// Q4.
// A suspicious traveler checked in multiple times under different names. Given the passenger IDs in order of check-in, find the longest sequence without any repeated ID.

// Q5.
// Security suspects that a passenger carried several lightweight bags to bypass the weight limit. Given the array of baggage weights and a target sum, find the shortest continuous range of baggage that adds up to exactly the target weight.
