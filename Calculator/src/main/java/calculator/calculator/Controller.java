package calculator.calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;



public class Controller {

    @FXML
    private Label display;

    @FXML
    private Label saved;

    public String firstNumber="";
    public String currentNumber="";
    public String calculateType="";
    public String savedNumber="";
    public int result=0;
    public int count=0;

    public void insertNumber(String number) {
        display.setText(display.getText() + number);
        currentNumber += number;

    }
    public void saveNumber(String number) {
        saved.setText(saved.getText() + number);
        savedNumber += number;
    }

    public void insertOP(String op) {
        if (!currentNumber.isEmpty()) {
            firstNumber = currentNumber;
            currentNumber = "";
            calculateType = op;
            count++;
            display.setText(display.getText() + op);
        }
        else if(count>1){
            firstNumber=String.valueOf(result);
            currentNumber = "";
            calculateType = op;
            display.setText(display.getText() + op);
        }
    }


    public void displayResult(String results) {
        display.setText(results);
    }

    public void clearDisplay() {
        firstNumber = "";
        currentNumber = "";
        calculateType = "";
        savedNumber = "";
        display.setText("");
        saved.setText("");
    }

    public void calculate() {
        if (firstNumber.isEmpty() || currentNumber.isEmpty() || calculateType.isEmpty()) {
            return; // not enough info to calculate
        }
        int fNum=Integer.parseInt(firstNumber);
        int cNum=Integer.parseInt(currentNumber);

        switch(calculateType){
            case "+":
                result=fNum+cNum;
                displayResult(String.valueOf(result));
                break;
            case "-":
                result=fNum-cNum;
                displayResult(String.valueOf(result));
                break;
            case "X":
                result=fNum*cNum;
                displayResult(String.valueOf(result));
                break;
            case "/":
                if (cNum == 0) {
                    displayResult("Error");
                    return;
                }
                result=fNum/cNum;
                displayResult(String.valueOf(result));
                break;

        }
        firstNumber=String.valueOf(result);
        currentNumber="";
        calculateType="";
    }


    public void onMouseClicked(MouseEvent mouseEvent) {
        Button button = (Button) mouseEvent.getSource();
        String buttonText = button.getText();


        switch (buttonText) {
            case "0":
            case "1":
            case "2":
            case "3":
            case "4":
            case "5":
            case "6":
            case "7":
            case "8":
            case "9":
                insertNumber(buttonText);
                saveNumber(buttonText);
                break;
            case "+":
            case "-":
            case "X":
            case "/":
                insertOP(buttonText);
                saveNumber(buttonText);
                break;
            case "=":
                calculate();
               // display.setText("Ommbu");
                break;
            case "C":
                clearDisplay();
                break;
            default:
                return;

        }
    }
}

