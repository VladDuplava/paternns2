package behavioral;

import java.util.ArrayList;
import java.util.List;


// Підписка на вихід нового iPhone в Apple Store.

interface Subscriber { void update(String news); }
class AppleStore {
    private List<Subscriber> subs = new ArrayList<>();
    public void notifySubs() { for(var s : subs) s.update("iPhone 16 is here!"); }
}