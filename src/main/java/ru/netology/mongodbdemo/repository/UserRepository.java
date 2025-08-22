package ru.netology.mongodbdemo.repository;

import ru.netology.mongodbdemo.model.*;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    List<User> findByName(String name); // Поиск по имени
    List<User> findByAgeGreaterThan(int age); // Поиск по возрасту (старше заданного)
}