package model;

public class Command
{
    private int speed;
    private int type;

    public Command(int speed, int type)
    {
        this.speed = speed;
        this.type = type;
    }

    public int getSpeed()
    {
        return speed;
    }

    public int getType()
    {
        return type;
    }
}
