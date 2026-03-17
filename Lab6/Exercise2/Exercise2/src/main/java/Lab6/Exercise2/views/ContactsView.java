package Lab6.Exercise2.views;

import Lab6.Exercise2.views.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route(value = "contacts", layout = MainLayout.class)
public class ContactsView extends VerticalLayout {
    public ContactsView() {
        add(new H1("Contacts"));
    }
}