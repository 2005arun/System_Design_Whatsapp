package client;

import model.Message;

public interface MessageListener {
    void onMessageReceived(Message message);
    void onError(String errorMessage);
}
