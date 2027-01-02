package ru.yandex.practicum.filmorate;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import ru.yandex.practicum.filmorate.controller.*;
import ru.yandex.practicum.filmorate.controller.UserController;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.model.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FilmorateApplicationTests {

	@Test
	void contextLoads() {
	}

	// ==================== Film ====================

	private Film validFilm() {
		Film film = new Film();
		film.setName("Inception");
		film.setDescription("A thief who steals corporate secrets...");
		film.setReleaseDate(LocalDate.of(2010, 7, 16));
		film.setDuration(148);
		return film;
	}

	@Test
	void addFilm_whenValid_doesNotThrow() {
		FilmController controller = new FilmController();
		assertDoesNotThrow(() -> controller.addFilm(validFilm()));
	}

	@Test
	void addFilm_whenNameNull_throws() {
		Film film = validFilm();
		film.setName(null);
		FilmController controller = new FilmController();
		assertThrows(ValidationException.class, () -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenNameEmpty_throws() {
		Film film = validFilm();
		film.setName("");
		FilmController controller = new FilmController();
		assertThrows(ValidationException.class, () -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenNameBlank_throws() {
		Film film = validFilm();
		film.setName("   ");
		FilmController controller = new FilmController();
		assertThrows(ValidationException.class, () -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenDescriptionExactly200_doesNotThrow() {
		Film film = validFilm();
		film.setDescription("a".repeat(200));
		FilmController controller = new FilmController();
		assertDoesNotThrow(() -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenDescription201_throws() {
		Film film = validFilm();
		film.setDescription("a".repeat(201));
		FilmController controller = new FilmController();
		assertThrows(ValidationException.class, () -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenReleaseDateBeforeMin_throws() {
		Film film = validFilm();
		film.setReleaseDate(LocalDate.of(1895, 12, 27));
		FilmController controller = new FilmController();
		assertThrows(ValidationException.class, () -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenReleaseDateExactlyMin_doesNotThrow() {
		Film film = validFilm();
		film.setReleaseDate(LocalDate.of(1895, 12, 28));
		FilmController controller = new FilmController();
		assertDoesNotThrow(() -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenDurationZero_throws() {
		Film film = validFilm();
		film.setDuration(0);
		FilmController controller = new FilmController();
		assertThrows(ValidationException.class, () -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenDurationNegative_throws() {
		Film film = validFilm();
		film.setDuration(-1);
		FilmController controller = new FilmController();
		assertThrows(ValidationException.class, () -> controller.addFilm(film));
	}

	@Test
	void addFilm_whenDurationPositive_doesNotThrow() {
		Film film = validFilm();
		film.setDuration(1);
		FilmController controller = new FilmController();
		assertDoesNotThrow(() -> controller.addFilm(film));
	}

	// ==================== User ====================

	private User validUser() {
		User user = new User();
		user.setEmail("user@example.com");
		user.setLogin("userlogin");
		user.setName("User Name");
		user.setBirthday(LocalDate.of(1990, 1, 1));
		return user;
	}

	@Test
	void createUser_whenValid_doesNotThrow() {
		UserController controller = new UserController();
		assertDoesNotThrow(() -> controller.createUser(validUser()));
	}

	@Test
	void createUser_whenEmailNull_throws() {
		User user = validUser();
		user.setEmail(null);
		UserController controller = new UserController();
		assertThrows(ValidationException.class, () -> controller.createUser(user));
	}

	@Test
	void createUser_whenEmailEmpty_throws() {
		User user = validUser();
		user.setEmail("");
		UserController controller = new UserController();
		assertThrows(ValidationException.class, () -> controller.createUser(user));
	}

	@Test
	void createUser_whenEmailWithoutAt_throws() {
		User user = validUser();
		user.setEmail("userexample.com");
		UserController controller = new UserController();
		assertThrows(ValidationException.class, () -> controller.createUser(user));
	}

	@Test
	void createUser_whenLoginNull_throws() {
		User user = validUser();
		user.setLogin(null);
		UserController controller = new UserController();
		assertThrows(ValidationException.class, () -> controller.createUser(user));
	}

	@Test
	void createUser_whenLoginEmpty_throws() {
		User user = validUser();
		user.setLogin("");
		UserController controller = new UserController();
		assertThrows(ValidationException.class, () -> controller.createUser(user));
	}

	@Test
	void createUser_whenLoginContainsSpace_throws() {
		User user = validUser();
		user.setLogin("user login");
		UserController controller = new UserController();
		assertThrows(ValidationException.class, () -> controller.createUser(user));
	}

	@Test
	void createUser_whenNameEmpty_usesLogin() {
		User user = validUser();
		user.setName("");
		UserController controller = new UserController();
		User created = controller.createUser(user);
		assertEquals("userlogin", created.getName());
	}

	@Test
	void createUser_whenNameNull_usesLogin() {
		User user = validUser();
		user.setName(null);
		UserController controller = new UserController();
		User created = controller.createUser(user);
		assertEquals("userlogin", created.getName());
	}

	@Test
	void createUser_whenBirthdayInFuture_throws() {
		User user = validUser();
		user.setBirthday(LocalDate.now().plusDays(1));
		UserController controller = new UserController();
		assertThrows(ValidationException.class, () -> controller.createUser(user));
	}

	@Test
	void createUser_whenBirthdayToday_doesNotThrow() {
		User user = validUser();
		user.setBirthday(LocalDate.now());
		UserController controller = new UserController();
		assertDoesNotThrow(() -> controller.createUser(user));
	}
}
