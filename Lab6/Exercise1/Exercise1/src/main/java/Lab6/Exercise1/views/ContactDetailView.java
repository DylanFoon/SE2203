package Lab6.Exercise1.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

@Route(value = "contact", layout = MainLayout.class)
public class ContactDetailView extends VerticalLayout implements HasUrlParameter<String>
{
    @Override
    public void setParameter(BeforeEvent event, String id) {
        // Load and display contact with this ID
        H1 title = new H1("Contact Details: " + id);
        add(title);
    }
}