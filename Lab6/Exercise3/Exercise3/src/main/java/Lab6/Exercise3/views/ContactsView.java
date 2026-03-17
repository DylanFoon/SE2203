package Lab6.Exercise3.views;

import Lab6.Exercise3.views.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import Lab6.Exercise3.domain.Contact;
import Lab6.Exercise3.Service.ContactService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.combobox.ComboBox;

@Route(value = "contacts", layout = MainLayout.class)
public class ContactsView extends HorizontalLayout {

    private final ContactService contactService;
    private final Grid<Contact> grid = new Grid<>(Contact.class, false);

    private final TextField name = new TextField("Name");
    private final TextField email = new TextField("Email");
    private final ComboBox<String> status = new ComboBox<>("Status");

    private final Button newButton = new Button("New");
    private final Button saveButton = new Button("Save");
    private final Button deleteButton = new Button("Delete");

    private final Binder<Contact> binder = new Binder<>(Contact.class);

    private Contact selectedContact;

    public ContactsView(ContactService contactService) {
        this.contactService = contactService;

        status.setItems("New", "Active", "Inactive");

        setSizeFull();

        configureGrid();
        configureForm();


        VerticalLayout formLayout = new VerticalLayout(
                new H1("Contact Form"),
                name, email, status,
                new HorizontalLayout(newButton, saveButton, deleteButton)
        );


        add(grid, formLayout);

        setFlexGrow(2, grid);
        setFlexGrow(1, formLayout);

        refreshGrid();
        clearForm();
    }

    private void configureGrid() {
        grid.addColumn(Contact::getName).setHeader("Name");
        grid.addColumn(Contact::getEmail).setHeader("Email");
        grid.addColumn(Contact::getStatus).setHeader("Status");
        grid.setSizeFull();

        grid.asSingleSelect().addValueChangeListener(event -> {
            selectedContact = event.getValue();
            if (selectedContact != null) {
                binder.readBean(selectedContact);
            }
        });
    }

    private void configureForm() {
        binder.bind(name, Contact::getName, Contact::setName);
        binder.bind(email, Contact::getEmail, Contact::setEmail);
        binder.bind(status, Contact::getStatus, Contact::setStatus);

        newButton.addClickListener(event -> {
            selectedContact = new Contact();
            binder.readBean(selectedContact);
        });

        saveButton.addClickListener(event -> {
            try {
                if (selectedContact == null) {
                    selectedContact = new Contact();
                }

                binder.writeBean(selectedContact);
                contactService.save(selectedContact);
                refreshGrid();
                clearForm();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        deleteButton.addClickListener(event -> {
            if (selectedContact != null) {
                contactService.delete(selectedContact);
                refreshGrid();
                clearForm();
            }
        });
    }

    public void refreshGrid() {
        grid.setItems(contactService.findAll());
    }

    private void clearForm() {
        selectedContact = null;
        binder.readBean(new Contact());
        grid.asSingleSelect().clear();
    }
}