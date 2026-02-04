package com.semanticsquare.thrillio;

import com.semanticsquare.thrillio.bgjobs.WebpageDownloaderTask;
import com.semanticsquare.thrillio.entities.Bookmark;
import com.semanticsquare.thrillio.entities.User;
import com.semanticsquare.thrillio.managers.BookmarkManager;
import com.semanticsquare.thrillio.managers.UserManager;

import java.util.List;

public class Launch {
    private static List<User> users;
    private static List<List<Bookmark>> bookmarks;

    private static void LoadData() {
        DataStore.loadData();
        System.out.println("1. Loading data...");
        users = UserManager.getInstance().getUsers();
        bookmarks = BookmarkManager.getInstance().getBookmarks();
        //PrintUsers();
        //PrintBookmarks();
    }

    private static void PrintBookmarks() {
        for(List<Bookmark> bookmarkList : bookmarks){
            for(Bookmark bookmark : bookmarkList){
                System.out.println(bookmark.toString());
            }
        }
    }


    private static void PrintUsers() {
        for (User user : users) {
            System.out.println(user.toString());
        }
    }
    private static void start() {
        //System.out.println("2. Bookmarking...");
        for(User user : users){
            View.browse(user, bookmarks);
        }
    }

    public static void main(String[] args) {
        LoadData();
        start();

        runDownloaderJob();
    }

    private static void runDownloaderJob() {
        WebpageDownloaderTask task = new WebpageDownloaderTask(true);
        (new Thread(task)).start();
    }


}
