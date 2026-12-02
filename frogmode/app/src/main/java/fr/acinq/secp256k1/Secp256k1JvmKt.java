package fr.acinq.secp256k1;

import java.util.Locale;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;

/* loaded from: classes.dex */
public final class Secp256k1JvmKt {
    public static final Secp256k1 getSecpk256k1() {
        Secp256k1 tryLoad = tryLoad("android");
        if (tryLoad != null) {
            return tryLoad;
        }
        Secp256k1 tryLoad2 = tryLoad("jvm");
        if (tryLoad2 != null) {
            return tryLoad2;
        }
        throw new IllegalStateException("Could not load native Secp256k1 JNI library. Have you added the JNI dependency?");
    }

    private static final Secp256k1 tryLoad(String str) {
        String valueOf;
        try {
            StringBuilder sb = new StringBuilder("fr.acinq.secp256k1.jni.NativeSecp256k1");
            if (str.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                char charAt = str.charAt(0);
                if (Character.isLowerCase(charAt)) {
                    Locale locale = Locale.ROOT;
                    AbstractC5444k.m9027g(locale, "ROOT");
                    valueOf = AbstractC3487a.m6333g0(charAt, locale);
                } else {
                    valueOf = String.valueOf(charAt);
                }
                sb2.append((Object) valueOf);
                String substring = str.substring(1);
                AbstractC5444k.m9027g(substring, "substring(...)");
                sb2.append(substring);
                str = sb2.toString();
            }
            sb.append(str);
            sb.append("Loader");
            Object invoke = Class.forName(sb.toString()).getMethod("load", null).invoke(null, null);
            AbstractC5444k.m9026f(invoke, "null cannot be cast to non-null type fr.acinq.secp256k1.Secp256k1");
            return (Secp256k1) invoke;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
