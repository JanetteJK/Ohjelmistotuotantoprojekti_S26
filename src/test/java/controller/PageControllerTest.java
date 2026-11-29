
package controller;

import dao.CardDao;
import entity.User;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.MockedConstruction;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PageControllerTest {

    private MouseEvent createMouseEvent(Stage stage) {
        MouseEvent event = mock(MouseEvent.class);
        Group group = mock(Group.class);
        Scene scene = mock(Scene.class);

        when(event.getSource()).thenReturn(group);
        when(group.getScene()).thenReturn(scene);
        when(scene.getWindow()).thenReturn(stage);

        return event;
    }

    @Test
    void switchToCreateCardsTest() throws Exception {
        Stage stage = mock(Stage.class);
        MouseEvent event = createMouseEvent(stage);

        User user = mock(User.class);
        PageController.setUser(user);

        Parent root = mock(Parent.class);
        CcController ccController = mock(CcController.class);

        try (MockedConstruction<FXMLLoader> mockedLoader =
                     mockConstruction(FXMLLoader.class, (loader, context) -> {
                         when(loader.load()).thenReturn(root);
                         when(loader.getController()).thenReturn(ccController);
                     });
             MockedConstruction<Scene> mockedScene =
                     mockConstruction(Scene.class)) {

            PageController.switchToCreateCards(event);

            verify(ccController).setUser(user);
            verify(stage).setScene(any(Scene.class));
            verify(stage).show();

            assertEquals(1, mockedLoader.constructed().size());
            assertEquals(1, mockedScene.constructed().size());
        }
    }

    @Test
    void switchToLibraryTest() throws Exception {
        Stage stage = mock(Stage.class);
        MouseEvent event = createMouseEvent(stage);

        User user = mock(User.class);
        PageController.setUser(user);

        Parent root = mock(Parent.class);
        LibraryController libraryController =
                mock(LibraryController.class);

        try (MockedConstruction<FXMLLoader> mockedLoader =
                     mockConstruction(FXMLLoader.class, (loader, context) -> {
                         when(loader.load()).thenReturn(root);
                         when(loader.getController())
                                 .thenReturn(libraryController);
                     });
             MockedConstruction<Scene> mockedScene =
                     mockConstruction(Scene.class)) {

            PageController.switchToLibrary(event);

            verify(libraryController).setUser(user);
            verify(libraryController).getAllCards();

            verify(stage).setScene(any(Scene.class));
            verify(stage).show();

            assertEquals(1, mockedLoader.constructed().size());
            assertEquals(1, mockedScene.constructed().size());
        }
    }

    @Test
    void switchToCreateQuizTest() throws Exception {
        Stage stage = mock(Stage.class);
        MouseEvent event = createMouseEvent(stage);

        User user = mock(User.class);
        PageController.setUser(user);

        Parent root = mock(Parent.class);
        QuizController quizController =
                mock(QuizController.class);

        try (MockedStatic<CardDao> cardDaoMock =
                     mockStatic(CardDao.class);
             MockedConstruction<FXMLLoader> mockedLoader =
                     mockConstruction(FXMLLoader.class, (loader, context) -> {
                         when(loader.load()).thenReturn(root);
                         when(loader.getController())
                                 .thenReturn(quizController);
                     });
             MockedConstruction<Scene> mockedScene =
                     mockConstruction(Scene.class)) {

            cardDaoMock.when(() ->
                    CardDao.getCategories(user.getUserId())
            ).thenReturn(Collections.emptyList());

            PageController.switchToCreateQuiz(event);

            cardDaoMock.verify(() ->
                    CardDao.getCategories(user.getUserId())
            );

            verify(quizController).populateCategorySelection(
                    Collections.emptyList()
            );

            verify(stage).setScene(any(Scene.class));
            verify(stage).show();

            assertEquals(1, mockedLoader.constructed().size());
            assertEquals(1, mockedScene.constructed().size());
        }
    }

    @Test
    void switchToProfileTest() throws Exception {
        Stage stage = mock(Stage.class);
        MouseEvent event = createMouseEvent(stage);

        User user = mock(User.class);
        when(user.getUserName()).thenReturn("Test User");

        PageController.setUser(user);

        Parent root = mock(Parent.class);
        SignInController signInController =
                mock(SignInController.class);

        try (MockedConstruction<FXMLLoader> mockedLoader =
                     mockConstruction(FXMLLoader.class, (loader, context) -> {
                         when(loader.load()).thenReturn(root);
                         when(loader.getController())
                                 .thenReturn(signInController);
                     });
             MockedConstruction<Scene> mockedScene =
                     mockConstruction(Scene.class)) {

            PageController.switchToProfile(event);

            verify(signInController).setCurrentUser(user);
            verify(signInController).setUserGreeting("Test User");

            verify(stage).setScene(any(Scene.class));
            verify(stage).show();

            assertEquals(1, mockedLoader.constructed().size());
            assertEquals(1, mockedScene.constructed().size());
        }
    }
}
