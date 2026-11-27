package net.loyalnetwork.ravenessentials.mixin.world;

import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Final;

import java.util.Map;

@Mixin(CommandNode.class)
public abstract class CommandNodeMixin<S> implements CommandNodeAccess<S> {
    @Shadow @Final private Map<String, CommandNode<S>> children;
    @Shadow @Final private Map<String, LiteralCommandNode<S>> literals;
    @Shadow @Final private Map<String, ArgumentCommandNode<S, ?>> arguments;

    @Override
    public void ravenEssentials$removeChild(String name) {
        children.remove(name);
        literals.remove(name);
        arguments.remove(name);
    }
}
