package lwgame.manageqq.commands.model;

import lwgame.manageqq.mirai.MiraiGroup;
import lwgame.manageqq.mirai.MiraiMember;
import lwgame.manageqq.mirai.message.MessageChain;

import java.util.List;

public class CommandContext {

    private final MiraiMember sender;
    private final MiraiGroup group;
    private final long senderId;
    private final long groupId;
    private final MessageChain message;
    private final String commandName;
    private final List<String> args;
    private CommandResult lastResult = null;

    public CommandContext(MiraiMember sender, MiraiGroup group, MessageChain message,
                          String commandName, List<String> args) {
        this.sender = sender;
        this.senderId = sender.getId();
        this.group = group;
        this.groupId = group.getId();
        this.message = message;
        this.commandName = commandName;
        this.args = args;
    }

    public MiraiMember getSender() { return sender; }
    public long getSenderId() { return senderId; }
    public MiraiGroup getGroup() { return group; }
    public long getGroupId() { return groupId; }
    public MessageChain getMessage() { return message; }
    public String getCommandName() { return commandName; }
    public List<String> getArgs() { return args; }
    public CommandResult getLastResult() { return lastResult; }
    public void setLastResult(CommandResult result) { this.lastResult = result; }
}