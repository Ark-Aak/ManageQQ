package lwgame.manageqq.commands.model;

import lwgame.manageqq.mirai.message.MessageChain;

public class CommandResult {
    private final boolean success;
    private final MessageChain response;
    private final String errorMessage;

    private CommandResult(boolean success, MessageChain response, String errorMessage) {
        this.success = success;
        this.response = response;
        this.errorMessage = errorMessage;
    }

    public static CommandResult success(MessageChain response) {
        return new CommandResult(true, response, null);
    }

    public static CommandResult success(String message) {
        return success(MessageChain.buildChain(message));
    }

    public static CommandResult failure(String errorMessage) {
        return new CommandResult(false, null, errorMessage);
    }

    // Getters
    public boolean isSuccess() { return success; }
    public MessageChain getResponse() { return response; }
    public String getErrorMessage() { return errorMessage; }
}