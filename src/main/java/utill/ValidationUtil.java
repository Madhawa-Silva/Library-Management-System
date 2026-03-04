package utill;

import javafx.scene.control.*;

public class ValidationUtil {

    public static boolean isEmpty(TextField field, String fieldName) {
        if (field.getText() == null || field.getText().trim().isEmpty()) {
            showWarning(fieldName + " cannot be empty!");
            field.requestFocus();
            return true;
        }
        return false;
    }

    public static boolean isEmpty(Spinner spinner , String fieldName) {
        if (spinner.getValue() == null || spinner.getValue().toString().equals("0")) {
            showWarning(fieldName + " cannot be empty!");
            spinner.requestFocus();
            return true;
        }
        return false;
    }

    public static boolean isNotSelected(ComboBox comboBox, String fieldName) {
        if (comboBox.getValue() == null) {
            showWarning(fieldName + " is not Selected");
            comboBox.requestFocus();
            return true;
        }
        return false;
    }

    public static boolean isNotSelected(DatePicker datePicker, String fieldName) {
        if (datePicker.getValue() == null) {
            showWarning(fieldName + " is not Selected");
            datePicker.requestFocus();
            return true;
        }
        return false;
    }

    public static boolean isValidPhone(TextField field) {
        try {
            String text = field.getText().trim();
            if (text.isEmpty()) {
                showWarning("The phone number cannot be empty!");
                field.requestFocus();
                return false;
            }

            if (text.length() != 10) {
                showWarning("f");
                field.requestFocus();
                return false;
            }

            Integer.parseInt(text);

            return true;

        } catch (NumberFormatException e) {
            showWarning("The phone number is invalid! Enter only numbers.");
            field.requestFocus();
            return false;
        }
    }

    public static void showWarning(String message) {
        new Alert(Alert.AlertType.WARNING, message).show();
    }

}