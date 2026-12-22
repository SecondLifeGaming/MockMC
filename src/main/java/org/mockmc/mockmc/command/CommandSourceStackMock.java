package org.mockmc.mockmc.command;

import com.google.common.base.Preconditions;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

public class CommandSourceStackMock implements CommandSourceStack
{

	private final Location location;
	private final CommandSender sender;
	private final Entity executor;

	public CommandSourceStackMock(Location location, CommandSender sender, Entity executor)
	{
		Preconditions.checkNotNull(location);
		this.location = location;
		this.sender = sender;
		this.executor = executor;
	}

	public static CommandSourceStack from(CommandSender sender)
	{
		if (sender instanceof Entity entity)
		{
			return new CommandSourceStackMock(entity.getLocation(), sender, entity);
		}
		return new CommandSourceStackMock(new Location(null, 0, 0, 0), sender, null);
	}

	@Override
	public @NotNull Location getLocation()
	{
		return location;
	}

	@Override
	public @NotNull CommandSender getSender()
	{
		return sender;
	}

	@Override
	public @Nullable Entity getExecutor()
	{
		return executor;
	}

	@Override
	public CommandSourceStack withLocation(@NotNull Location location)
	{
		Preconditions.checkNotNull(location);
		return new CommandSourceStackMock(location, sender, executor);
	}

	@Override
	public CommandSourceStack withExecutor(@NotNull Entity executor)
	{
		Preconditions.checkNotNull(location);
		return new CommandSourceStackMock(location, sender, executor);
	}

	@Override
	public @NotNull Entity getEntityOrThrow()
	{
		if (executor != null)
		{
			return executor;
		}
		if (sender instanceof Entity entity)
		{
			return entity;
		}
		throw new IllegalStateException("CommandSourceStack has no entity");
	}

	@Override
	public @NotNull org.bukkit.entity.Player getPlayerOrThrow()
	{
		if (sender instanceof org.bukkit.entity.Player player)
		{
			return player;
		}
		throw new IllegalStateException("CommandSourceStack sender is not a player");
	}

	@Override
	public void sendReply(@NotNull ComponentLike message)
	{
		this.sender.sendMessage(message);
	}

	@Override
	public void sendSuccess(@NotNull ComponentLike message, boolean broadcastToOps)
	{
		this.sender.sendMessage(message);
	}

	@Override
	public void sendFailure(@NotNull ComponentLike message)
	{
		this.sender.sendMessage(message);
	}

}
