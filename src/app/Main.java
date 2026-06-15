package app;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository();

        // Заповнюємо репозиторій тестовими даними
        repository.addUser(new User(1, "Олена", "olena@email.com"));
        repository.addUser(new User(2, "Іван", "ivan@email.com"));
        repository.addUser(new User(3, "Андрій", "andriy@email.com"));

        System.out.println("Пошук за ID");
        // Існуючий ID
        Optional<User> userById = repository.findUserById(2);
        userById.ifPresent(user -> System.out.println("Знайдено користувача: " + user));


        Optional<User> fakeUserById = repository.findUserById(99);
        if (fakeUserById.isEmpty()) {
            System.out.println("Користувача з ID 99 не знайдено.");
        }


        System.out.println("\nПошук за Email");

        Optional<User> userByEmail = repository.findUserByEmail("olena@email.com");
        userByEmail.ifPresent(user -> System.out.println("Знайдено користувача: " + user));


        Optional<User> fakeUserByEmail = repository.findUserByEmail("missing@email.com");
        if (!fakeUserByEmail.isPresent()) {
            System.out.println("Користувача з email 'missing@email.com' не знайдено.");
        }


        System.out.println("\nОтримання всіх користувачів");
        Optional<List<User>> allUsersOpt = repository.findAllUsers();


        allUsersOpt.ifPresent(usersList ->
                System.out.println("Список присутній. Кількість користувачів: " + usersList.size())
        );
    }
}
