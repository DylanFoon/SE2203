package Lab6.Exercise2.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.RouterLink;

import com.vaadin.flow.component.menubar.MenuBar;


public class MainLayout extends AppLayout {
    public MainLayout() {
        // Header
        H1 title = new H1("My App");
        // Navigation menu
        RouterLink dashboardLink = new RouterLink("Dashboard", DashboardView.class);
        RouterLink contactsLink = new RouterLink("Contacts", ContactsView.class);
        VerticalLayout sideMenu = new VerticalLayout(dashboardLink, contactsLink);
        // Add to layout
        addToNavbar(title); // Top bar
        addToDrawer(sideMenu); // Sidebar

        // Add Menu Bar
        MenuBar menuBar = new MenuBar();
        menuBar.addItem("Home",e ->
                UI.getCurrent().navigate(MainLayout.class)
        );
        menuBar.addItem("Go to Dashboard",e ->
                UI.getCurrent().navigate(DashboardView.class)
        );
        menuBar.addItem("Go to Contacts",e ->
                UI.getCurrent().navigate(ContactsView.class)
        );
        menuBar.addItem("Contact Details",e ->
                UI.getCurrent().navigate(ContactDetailView.class,"123")
        );

        addToNavbar(new VerticalLayout(title, menuBar)); // Top bar
    }
}