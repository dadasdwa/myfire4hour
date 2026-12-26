package myfire;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.item.SwordItem;
import net.minecraft.util.ActionResult;

public class MyFire implements ModInitializer {

    @Override
    public void onInitialize() {

        AttackEntityCallback.EVENT.register(
            (player, world, hand, target, hitResult) -> {

                if (!world.isClient &&
                    player.getStackInHand(hand).getItem() instanceof SwordItem) {

                    target.setOnFireFor(4.0F);
                }

                return ActionResult.PASS;
            }
        );
    }
}
