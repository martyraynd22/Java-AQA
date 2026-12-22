package TestComplexTasks.Task2;

import complex_tasks.Task2.InvalidUserException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CheckEmailTest extends Precondition{

    //Позитивные кейсы:
    //Если валидация выключена -> false
    //Если валидация включена + валидные значения -> true
    //Негативные кейсы:
    //Если валидация включена + невалидные данные -> InvalidUserException
    //Если имейл null -> IllegalArgumentException

    @Test
    @DisplayName("Если валидация выключена")
    void check_If_validation_Is_Disabled(){
        assertFalse(targetClass.checkEmail(u2));
    }

    @Test
    @DisplayName("Если валидация включена + валидные значения")
    void check_If_validation_Is_Included_And_Valid_Values(){
        targetClass.toggleValidation();
        assertTrue(targetClass.getValidation());
        assertTrue(targetClass.checkEmail(u2));

    }

    @Test
    @DisplayName("Если валидация включена + невалидные данные ")
    void check_If_validation_Is_Included_And_Invalid_Values_Exception(){
        targetClass.toggleValidation();
        assertThrows(InvalidUserException.class,()-> targetClass.checkEmail(u1));
    }

    @Test
    @DisplayName("Если имейл null ")
    void check_If_Email_Is_Null(){
        targetClass.toggleValidation();
        assertThrows(IllegalArgumentException.class,()-> targetClass.checkEmail(u3));
    }
}
