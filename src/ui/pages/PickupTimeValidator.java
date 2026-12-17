package ui.pages;

import data.AppException;
import java.time.LocalDate;
import java.time.LocalDateTime;

final class PickupTimeValidator {
    private PickupTimeValidator() {}

    static void validate(LocalDate selectedDate, String slot, LocalDateTime now)
            throws AppException {
        if (selectedDate.isBefore(now.toLocalDate())) {
            throw new AppException("Pickup date cannot be in the past. Please select a future date.");
        }

        if (selectedDate.isEqual(now.toLocalDate()) && slot != null) {
            int currentHour = now.getHour();
            if (slot.contains("Morning") && currentHour >= 10) {
                throw new AppException("Morning slot has already passed for today. Please choose another slot or date.");
            } else if (slot.contains("Afternoon") && currentHour >= 15) {
                throw new AppException("Afternoon slot has already passed for today. Please choose another slot or date.");
            } else if (slot.contains("Evening") && currentHour >= 19) {
                throw new AppException("Evening slot has already passed for today. Please choose tomorrow or later.");
            }
        }

        if (slot == null) {
            throw new AppException("Please select a time slot.");
        }
    }
}
