package client;

public interface ClientSenderInterface<T>
{
    public boolean send(T obj);    
}
