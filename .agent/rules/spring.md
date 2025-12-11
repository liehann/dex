---
trigger: always_on
---

The directory structure for a Spring server is:

- com.company.project.api.dto          // DTO entities
- com.company.project.api.controller   // rest controllers
- com.company.project.api.client       // http clients to call the api server
- com.company.project.config       // spring config classes
- com.company.project.service.<entity> // services like GetEntityAction
- com.company.project.server           // The main class and interceptors like auth
- com.company.persistence.domain       // Spring database record objects like User
- com.company.persistence.repo         // Spring repos


As an example for Kuruvu's api server:
- com.kuruvu.apiserver.api.dto.UserDto
- com.kuruvu.apiserver.api.dto.controller.UserController
- com.kuruvu.apiserver.api.dto.client.UserClient
- com.kuruvu.apiserver.config.ExampleConfig
- com.kuruvu.apiserver.service.user.GetUserAction
- com.kuruvu.apiserver.service.user.ListUsersAction
- com.kuruvu.apiserver.service.user.UpdateUserAction
- com.kuruvu.apiserver.service.user.DeleteUserAction
- com.kuruvu.apiserver.service.user.CreateUserAction
- com.kuruvu.apiserver.server.ApiServer // the main class
- com.kuruvu.persistence.domain.User
- com.kuruvu.persistence.repo.UserRepo