package Lab6.Exercise1.views;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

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
    }
}