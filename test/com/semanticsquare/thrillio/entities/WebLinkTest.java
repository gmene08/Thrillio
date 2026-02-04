package com.semanticsquare.thrillio.entities;

import com.semanticsquare.thrillio.managers.BookmarkManager;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;
class WebLinkTest {

    @org.junit.jupiter.api.Test
    void isKidFriendlyEligible() {
        // test 1: porn in url -- false
        WebLink webLink = BookmarkManager.getInstance().createWebLink(2000, "Taming Tiger, Part 2", "http://www.javaworld.com/article/2072759/core-java/taming-tiger--part-2-porn.html", "http://www.javaworld.com");
        boolean isKidFriendlyEligible = webLink.isKidFriendlyEligible();
        assertFalse(isKidFriendlyEligible, "For porn in url - isKidFriendlyEligible() must return false");

        //test 2: porn in title -- false
        webLink =  BookmarkManager.getInstance().createWebLink(2000, "Taming porn, Part 2", "http://www.javaworld.com/article/2072759/core-java/taming-tiger--part-2.html", "http://www.javaworld.com");
        isKidFriendlyEligible = webLink.isKidFriendlyEligible();
        assertFalse(isKidFriendlyEligible, "For porn in title - isKidFriendlyEligible must return false");

        //test 3: adult in host -- false
        webLink = BookmarkManager.getInstance().createWebLink(2000, "Taming Tiger, Part 2", "http://www.javaworld.com/article/2072759/core-java/taming-tiger--part-2.html", "http://www.javaadult.com");
        isKidFriendlyEligible = webLink.isKidFriendlyEligible();
        assertFalse(isKidFriendlyEligible, "For adult in host - isKidFriendly must return false");

        //test 4: adult in url, but not in host -- true
        webLink = BookmarkManager.getInstance().createWebLink(2000, "Taming Tiger, Part 2", "http://www.adultworld.com/article/2072759/core-java/taming-tiger--part-2.html", "http://www.javaworld.com");
        isKidFriendlyEligible = webLink.isKidFriendlyEligible();
        assertTrue(isKidFriendlyEligible, "For adult in host, but not host part - isKidFriendly must return true");

        //test 5: adult in title only -- true
        webLink = BookmarkManager.getInstance().createWebLink(2000, "Taming Adult, Part 2", "http://www.javaworld.com/article/2072759/core-java/taming-tiger--part-2.html", "http://www.javaworld.com");
        isKidFriendlyEligible = webLink.isKidFriendlyEligible();
        assertTrue(isKidFriendlyEligible, "For adult in title - isKidFriendly must return true");
    }
}