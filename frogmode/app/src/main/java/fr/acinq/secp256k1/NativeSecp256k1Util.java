package fr.acinq.secp256k1;

import p195W6.AbstractC5444k;

/* loaded from: classes3.dex */
public final class NativeSecp256k1Util {
    public static final NativeSecp256k1Util INSTANCE = new NativeSecp256k1Util();

    public static final class AssertFailException extends Exception {
        public AssertFailException(String str) {
            super(str);
        }
    }

    private NativeSecp256k1Util() {
    }

    public final void assertEquals(int i8, int i9, String str) {
        AbstractC5444k.m9028h(str, "message");
        if (i8 != i9) {
            throw new AssertFailException("FAIL: ".concat(str));
        }
    }
}
