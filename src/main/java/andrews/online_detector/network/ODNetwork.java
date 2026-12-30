package andrews.online_detector.network;

import andrews.online_detector.network.server.MessageServerSelectPlayer;

public class ODNetwork
{
	public static void registerNetworkMessages()
	{
		MessageServerSelectPlayer.registerPacket();
	}
}
