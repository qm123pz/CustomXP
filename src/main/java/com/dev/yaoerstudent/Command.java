package com.dev.yaoerstudent;

import java.util.Arrays;
import java.util.List;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.BlockPos;
import net.minecraft.entity.player.EntityPlayer;

public class Command extends CommandBase {

    @Override
    public String getCommandName() {
        return "customxp";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/customxp help";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) throws CommandException {
        if (args == null || args.length == 0) {
            sendHelp(sender);
            return;
        }

        String sub = args[0].toLowerCase();

        if ("help".equals(sub)) {
            sendHelp(sender);
            return;
        }

        if ("enable".equals(sub)) {
            if (sender instanceof EntityPlayer && !State.ENABLED) {
                VanillaSnap.capture((EntityPlayer) sender);
            }
            State.ENABLED = true;
            Config.saveFromState();
            sender.addChatMessage(new ChatComponentText("[CustomXP] enabled"));
            return;
        }

        if ("disable".equals(sub)) {
            State.ENABLED = false;
            if (sender instanceof EntityPlayer) {
                VanillaSnap.restore((EntityPlayer) sender);
            }
            Config.saveFromState();
            sender.addChatMessage(new ChatComponentText("[CustomXP] disabled"));
            return;
        }

        if ("mode".equals(sub)) {
            if (args.length < 2) {
                sender.addChatMessage(new ChatComponentText("[CustomXP] Usage: /customxp mode <custom|random>"));
                return;
            }

            String mode = args[1].toLowerCase();
            if ("custom".equals(mode)) {
                State.MODE = State.Mode.CUSTOM;
                Config.saveFromState();
                sender.addChatMessage(new ChatComponentText("[CustomXP] mode set to custom"));
                return;
            }
            if ("random".equals(mode)) {
                State.MODE = State.Mode.RANDOM;
                Config.saveFromState();
                sender.addChatMessage(new ChatComponentText("[CustomXP] mode set to random"));
                return;
            }

            sender.addChatMessage(new ChatComponentText("[CustomXP] Unknown mode: " + mode));
            return;
        }

        if ("level".equals(sub)) {
            if (args.length < 2) {
                sender.addChatMessage(new ChatComponentText("[CustomXP] Usage: /customxp level <number>"));
                return;
            }

            int level = parseInt(args[1]);
            State.CUSTOM_LEVEL = level;
            Config.saveFromState();
            sender.addChatMessage(new ChatComponentText("[CustomXP] custom level set to " + level));
            return;
        }

        sender.addChatMessage(new ChatComponentText("[CustomXP] Unknown subcommand: " + sub));
        sendHelp(sender);
    }

    private void sendHelp(ICommandSender sender) {
        sender.addChatMessage(new ChatComponentText("[CustomXP] Commands:"));
        sender.addChatMessage(new ChatComponentText("/customxp mode custom  - custom mode (fixed level)"));
        sender.addChatMessage(new ChatComponentText("/customxp mode random  - random mode (1..10000 each tick)"));
        sender.addChatMessage(new ChatComponentText("/customxp level <n>    - set custom mode level"));
        sender.addChatMessage(new ChatComponentText("/customxp enable       - enable mod"));
        sender.addChatMessage(new ChatComponentText("/customxp disable      - disable mod"));
        sender.addChatMessage(new ChatComponentText("/customxp help         - show help"));
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
        if (args.length == 1) {
            return getListOfStringsMatchingLastWord(args, Arrays.asList("mode", "level", "enable", "disable", "help"));
        }
        if (args.length == 2 && "mode".equalsIgnoreCase(args[0])) {
            return getListOfStringsMatchingLastWord(args, Arrays.asList("custom", "random"));
        }
        return null;
    }
}
