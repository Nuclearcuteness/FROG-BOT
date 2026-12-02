package p239b5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: b5.B0 */
/* loaded from: classes3.dex */
public final class EnumC6351B0 {

    /* renamed from: m */
    public static final EnumC6351B0 f25659m;

    /* renamed from: n */
    public static final EnumC6351B0 f25660n;

    /* renamed from: o */
    public static final EnumC6351B0 f25661o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC6351B0[] f25662p;

    static {
        EnumC6351B0 enumC6351B0 = new EnumC6351B0("NAME", 0);
        f25659m = enumC6351B0;
        EnumC6351B0 enumC6351B02 = new EnumC6351B0("AVATAR", 1);
        f25660n = enumC6351B02;
        EnumC6351B0 enumC6351B03 = new EnumC6351B0("LOCK", 2);
        f25661o = enumC6351B03;
        EnumC6351B0[] enumC6351B0Arr = {enumC6351B0, enumC6351B02, enumC6351B03};
        f25662p = enumC6351B0Arr;
        AbstractC12295c.m19540q(enumC6351B0Arr);
    }

    public static EnumC6351B0 valueOf(String str) {
        return (EnumC6351B0) Enum.valueOf(EnumC6351B0.class, str);
    }

    public static EnumC6351B0[] values() {
        return (EnumC6351B0[]) f25662p.clone();
    }
}
