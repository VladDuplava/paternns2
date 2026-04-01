package behavioral;

import structural.composite.Device;

//iCloud, який синхронізує повідомлення між iPhone, Mac та iPad.

interface ICloudMediator { void sendMessage(String msg, Device device); }