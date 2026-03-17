package Lab6.Exercise1.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route(value = "contacts", layout = MainLayout.class)
public class ContactsView extends VerticalLayout {
    public ContactsView() {
        add(new H1("Contacts"));
    }
}