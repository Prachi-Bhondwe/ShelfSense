
package com.safeshelf.service;

import com.safeshelf.model.GroceryItem;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ExpiryChecker {

    public String checkExpiry(GroceryItem item) {

        LocalDate today = LocalDate.now();

        LocalDate expiryDate = item.getExpiryDate();

        long daysLeft = ChronoUnit.DAYS.between(
                today, expiryDate
        );

        if (daysLeft < 0) {

            return "EXPIRED";

        } else if (daysLeft == 0) {

            return "EXPIRES TODAY";

        } else if (daysLeft <= 3) {

            return "EXPIRING SOON";

        } else {

            return "FRESH";
        }
    }
}

