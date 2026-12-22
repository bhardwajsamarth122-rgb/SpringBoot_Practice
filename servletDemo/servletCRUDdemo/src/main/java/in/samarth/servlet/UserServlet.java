package in.samarth.servlet;

import in.samarth.model.User;
import in.samarth.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    // Create --> POST --> /users + body
    // Read --> GET --> /user/{id} or /users?id=1
    // readAll --> GET--> /users
    // Update --> PUT --> /users
    // Delete --> DELETE --> /users?id=1

    // TomCat --> GET /users
    // UserServlet serv = new UserServlet
    // call serv.doGet();

    private UserService userService = new UserService();
    // Who will inject dependency

    @Override
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        if (idParam == null) {
            // it means we are calling get all
            List<User> users = userService.getAllUsers();
            response.setStatus(200);
            response.setContentType("application/json");
            response.getWriter().write(
                    usersToString(users)
            );
            return;
        }

        Integer id = Integer.parseInt(idParam);

        User user = userService.getUserIdBy(id);

        if (user == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +
                            "  \"message\": \"User not found\"\n" +
                            "}"
            );
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(
                userToString(user)
        );
    }

    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (idParam == null || name == null || email == null || mobile == null) {
            // return 400 error
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +
                            "  \"message\": \"Some fields are missing\"\n" +
                            "}"
            );
            return;
        }

        Integer id = Integer.parseInt(idParam);
        User user = new User(id, name, email, mobile);
        User createdUser = userService.createUser(user);

        // return in JSON Format
        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write(
                "{\n" +
                        " \"message\": \"User created\"\n" +
                        "}"
        );
    }

    @Override
    public void doPut(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (idParam == null || name == null || email == null || mobile == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +
                            "  \"message\": \"Some fields are missing\"\n" +
                            "}"
            );
            return;
        }

        Integer id = Integer.parseInt(idParam);
        User user = new User(id, name, email, mobile);
        User updatedUser = userService.updateUser(id, user);

        if (updatedUser == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +
                            "  \"message\": \"User not found\"\n" +
                            "}"
            );
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(
                "{\n" +
                        " \"message\": \"User updated\"\n" +
                        "}"
        );
    }

    @Override
    public void doDelete(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");

        if (idParam == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +
                            "  \"message\": \"Id is missing\"\n" +
                            "}"
            );
            return;
        }

        Integer id = Integer.parseInt(idParam);
        User deletedUser = userService.deleteUser(id);

        if (deletedUser == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +
                            "  \"message\": \"User not found\"\n" +
                            "}"
            );
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(
                "{\n" +
                        " \"message\": \"User deleted\"\n" +
                        "}"
        );
    }

    private String userToString(User user){
        return "{\n" +

                " \"id\" : " + user.getId() +",\n" +
                " \"name\" : \""+ user.getName() +"\",\n" +
                " \"email\" : \"" + user.getEmail() +"\",\n" +
                " \"mobile\" : \"" +user.getMobile() +"\"\n" +
                "}";
    }

    public String usersToString(List<User> lst){
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for(int i = 0; i < lst.size(); i++){
            sb.append(userToString(lst.get(i)));
            if(i < lst.size() - 1){
                sb.append(",");
            }
        }

        sb.append("]");

        return sb.toString();
    }
}
