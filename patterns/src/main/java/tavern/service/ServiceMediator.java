package tavern.service;

import tavern.guests.Guest;
import tavern.menu.MenuItem;

/** [Mediator: Mediator] */
public interface ServiceMediator {
    void onEvent(ServiceColleague sender, String event, Guest guest, MenuItem item);
}
