package fr.acinq.secp256k1.jni;

import fr.acinq.secp256k1.NativeSecp256k1;
import fr.acinq.secp256k1.Secp256k1;
import p195W6.AbstractC5444k;

/* loaded from: classes.dex */
public final class NativeSecp256k1AndroidLoader {
    public static final NativeSecp256k1AndroidLoader INSTANCE = new NativeSecp256k1AndroidLoader();

    private NativeSecp256k1AndroidLoader() {
    }

    public static final synchronized Secp256k1 load() {
        NativeSecp256k1 nativeSecp256k1;
        synchronized (NativeSecp256k1AndroidLoader.class) {
            try {
                System.loadLibrary("secp256k1-jni");
                nativeSecp256k1 = NativeSecp256k1.INSTANCE;
            } catch (UnsatisfiedLinkError e3) {
                System.out.println((Object) "Could not load Android Secp256k1. Trying to extract JVM platform specific version.");
                try {
                    Object invoke = Class.forName("fr.acinq.secp256k1.jni.NativeSecp256k1JvmLoader").getMethod("load", null).invoke(null, null);
                    AbstractC5444k.m9026f(invoke, "null cannot be cast to non-null type fr.acinq.secp256k1.Secp256k1");
                    return (Secp256k1) invoke;
                } catch (ClassNotFoundException unused) {
                    throw e3;
                }
            }
        }
        return nativeSecp256k1;
    }
}
