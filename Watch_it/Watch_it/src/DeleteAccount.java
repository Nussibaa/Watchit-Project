public class DeleteAccount {

    public void deleteUser(String username) {
        FileHandler.getUsers().removeIf(user -> user.getUsername().equals(username));
        System.out.println(username + "'s has been deleted");
    }

}
