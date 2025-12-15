package com.kifiukvasyl.UserServiceClient;

import java.util.List;

public interface UserClient {
    List<User> usersByCourseId(Long id);
}
