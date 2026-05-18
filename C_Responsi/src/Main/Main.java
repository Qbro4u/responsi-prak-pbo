package Main;

import View.Kredit.ViewData;
import Model.KoneksiDB;
import Controller.MainController;

public class Main {
    public static void main(String[] args) {
        ViewData view = new ViewData();
        KoneksiDB db = new KoneksiDB();
        MainController control = new MainController(view, db);
        
    }
}