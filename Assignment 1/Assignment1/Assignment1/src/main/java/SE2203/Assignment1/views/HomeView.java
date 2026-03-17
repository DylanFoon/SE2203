package SE2203.Assignment1.views;

import SE2203.Assignment1.CoursePlannerService;
import SE2203.Assignment1.GradeCalculator;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;

import java.util.ArrayList;
import java.util.List;

@Route("")
public class HomeView extends VerticalLayout {

    //Headers for each page
    private H1 Section = new H1("Planner");

    //NativeLabel
    private NativeLabel currentSection = new NativeLabel("Current Section: Planner");

    //Validation
    private Binder<Assessment> binder = new Binder<>(Assessment.class);

    //Textfields
    private final TextField assessmentName = new TextField("Assessment Name *");
    private final NumberField grade = new NumberField("Mark (%)");
    private final NumberField target = new NumberField("Target Overall (%)");
    private final NumberField weight = new NumberField("Weight (%)");

    //combobox for assingment type
    ComboBox<String> assignmentType = new ComboBox<>("Type");

    //List for assignment types
    List<Assessment> assessmentList = new ArrayList<>();

    //Selecting an item for deletion
    Assessment selected = null;

    private VerticalLayout summarySection;


    //course planner for summary
    private CoursePlannerService service = new CoursePlannerService();
    private Runnable updateSummary;


    public HomeView() {
        //page buttons
        Button planner = new Button("Planner");
        Button summary = new Button("Summary");
        Button help = new Button("Help");
        Button save = new Button("Save");
        Button clear = new Button("Clear");
        Button delete = new Button("Delete");

        //checkboxes
        Checkbox marked = new Checkbox("Marked?");
        grade.setEnabled(false);
        //greying out marked box unless checkbox is checked
        marked.addValueChangeListener(event -> {
            grade.setEnabled(event.getValue());
            //clearing out field when it gets disabled
            if (!event.getValue()) {
                grade.clear();
            }
        });
        //summary section
        summarySection = SummarySection();

        //Horizontal menu creation
        HorizontalLayout menu = new HorizontalLayout(planner, summary, help);
        HorizontalLayout formButtons = new HorizontalLayout(save, clear, delete);

        //comboBox Values
        assignmentType.setItems("LAB", "QUIZ", "ASSIGNMENT", "MIDTERM", "FINAL", "PROJECT", "OTHER");

        //Binder validation
        binder.forField(assessmentName)
                .asRequired("Name is required")
                .withValidator(name -> service.isNameUnique(name, selected),
                        "Assessment name must be unique")
                .bind(Assessment::getName, Assessment::setName);

        binder.forField(assignmentType)
                .asRequired("Type is required")
                .bind(Assessment::getType, Assessment::setType);

        binder.forField(weight)
                .asRequired("Weight is required")
                .withValidator(w -> w != null && w > 0 && w <= 100,
                        "Weight must be between 0 and 100")
                .bind(Assessment::getWeight, Assessment::setWeight);

        binder.forField(marked)
                .bind(Assessment::getMarked, Assessment::setMarked);

        binder.forField(grade)
                .withValidator(g -> !marked.getValue() || (g != null && g >= 0 && g <= 100),
                        "Mark is required and must be 0-100 when Marked? is checked")
                .bind(Assessment::getMark, Assessment::setMark);


        //grid for inputted assignments
        Grid<Assessment> grid = new Grid<>(Assessment.class, false);
        grid.setSizeFull();
        grid.addColumn(Assessment::getName).setHeader("Name");
        grid.addColumn(Assessment::getType).setHeader("Type");
        grid.addColumn(Assessment::getWeight).setHeader("Weight");
        grid.addColumn(Assessment::getMarked).setHeader("Marked?");
        grid.addColumn(Assessment::getMark).setHeader("Grade");
        grid.setWidth("1200px");
        grid.setHeight("500px");


        //listeners to all fields
        save.addClickListener(e -> {
            //Validate all fields
            if (!binder.validate().isOk()) {
                Notification.show("Please fix validation errors", 3000, Notification.Position.MIDDLE);
                return;
            }

            Assessment assessmentItem = new Assessment();

            //Write form values to the bean if valid
            if (binder.writeBeanIfValid(assessmentItem)) {
                //Check if editing or adding new
                if (selected != null) {
                    service.updateAssessment(selected, assessmentItem);
                    selected = null;
                } else {
                    service.addAssessment(assessmentItem);
                }

                grid.setItems(service.getAllAssessments());
                grid.deselectAll();

                if (updateSummary != null) {
                    updateSummary.run();
                }

                //clearing form
                binder.readBean(null);

                Notification.show("Assessment saved successfully", 2000, Notification.Position.BOTTOM_START);
            }
        });

        //deleting an assignment from the list
        grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        grid.addSelectionListener(e -> {
            e.getFirstSelectedItem().ifPresent(item -> {
                selected = item;

                //Load into form for editing
                assessmentName.setValue(item.getName());
                assignmentType.setValue(item.getType());
                weight.setValue(item.getWeight());
                marked.setValue(item.getMarked());
                if (item.getMarked()) {
                    grade.setValue(item.getMark());
                }
            });


        });

        //event listener for delete button
        delete.addClickListener(event -> {
            Assessment selectedItem = grid.asSingleSelect().getValue();

            if (selectedItem == null) {
                Notification.show("Select an assessment to delete", 2000, Notification.Position.BOTTOM_START);
                return;
            }

            service.deleteAssessment(selectedItem);
            grid.setItems(service.getAllAssessments());

            if (updateSummary != null) {
                updateSummary.run();
            }
        });

        clear.addClickListener(e -> {
            assessmentName.clear();
            assignmentType.clear();
            weight.clear();
            marked.setValue(false);
            grade.clear();
            selected = null; //Exit edit mode
            grid.deselectAll();
        });


        //Layout for form
        VerticalLayout form = new VerticalLayout();
        form.add(assessmentName, assignmentType, weight, marked, grade, formButtons);
        form.setWidth("300px");

        //Horizontal grid for assignments
        HorizontalLayout assignmentGrid = new HorizontalLayout();
        assignmentGrid.add(form, grid);
        assignmentGrid.setSpacing(false);

        //setting size for the form and layout
        assignmentGrid.setFlexGrow(0, form);
        assignmentGrid.setFlexGrow(1, grid);

        add(menu, currentSection, Section, assignmentGrid);
        expand(assignmentGrid);

        //event listeners for other pages
        summary.addClickListener(e -> {
            remove(assignmentGrid);
            Section.setText("Summary");
            currentSection.setText("Current Section: Summary");
            add(summarySection);

        });
        planner.addClickListener(e -> {
            remove(summarySection);
            Section.setText("Planner");
            currentSection.setText("Current Section: Planner");
            add(assignmentGrid);
        });

        help.addClickListener(e -> {
            Dialog helpDialog = new Dialog();
            helpDialog.setHeaderTitle("Help");
            helpDialog.setCloseOnOutsideClick(false);
            helpDialog.setCloseOnEsc(false);

            //Set dialog width
            helpDialog.setWidth("500px");

            VerticalLayout content = new VerticalLayout();
            content.setPadding(true);
            content.setSpacing(true);

            Paragraph p1 = new Paragraph("Planner: add assessments with weights and marks.");
            Paragraph p2 = new Paragraph("Summary: see totals and required average for a target grade.");
            Paragraph p3 = new Paragraph("Rules: total planned weight cannot exceed 100%; names must be unique.");

            //Remove default margins from paragraphs
            p1.getStyle().set("margin", "0");
            p2.getStyle().set("margin", "0");
            p3.getStyle().set("margin", "0");

            helpDialog.add(p1, p2, p3);

            //Create close button
            Button closeButton = new Button("Close", event -> helpDialog.close());
            helpDialog.getFooter().add(closeButton);

            helpDialog.open();
        });
    }

