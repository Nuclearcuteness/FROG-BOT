package p322k7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k7.b0 */
/* loaded from: classes.dex */
public final class EnumC9506b0 {

    /* renamed from: m */
    public static final EnumC9506b0 f40097m;

    /* renamed from: n */
    public static final EnumC9506b0 f40098n;

    /* renamed from: o */
    public static final EnumC9506b0 f40099o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC9506b0[] f40100p;

    static {
        EnumC9506b0 enumC9506b0 = new EnumC9506b0("START", 0);
        f40097m = enumC9506b0;
        EnumC9506b0 enumC9506b02 = new EnumC9506b0("STOP", 1);
        f40098n = enumC9506b02;
        EnumC9506b0 enumC9506b03 = new EnumC9506b0("STOP_AND_RESET_REPLAY_CACHE", 2);
        f40099o = enumC9506b03;
        EnumC9506b0[] enumC9506b0Arr = {enumC9506b0, enumC9506b02, enumC9506b03};
        f40100p = enumC9506b0Arr;
        AbstractC12295c.m19540q(enumC9506b0Arr);
    }

    public static EnumC9506b0 valueOf(String str) {
        return (EnumC9506b0) Enum.valueOf(EnumC9506b0.class, str);
    }

    public static EnumC9506b0[] values() {
        return (EnumC9506b0[]) f40100p.clone();
    }
}
