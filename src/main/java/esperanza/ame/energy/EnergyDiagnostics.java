package esperanza.ame.energy;

import com.mojang.brigadier.arguments.LongArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class EnergyDiagnostics {
    public static void register(RegisterCommandsEvent event) {
        var root = Commands.literal("ametest").requires(source -> source.hasPermission(2));
        root.then(Commands.literal("status").then(Commands.argument("target", EntityArgument.entity())
            .executes(ctx -> status(ctx.getSource(), EntityArgument.getEntity(ctx, "target")))));
        root.then(Commands.literal("initialize").then(Commands.argument("target", EntityArgument.entity())
            .then(Commands.argument("manaCapacity", LongArgumentType.longArg(0))
            .then(Commands.argument("auraCapacity", LongArgumentType.longArg(0))
            .executes(ctx -> {
                var target = EntityArgument.getEntity(ctx, "target");
                if (!(target instanceof LivingEntity living)) return invalid(ctx.getSource());
                if (living.hasData(IndividualEnergyData.ENERGY.get())) {
                    ctx.getSource().sendFailure(Component.literal("Energy data already initialized; refusing overwrite."));
                    return 0;
                }
                IndividualEnergyData.save(living, new IndividualEnergy(
                    LongArgumentType.getLong(ctx, "manaCapacity"), LongArgumentType.getLong(ctx, "auraCapacity")));
                return status(ctx.getSource(), living);
            })))));
        for (String operation : new String[]{"insert", "consume"}) {
            var op = Commands.literal(operation);
            for (String type : new String[]{"mana", "aura"}) {
                op.then(Commands.literal(type).then(Commands.argument("target", EntityArgument.entity())
                    .then(Commands.argument("amount", LongArgumentType.longArg(0)).executes(ctx -> {
                        var target = EntityArgument.getEntity(ctx, "target");
                        if (!(target instanceof LivingEntity living)) return invalid(ctx.getSource());
                        if (!living.hasData(IndividualEnergyData.ENERGY.get())) {
                            ctx.getSource().sendFailure(Component.literal("Initialize energy data first."));
                            return 0;
                        }
                        var energy = IndividualEnergyData.load(living);
                        var storage = type.equals("mana") ? energy.mana() : energy.aura();
                        long amount = LongArgumentType.getLong(ctx, "amount");
                        long changed = operation.equals("insert") ? storage.insert(amount) : storage.consume(amount);
                        IndividualEnergyData.save(living, energy);
                        ctx.getSource().sendSuccess(() -> Component.literal(type + " " + operation + ": " + changed), false);
                        return status(ctx.getSource(), living);
                    }))));
            }
            root.then(op);
        }
        event.getDispatcher().register(root);
    }

    private static int invalid(CommandSourceStack source) {
        source.sendFailure(Component.literal("Target must be a living entity."));
        return 0;
    }

    private static int status(CommandSourceStack source, net.minecraft.world.entity.Entity target) {
        if (!(target instanceof LivingEntity living)) return invalid(source);
        if (!living.hasData(IndividualEnergyData.ENERGY.get())) {
            source.sendSuccess(() -> Component.literal("Energy data not initialized."), false);
            return 1;
        }
        var energy = IndividualEnergyData.load(living);
        source.sendSuccess(() -> Component.literal(living.getName().getString() +
            " | Mana: " + energy.mana().stored() + "/" + energy.mana().capacity() +
            " | Aura: " + energy.aura().stored() + "/" + energy.aura().capacity()), false);
        return 1;
    }

    private EnergyDiagnostics() {}
}