    //vertical layout for summary page
    VerticalLayout SummarySection() {
        VerticalLayout summaryLayout = new VerticalLayout();
        summaryLayout.setPadding(true);
        summaryLayout.setSpacing(true);

        //Create labels/paragraphs for calculated values
        Paragraph totalMarkedWeightLabel = new Paragraph();
        Paragraph weightedGradeLabel = new Paragraph();
        Paragraph remainingWeightLabel = new Paragraph();
        Paragraph requiredAverageLabel = new Paragraph();

        //Input field for target grade
        NumberField targetGradeField = new NumberField("Target overall (%)");
        targetGradeField.setHelperText("Enter a target overall grade to see what-if.");
        targetGradeField.setStep(0.1);

        totalMarkedWeightLabel.getStyle().set("margin", "0");
        weightedGradeLabel.getStyle().set("margin", "0");
        remainingWeightLabel.getStyle().set("margin", "0");
        requiredAverageLabel.getStyle().set("margin", "0");

        //Method to update all summary calculations
        updateSummary = () -> {
            List<Assessment> assessments = service.getAllAssessments();

            double totalMarked = GradeCalculator.round(
                    GradeCalculator.calculateTotalMarkedWeight(assessments));

            double weightedGrade = GradeCalculator.round(
                    GradeCalculator.calculateWeightedGradeSoFar(assessments));

            double remaining = GradeCalculator.round(
                    GradeCalculator.calculateRemainingWeight(assessments));

            //Update the labels with formatted text
            totalMarkedWeightLabel.setText("Total marked weight: " + totalMarked + "%");
            weightedGradeLabel.setText("Weighted grade so far (marked only): " + weightedGrade + "%");
            remainingWeightLabel.setText("Remaining weight to reach 100%: " + remaining + "%");

            //Calculate and display required average
            if (targetGradeField.getValue() != null) {
                double requiredAvg = GradeCalculator.round(
                        GradeCalculator.calculateRequiredAverage(assessments, targetGradeField.getValue()));
                requiredAverageLabel.setText("Required average on remaining: " + requiredAvg + "%");
            } else {
                requiredAverageLabel.setText("");
            }
        };

        //Update when target grade changes
        targetGradeField.addValueChangeListener(event -> updateSummary.run());

        //add all components to layout
        summaryLayout.add(
                totalMarkedWeightLabel,
                weightedGradeLabel,
                remainingWeightLabel,
                targetGradeField,
                requiredAverageLabel
        );

        updateSummary.run();

        return summaryLayout;
    }
}
