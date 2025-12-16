#include <bits/stdc++.h>
using namespace std;

/* ---------- USER ---------- */

class User {
public:
    void registerUser() {
        cout << "User registered successfully\n";
    }

    void login() {
        cout << "User logged in\n";
    }

    void logout() {
        cout << "User logged out\n";
    }

    void updateProfile() {
        cout << "User profile updated\n";
    }
};

/* ---------- MESSAGE ---------- */

class Message {
public:
    void send() {
        cout << "Message sent\n";
    }

    void deliver() {
        cout << "Message delivered\n";
    }

    void markAsRead() {
        cout << "Message marked as read\n";
    }
};

/* ---------- CHAT ---------- */

class Chat {
public:
    virtual void sendMessage() {
        cout << "Sending message in chat\n";
    }

    virtual void getMessages() {
        cout << "Fetching chat messages\n";
    }

    virtual ~Chat() {}
};

/* ---------- ONE TO ONE CHAT ---------- */

class PrivateChat : public Chat {
public:
    void startChat() {
        cout << "Private chat started\n";
    }

    void sendMessage() override {
        cout << "Sending message in private chat\n";
    }
};

/* ---------- GROUP CHAT ---------- */

class GroupChat : public Chat {
public:
    void createGroup() {
        cout << "Group created\n";
    }

    void addMember() {
        cout << "Member added to group\n";
    }

    void removeMember() {
        cout << "Member removed from group\n";
    }

    void leaveGroup() {
        cout << "Left the group\n";
    }

    void sendMessage() override {
        cout << "Sending message in group chat\n";
    }
};

/* ---------- SERVICES ---------- */

class UserService {
public:
    void createUser() {
        cout << "UserService: Creating user\n";
    }

    void deleteUser() {
        cout << "UserService: Deleting user\n";
    }

    void getUser() {
        cout << "UserService: Fetching user details\n";
    }
};

class MessageService {
public:
    void createMessage() {
        cout << "MessageService: Creating message\n";
    }

    void fetchMessages() {
        cout << "MessageService: Fetching messages\n";
    }
};

class ChatService {
public:
    void createPrivateChat() {
        cout << "ChatService: Private chat created\n";
    }

    void createGroupChat() {
        cout << "ChatService: Group chat created\n";
    }
};

/* ---------- NOTIFICATION ---------- */

class NotificationService {
public:
    void notifyUser() {
        cout << "Notification sent to user\n";
    }
};

/* ---------- PRESENCE ---------- */

class PresenceService {
public:
    void setOnline() {
        cout << "User is online\n";
    }

    void setOffline() {
        cout << "User is offline\n";
    }
};

/* ---------- MAIN CONTROLLER ---------- */

class WhatsAppController {
public:
    void sendMessage() {
        cout << "Controller: Sending message\n";
    }

    void receiveMessage() {
        cout << "Controller: Receiving message\n";
    }
};

/* ---------- MAIN ---------- */

int main() {

    User user;
    user.registerUser();
    user.login();

    PresenceService presence;
    presence.setOnline();

    PrivateChat privateChat;
    privateChat.startChat();
    privateChat.sendMessage();

    Message msg;
    msg.send();
    msg.deliver();
    msg.markAsRead();

    NotificationService notify;
    notify.notifyUser();

    user.logout();
    presence.setOffline();

    return 0;
}
