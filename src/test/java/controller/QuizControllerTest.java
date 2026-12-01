
package controller;

import dao.CardDao;
import entity.Card;
import entity.User;
import javafx.embed.swing.JFXPanel;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;

import java.lang.reflect.Field;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class QuizControllerTest {

    private QuizController controller;
    private final ResourceBundle bundle = LanguageManager.getBundle();

    @BeforeAll
    static void startJavaFxToolkit() {
        new JFXPanel();
    }

    @BeforeEach
    void setUp() {
        controller = new QuizController();

        controller.categorySelection = new ChoiceBox<>();
        controller.startQuizButton = new Button();
        controller.cardSlot = new javafx.scene.layout.GridPane();
        controller.questionSlot = new Label();
        controller.answer1 = new RadioButton();
        controller.answer2 = new RadioButton();
        controller.answer3 = new RadioButton();
        controller.submitAnswer = new Button();
        controller.chooseAnswerLabel = new Label();
    }

    @Test
    void constructorShouldInitializeScoreToZero() throws Exception {
        assertEquals(0, getPrivateInt("score"));
    }

    @Test
    void setCategoriesShouldStoreProvidedCategories() throws Exception {
        List<String> categories = List.of("Math", "History", "Science");

        controller.setCategories(categories);

        assertSame(categories, getPrivateField("categories"));
    }

    @Test
    void populateCategorySelectionShouldAddAllCategories() {
        List<String> categories = List.of("Math", "History", "Science");

        controller.populateCategorySelection(categories);

        assertEquals(categories, controller.categorySelection.getItems());
    }

    @Test
    void populateCategorySelectionShouldClearExistingItemsBeforeAddingNewCategories() {
        controller.categorySelection.getItems().addAll(
                "Old category", "Another old category"
        );

        controller.populateCategorySelection(List.of("New category"));

        assertEquals(
                List.of("New category"),
                controller.categorySelection.getItems()
        );
    }

    @Test
    void populateCategorySelectionShouldDoNothingWhenCategoriesAreNull() {
        controller.categorySelection.getItems().add("Existing category");

        controller.populateCategorySelection(null);

        assertEquals(
                List.of("Existing category"),
                controller.categorySelection.getItems()
        );
    }

    @Test
    void populateCategorySelectionShouldDoNothingWhenChoiceBoxIsNull() {
        controller.categorySelection = null;

        assertDoesNotThrow(
                () -> controller.populateCategorySelection(List.of("Math"))
        );
    }

    @Test
    void setQuestionShouldNotSetQuestionWhenQuizCardsAreEmpty() throws Exception {
        QuizController controller = new QuizController();

        controller.questionSlot = new Label();

        Field field = QuizController.class.getDeclaredField("quizCards");
        field.setAccessible(true);
        field.set(controller, new ArrayList<Card>());

        controller.setQuestion();

        assertEquals("", controller.questionSlot.getText());
    }

    @Test
    void setQuestionShouldNotSetQuestionWhenQuizCardsAreFewerThanThree()
            throws Exception {
        QuizController controller = new QuizController();

        controller.questionSlot = new Label();

        Card card1 = mock(Card.class);
        Card card2 = mock(Card.class);

        Field field = QuizController.class.getDeclaredField("quizCards");
        field.setAccessible(true);
        field.set(controller, Arrays.asList(card1, card2));

        controller.setQuestion();

        assertEquals("", controller.questionSlot.getText());
    }

    @Test
    void setQuestionShouldDisplayCurrentQuestionAndThreeAnswerOptions()
            throws Exception {
        Card firstCard = card("What is 2 + 2?", "4");
        Card secondCard = card("Capital of Finland?", "Helsinki");
        Card thirdCard = card("Color of the sky?", "Blue");

        setPrivateField(
                "quizCards",
                List.of(firstCard, secondCard, thirdCard)
        );

        controller.setQuestion();

        List<String> displayedAnswers = displayedAnswers();

        assertEquals("What is 2 + 2?", controller.questionSlot.getText());
        assertEquals(3, displayedAnswers.size());
        assertTrue(displayedAnswers.contains("4"));
        assertTrue(displayedAnswers.contains("Helsinki"));
        assertTrue(displayedAnswers.contains("Blue"));
        assertEquals("4", getPrivateField("correctAnswer"));
    }

    @Test
    void setQuestionShouldUseCardAtCurrentIndex() throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));
        setPrivateField("index", 1);

        controller.setQuestion();

        assertEquals("Question 2", controller.questionSlot.getText());
        assertEquals("Answer 2", getPrivateField("correctAnswer"));
        assertTrue(displayedAnswers().contains("Answer 2"));
    }

    @Test
    void setQuestionShouldShowCompletionStateWhenIndexIsPastLastCard()
            throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));
        setPrivateField("index", 3);

        setPrivateField("chooseAnswerLabel", mock(Label.class));

        setPrivateField("score", 2);

        controller.setQuestion();

        assertEquals(
                bundle.getString("SUBHEADER_quiz_score") + 2 + "/" + 3,
                controller.questionSlot.getText()
        );
        assertFalse(controller.answer1.isVisible());
        assertFalse(controller.answer2.isVisible());
        assertFalse(controller.answer3.isVisible());
        assertEquals(
                bundle.getString("ELEM_back"),
                controller.submitAnswer.getText()
        );
        assertNotNull(controller.submitAnswer.getOnAction());
    }

    @Test
    void endQuizShouldDisplayScoreAndHideAnswerControls() throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));

        setPrivateField("score", 5);

        controller.endQuiz();

        assertEquals(
                bundle.getString("SUBHEADER_quiz_score") + 5 + "/3",
                controller.questionSlot.getText()
        );

        assertFalse(controller.answer1.isVisible());
        assertFalse(controller.answer2.isVisible());
        assertFalse(controller.answer3.isVisible());
        assertFalse(controller.chooseAnswerLabel.isVisible());

        assertEquals(
                bundle.getString("ELEM_back"),
                controller.submitAnswer.getText()
        );

        assertNotNull(controller.submitAnswer.getOnAction());
    }

    @Test
    void checkAnswerShouldIncreaseScoreWhenSelectedAnswerIsCorrect()
            throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));

        controller.setQuestion();

        String correctAnswer = (String) getPrivateField("correctAnswer");
        selectAnswerByText(correctAnswer);

        controller.checkAnswer(null);

        assertEquals(1, getPrivateInt("score"));
        assertEquals(1, getPrivateInt("index"));
    }

    @Test
    void checkAnswerShouldNotIncreaseScoreWhenSelectedAnswerIsWrong()
            throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));

        controller.setQuestion();

        String correctAnswer = (String) getPrivateField("correctAnswer");
        selectFirstWrongAnswer(correctAnswer);

        controller.checkAnswer(null);

        assertEquals(0, getPrivateInt("score"));
        assertEquals(1, getPrivateInt("index"));
    }

    @Test
    void checkAnswerShouldClearSelectedAnswerAfterSubmitting()
            throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));

        controller.setQuestion();
        controller.answer1.setSelected(true);

        controller.checkAnswer(null);

        assertFalse(controller.answer1.isSelected());
        assertFalse(controller.answer2.isSelected());
        assertFalse(controller.answer3.isSelected());
    }

    @Test
    void checkAnswerShouldAdvanceToNextQuestion() throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));

        controller.setQuestion();

        controller.checkAnswer(null);

        assertEquals(1, getPrivateInt("index"));
        assertEquals("Question 2", controller.questionSlot.getText());
    }

    @Test
    void checkAnswerShouldCompleteQuizAfterLastQuestion() throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));
        setPrivateField("index", 2);

        controller.setQuestion();

        String correctAnswer = (String) getPrivateField("correctAnswer");
        selectAnswerByText(correctAnswer);

        controller.checkAnswer(null);

        assertEquals(3, getPrivateInt("index"));
        assertEquals(1, getPrivateInt("score"));
        assertEquals(
                bundle.getString("SUBHEADER_quiz_score") + 1 + "/" + 3,
                controller.questionSlot.getText()
        );
        assertEquals(
                bundle.getString("ELEM_back"),
                controller.submitAnswer.getText()
        );
        assertFalse(controller.answer1.isVisible());
        assertFalse(controller.answer2.isVisible());
        assertFalse(controller.answer3.isVisible());
    }

    @Test
    void checkAnswerShouldNotIncreaseScoreWhenNoAnswerIsSelected()
            throws Exception {
        setPrivateField("quizCards", List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        ));

        controller.setQuestion();

        controller.checkAnswer(null);

        assertEquals(0, getPrivateInt("score"));
        assertEquals(1, getPrivateInt("index"));
    }

    @Test
    void startQuizShouldLoadQuizWhenAtLeastThreeCardsExist()
            throws Exception {
        Stage stage = mock(Stage.class);
        ActionEvent event = mockStageForActionEvent(stage);

        User user = mock(User.class);
        when(user.getUserId()).thenReturn(1);

        controller.currentUser = user;
        controller.categorySelection.setValue("Math");

        QuizController nextController = new QuizController();
        initializeControllerControls(nextController);

        List<Card> cards = List.of(
                card("Question 1", "Answer 1"),
                card("Question 2", "Answer 2"),
                card("Question 3", "Answer 3")
        );

        Group root = new Group();

        try (MockedStatic<CardDao> cardDao = mockStatic(CardDao.class);
             MockedConstruction<FXMLLoader> loaders =
                     mockConstruction(FXMLLoader.class, (loader, context) -> {
                         when(loader.load()).thenReturn(root);
                         when(loader.getController()).thenReturn(nextController);
                     });
             MockedConstruction<Scene> scenes =
                     mockConstruction(Scene.class)) {

            cardDao.when(() ->
                    CardDao.getCardsBasedOnCategory("Math", 1)
            ).thenReturn(new ArrayList<>(cards));

            controller.startQuiz(event);

            assertTrue(
                    List.of("Question 1", "Question 2", "Question 3")
                            .contains(nextController.questionSlot.getText())
            );

            verify(stage).setScene(any(Scene.class));
            verify(stage).show();

            assertEquals(1, loaders.constructed().size());
            assertEquals(1, scenes.constructed().size());
        }
    }

    @Test
    void startQuizShouldReturnToCategorySelectionWhenFewerThanThreeCardsExist()
            throws Exception {
        Stage stage = mock(Stage.class);
        ActionEvent event = mockStageForActionEvent(stage);

        User user = mock(User.class);
        when(user.getUserId()).thenReturn(1);

        controller.currentUser = user;
        controller.categorySelection.setValue("Math");

        QuizController nextController = new QuizController();
        initializeControllerControls(nextController);

        List<String> categories = List.of("Math", "History");
        Group root = new Group();

        try (MockedStatic<CardDao> cardDao = mockStatic(CardDao.class);
             MockedConstruction<FXMLLoader> loaders =
                     mockConstruction(FXMLLoader.class, (loader, context) -> {
                         when(loader.load()).thenReturn(root);
                         when(loader.getController()).thenReturn(nextController);
                     });
             MockedConstruction<Scene> scenes =
                     mockConstruction(Scene.class);
             MockedConstruction<Alert> alerts =
                     mockConstruction(Alert.class)) {

            cardDao.when(() ->
                    CardDao.getCardsBasedOnCategory("Math", 1)
            ).thenReturn(new ArrayList<>(List.of(
                    card("Question 1", "Answer 1"),
                    card("Question 2", "Answer 2")
            )));

            cardDao.when(() ->
                    CardDao.getCategories(1)
            ).thenReturn(categories);

            controller.startQuiz(event);

            assertEquals(categories, nextController.categorySelection.getItems());

            verify(stage).setScene(any(Scene.class));
            verify(stage).show();

            assertEquals(2, loaders.constructed().size());
            assertEquals(1, alerts.constructed().size());
        }
    }

    @Test
    void returnToQuizShouldLoadCategoriesAndShowQuizSelection()
            throws Exception {
        Stage stage = mock(Stage.class);
        ActionEvent event = mockStageForActionEvent(stage);

        User user = mock(User.class);
        when(user.getUserId()).thenReturn(1);

        controller.currentUser = user;

        QuizController nextController = new QuizController();
        initializeControllerControls(nextController);

        List<String> categories = List.of("Math", "History", "Science");
        Group root = new Group();

        try (MockedStatic<CardDao> cardDao = mockStatic(CardDao.class);
             MockedConstruction<FXMLLoader> loaders =
                     mockConstruction(FXMLLoader.class, (loader, context) -> {
                         when(loader.load()).thenReturn(root);
                         when(loader.getController()).thenReturn(nextController);
                     });
             MockedConstruction<Scene> scenes =
                     mockConstruction(Scene.class)) {

            cardDao.when(() ->
                    CardDao.getCategories(1)
            ).thenReturn(categories);

            controller.returnToQuiz(event);

            assertEquals(
                    categories,
                    nextController.categorySelection.getItems()
            );

            verify(stage).setScene(any(Scene.class));
            verify(stage).show();

            assertEquals(1, loaders.constructed().size());
            assertEquals(1, scenes.constructed().size());
        }
    }

    @Test
    void switchToCreateCards_shouldDelegateToPageController()
            throws Exception {
        MouseEvent mouseEvent = mock(MouseEvent.class);

        try (MockedStatic<PageController> pageController =
                     mockStatic(PageController.class)) {

            controller.switchToCreateCards(mouseEvent);

            pageController.verify(() ->
                    PageController.switchToCreateCards(mouseEvent));
        }
    }

    @Test
    void switchToLibrary_shouldDelegateToPageController()
            throws Exception {
        MouseEvent mouseEvent = mock(MouseEvent.class);

        try (MockedStatic<PageController> pageController =
                     mockStatic(PageController.class)) {

            controller.switchToLibrary(mouseEvent);

            pageController.verify(() ->
                    PageController.switchToLibrary(mouseEvent));
        }
    }

    @Test
    void switchToProfile_shouldDelegateToPageController()
            throws Exception {
        MouseEvent mouseEvent = mock(MouseEvent.class);

        try (MockedStatic<PageController> pageController =
                     mockStatic(PageController.class)) {

            controller.switchToProfile(mouseEvent);

            pageController.verify(() ->
                    PageController.switchToProfile(mouseEvent));
        }
    }

    private ActionEvent mockStageForActionEvent(Stage stage) {
        Group group = mock(Group.class);
        Scene scene = mock(Scene.class);

        when(group.getScene()).thenReturn(scene);
        when(scene.getWindow()).thenReturn(stage);

        return new ActionEvent(group, null);
    }

    private void initializeControllerControls(QuizController quizController) {
        quizController.categorySelection = new ChoiceBox<>();
        quizController.startQuizButton = new Button();
        quizController.cardSlot = new javafx.scene.layout.GridPane();
        quizController.questionSlot = new Label();
        quizController.answer1 = new RadioButton();
        quizController.answer2 = new RadioButton();
        quizController.answer3 = new RadioButton();
        quizController.submitAnswer = new Button();
        quizController.chooseAnswerLabel = new Label();
    }

    private Card card(String question, String answer) {
        return new Card(question, answer, "Test category", 1);
    }

    private List<String> displayedAnswers() {
        return List.of(
                controller.answer1.getText(),
                controller.answer2.getText(),
                controller.answer3.getText()
        );
    }

    private void selectAnswerByText(String text) {
        if (controller.answer1.getText().equals(text)) {
            controller.answer1.setSelected(true);
        } else if (controller.answer2.getText().equals(text)) {
            controller.answer2.setSelected(true);
        } else if (controller.answer3.getText().equals(text)) {
            controller.answer3.setSelected(true);
        } else {
            fail("Expected answer option was not displayed: " + text);
        }
    }

    private void selectFirstWrongAnswer(String correctAnswer) {
        if (!controller.answer1.getText().equals(correctAnswer)) {
            controller.answer1.setSelected(true);
        } else if (!controller.answer2.getText().equals(correctAnswer)) {
            controller.answer2.setSelected(true);
        } else if (!controller.answer3.getText().equals(correctAnswer)) {
            controller.answer3.setSelected(true);
        } else {
            fail("No wrong answer option was available.");
        }
    }

    private Object getPrivateField(String fieldName) throws Exception {
        Field field = QuizController.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(controller);
    }

    private int getPrivateInt(String fieldName) throws Exception {
        Field field = QuizController.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.getInt(controller);
    }

    private void setPrivateField(String fieldName, Object value)
            throws Exception {
        Field field = QuizController.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(controller, value);
    }
}
