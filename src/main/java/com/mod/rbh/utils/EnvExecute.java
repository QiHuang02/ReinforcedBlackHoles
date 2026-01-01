package com.mod.rbh.utils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.DistExecutor;

import java.util.function.Supplier;

public class EnvExecute {

    // TODO non-forge
    public static void runOnClient(Supplier<Runnable> toRun) {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, toRun);
    }

}

