package com.semanticsquare.thrillio.entities;

import com.semanticsquare.thrillio.constants.BookGenre;
import com.semanticsquare.thrillio.managers.BookmarkManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class BookTest {

    @Test
    void isKidFriendlyEligible() {
        Book book = new Book();
        //test 1: Philosophy genre -- false
        book = BookmarkManager.getInstance().createBook(4000,	"Walden",	1854,"Wilder Publications", new String[] {"Henry David Thoreau"}, BookGenre.PHILOSOPHY,	4.3);
        Boolean isKidFriendlyEligible = book.isKidFriendlyEligible();
        assertFalse(isKidFriendlyEligible, "For philosophy genre, isKidFriendlyEligible should return false");

        //test 2: Self-help genre -- false
        book = BookmarkManager.getInstance().createBook(4000,	"Walden",	1854,"Wilder Publications", new String[] {"Henry David Thoreau"}, BookGenre.SELF_HELP,	4.3);
        isKidFriendlyEligible = book.isKidFriendlyEligible();
        assertFalse(isKidFriendlyEligible, "For self-help genre, isKidFriendlyEligible should return false");

    }
}