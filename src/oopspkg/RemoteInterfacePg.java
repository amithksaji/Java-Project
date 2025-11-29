package oopspkg;

interface TVRemote{
	public void ChannelUp();
	public void ChannelDown();
	public void VolUP();
	public void VolDown();
}

interface SmartTVRemote extends TVRemote{
	public void YouTube();
	public void Prime();
}

class TV implements SmartTVRemote{

	@Override
	public void ChannelUp() {
		System.out.println("Channel Up");
		
	}

	@Override
	public void ChannelDown() {
		System.out.println("Channel Down");
		
	}

	@Override
	public void VolUP() {
		System.out.println("Volume Up");
		
	}

	@Override
	public void VolDown() {
		System.out.println("Volume Down");
		
	}

	@Override
	public void YouTube() {
		System.out.println("YouTube");
	}

	@Override
	public void Prime() {
		System.out.println("Prime");
	}

}

public class RemoteInterfacePg {

	public static void main(String[] args) {
		SmartTVRemote ob=new TV();
		ob.ChannelUp();
		ob.ChannelDown();
		ob.VolUP();
		ob.VolDown();
		ob.YouTube();
		ob.Prime();
	}

}