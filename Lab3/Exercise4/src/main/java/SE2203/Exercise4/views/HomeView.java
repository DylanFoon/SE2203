package SE2203.Exercise4.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class HomeView extends VerticalLayout {
    private H1 title = new H1("Profile");

    //Labels
    private NativeLabel currentSection = new NativeLabel("Current Section: Profile");
    private NativeLabel previewLabel = new NativeLabel("Fill in the form and click preview");

    // Add two textfileds
    private final TextField fullName = new TextField("Name");
    private final EmailField email = new EmailField("Email");
    private final ComboBox<String> status = new ComboBox<>("Status");

    //comboBox textifield
    private final ComboBox<String> favoriteLanguage =  new ComboBox<>("Favourite Language");


    public HomeView() {
        //Button Creation
        Button home = new Button("Home");
        Button profile = new Button("Profile");
        Button help = new Button("Help");
        Button preview = new Button("Preview");
        Button clear = new Button("Clear");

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

        //Placeholders
        fullName.setPlaceholder("Alice Smith");
        email.setPlaceholder("e.g Alice@example.com");

        //comboBox Values
        favoriteLanguage.setItems("Java","Kotlin","Python","Javascript");

        //vertical layout creation
        VerticalLayout formLayout = new VerticalLayout(fullName,email,favoriteLanguage);

        //Dimensions
        formLayout.setWidth("400px");
        formLayout.setAlignItems(Alignment.STRETCH);

        //Adding formLayout and previewLabel to page
        add(formLayout,previewLabel);

        //New HorzizontalLayout
        HorizontalLayout actions = new HorizontalLayout(preview,clear);

        add(actions);

        // Click listener for Preview button
        preview.addClickListener(e -> {
            if(!fullName.isEmpty() && !email.isEmpty() && !favoriteLanguage.isEmpty()) {
                String text = "Name=" + fullName.getValue()
                        + ", Email=" + email.getValue()
                        + ", Favorite Language=" + favoriteLanguage.getValue();
                previewLabel.setText(text);
                Notification.show("Saved (preview updated)");
            } else {
                previewLabel.setText("Please fill in all fields");
            }
        });

        // Click listener for Preview button
        clear.addClickListener(e -> {
            fullName.clear();
            email.clear();
            favoriteLanguage.clear();
            previewLabel.setText("Fill in the form and click Preview.");
        });

    }
}
