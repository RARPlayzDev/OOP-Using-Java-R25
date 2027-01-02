interface Notification
{
    void send(String message);

    default void sendWithPrefix(String message)
    {
        send("Notification: " + message);
    }
}

class EmailNotification implements Notification
{
    @Override
    public void send(String message)
    {
        System.out.println("Email: " + message);
    }
}

class DefaultMethods
{
    public static void main(String[] args)
    {
        Notification notification = new EmailNotification();
        notification.sendWithPrefix("Exam at 10 AM");
    }
}
