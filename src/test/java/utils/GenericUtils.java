package utils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class GenericUtils {
TextContextSetup tcs;
//public GenericUtils(TextContextSetup tcs)
//{
//    this.tcs=tcs;
//}
public static Select selectObj(WebElement element) {
    return new Select(element);
}
}