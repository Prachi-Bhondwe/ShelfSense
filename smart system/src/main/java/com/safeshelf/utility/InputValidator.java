

package com.safeshelf.utility;

import java.time.LocalDate;

public class InputValidator {

    public boolean isValidName(String name) {

        return name != null && !name.trim().isEmpty();
    }

    public boolean isValidId(int id) {

        return id > 0;
    }

    public boolean isValidQuantity(double quantity) {

        return quantity >= 0;
    }

    public boolean isValidPrice(double price) {

        return price >= 0;
    }

    public boolean isValidExpiryDate(
            LocalDate purchaseDate,
            LocalDate expiryDate) {

        return purchaseDate != null
                && expiryDate != null
                && !expiryDate.isBefore(purchaseDate);
    }
}
