package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class JobRegistrationFromPage {
    private WebDriver driver;

    public JobRegistrationFromPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }



    @FindBy(id ="firstName")
    private WebElement firstName;

    @FindBy(id = "lastName")
    private WebElement lastName;

    @FindBy(id = "userEmail")
    private WebElement email;

    @FindBy(xpath = "//label[@for='gender-radio-1']")
    private WebElement male;

    @FindBy(xpath = "//label[@for='gender-radio-2']")
    private WebElement female;

    @FindBy(xpath = "//label[@for='gender-radio-3']")
    private WebElement other;

    @FindBy(id = "userNumber")
    private WebElement mobile;

    @FindBy(id = "dateOfBirthInput")
    private WebElement dob;

   @FindBy(xpath = "//div[contains(@class,'subjects-auto-complete__value-container')]")
    private WebElement subject;

    @FindBy(xpath = "//label[@for='hobbies-checkbox-1']")
    private WebElement sports;

    @FindBy(xpath = "//label[@for='hobbies-checkbox-2']")
    private WebElement reading;


    @FindBy(xpath = "//label[@for='hobbies-checkbox-3']")
    private WebElement music;

    @FindBy(id = "uploadPicture")
    private WebElement uploadFile;

    @FindBy(id = "currentAddress")
    private WebElement address;

    @FindBy(xpath = "//div[@id='state']")
    private WebElement stateDropDown;

    @FindBy(xpath = "//div[@id='city']")
    private WebElement cityDropDown;

    @FindBy(id = "submit")
    private WebElement submit;


    public void enterName(String fName, String lName) {
        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
    }

    public void enterEmail(String mail) {
        email.sendKeys(mail);
    }


    public void selectGender(String gender) {
        if(gender.equalsIgnoreCase("male")){
            male.click();
        }else if(gender.equalsIgnoreCase("female")){
            female.click();
        }else {
            other.click();
        }
    }

    public void enterMobile(String mobileNo) {
        mobile.sendKeys(mobileNo);
    }

    public void enterDateOfBirth(String dateOfBirth){
        dob.sendKeys(dateOfBirth);
    }

    public void enterSubjects(String subjects){
        subject.sendKeys(subjects);
    }

    public void Hobbies(String hobby) {
        if(hobby.equalsIgnoreCase("sports")){
            sports.click();
        }else if(hobby.equalsIgnoreCase("reading")){
            reading.click();
        }else {
            music.click();
        }
    }

    public void uploadFile(){
        uploadFile.click();
    }

    public void enterCurrentAddress(String currentAddress){
        address.sendKeys(currentAddress);
    }

    public void selectState(String state){
        Select select = new Select(stateDropDown);
        select.selectByVisibleText(state);

    }

    public  void selectCity(String city){
        Select select = new Select(cityDropDown);
        select.selectByVisibleText(city);
    }

    public void clickSubmit() {
        submit.click();
    }

    public void goTo(String url) {
        driver.get(url);
    }
}
