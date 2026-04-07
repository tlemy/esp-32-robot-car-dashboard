import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import client.DatagramCommandClientSenderImpl;
import model.Command;

public class DatagramCommandClientSenderImplTest 
{
    @Test
    public void whenSendCommand_returnTrue()
    {
        DatagramCommandClientSenderImpl client = new DatagramCommandClientSenderImpl();
        Command comm = new Command(1, 2);

        assertTrue(client.send(comm));
    }
}
