package client;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.*;
import java.net.InetSocketAddress;
import java.net.StandardProtocolFamily;
import model.Command;

public class DatagramCommandClientSenderImpl implements ClientSenderInterface<Command>
{
    private final static int PAYLOAD_SIZE = 8; // Bytes

    private DatagramChannel channel = null;
    private InetSocketAddress address = null; // move elsewhere

    public DatagramCommandClientSenderImpl()
    {
        try
        {
            address = new InetSocketAddress("192.168.4.1", 9012);
            channel = DatagramChannel.open(StandardProtocolFamily.INET);
        } 
        catch (Exception e)
        {
            // TODO:add s4j logger
        }
    }

    @Override
    public boolean send(Command comm)
    {
        ByteBuffer buff = ByteBuffer.allocate(PAYLOAD_SIZE);

        buff.order(ByteOrder.LITTLE_ENDIAN);
        buff.putInt(comm.getSpeed());
        buff.putInt(comm.getType());
        buff.flip();

        try
        {
            return 0 <= this.channel.send(buff, address);
        } 
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        return false;
    }
}
