package SE2203.Exercise2.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("")
public class HomeView extends VerticalLayout {
    private H1 title = new H1("Profile");

    //Adding label currentSection
    private NativeLabel currentSection = new NativeLabel("Current Section: Profile");


    public HomeView() {
        //Button Creation
        Button home = new Button("Home");
        Button profile = new Button("Profile");
        Button help = new Button("Help");

        //Horizontal menu creation
        HorizontalLayout menu = new HorizontalLayout(home, profile, help);

        //Horizontal Menu setting adjustment
        menu.setWidthFull();

        //Left align
        menu.setJustifyContentMode(FlexComponent.JustifyContentMode.START);

        //V-alignment inside bar
        menu.setAlignItems(FlexComponent.Alignment.CENTER);

        //putting menu above title
        add(menu,currentSection,title);

        //spacing and padding
        setPadding(true);
        setSpacing(true);

        menu.setSpacing(true);


        add(new H1("Welcome to my application"));
        add(new Paragraph("My name is Dylan Foon"));


    }
}
