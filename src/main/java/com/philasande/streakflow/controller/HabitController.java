package com.philasande.streakflow.controller;

import com.philasande.streakflow.model.Habit;
import com.philasande.streakflow.repository.HabitRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/habits")
@CrossOrigin(origins = "*")
public class HabitController {

    private final HabitRepository habitRepository;

    // Constructor injection
    public HabitController(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    // Get all habits
    @GetMapping
    public List<Habit> getAllHabits() {
        return habitRepository.findAll();
    }

    // Health check endpoint
    @GetMapping("/health")
    public String healthCheck() {
        long count = habitRepository.count();
        return "✅ StreakFlow API is running successfully with SQLite!\n" +
               "Total habits tracked: " + count;
    }

    // Create a new habit
    @PostMapping
    public Habit createHabit(@RequestBody Habit habit) {
        return habitRepository.save(habit);
    }

    // Mark habit as completed today
    @PostMapping("/{id}/complete")
    public ResponseEntity<String> completeHabit(@PathVariable Long id) {
        return habitRepository.findById(id)
                .map(habit -> {
                    boolean wasAlreadyCompleted = habit.getCompletedDates().contains(LocalDate.now());
                    habit.markCompleted();
                    habitRepository.save(habit);

                    if (wasAlreadyCompleted) {
                        return ResponseEntity.ok("Habit '" + habit.getName() + "' was already completed today. Streak remains at " 
                                + habit.getCurrentStreak());
                    } else {
                        return ResponseEntity.ok("✅ Habit '" + habit.getName() + "' completed successfully! " 
                                + "Current streak: " + habit.getCurrentStreak() 
                                + " | Longest streak: " + habit.getLongestStreak());
                    }
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete a habit
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteHabit(@PathVariable Long id) {
        if (habitRepository.existsById(id)) {
            habitRepository.deleteById(id);
            return ResponseEntity.ok("✅ Habit with ID " + id + " has been successfully deleted.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}