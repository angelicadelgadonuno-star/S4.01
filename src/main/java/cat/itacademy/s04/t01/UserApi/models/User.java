package cat.itacademy.s04.t01.UserApi.models;

import java.util.UUID;

public record User(UUID id, String name, String email) {

}
