package p300i5;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i5.b */
/* loaded from: classes3.dex */
public final class EnumC8050b {

    /* renamed from: m */
    public static final EnumC8050b f33887m;

    /* renamed from: n */
    public static final EnumC8050b f33888n;

    /* renamed from: o */
    public static final EnumC8050b f33889o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC8050b[] f33890p;

    static {
        EnumC8050b enumC8050b = new EnumC8050b("PauseTransient", 0);
        f33887m = enumC8050b;
        EnumC8050b enumC8050b2 = new EnumC8050b("PauseFinal", 1);
        f33888n = enumC8050b2;
        EnumC8050b enumC8050b3 = new EnumC8050b("Resume", 2);
        f33889o = enumC8050b3;
        EnumC8050b[] enumC8050bArr = {enumC8050b, enumC8050b2, enumC8050b3};
        f33890p = enumC8050bArr;
        AbstractC12295c.m19540q(enumC8050bArr);
    }

    public static EnumC8050b valueOf(String str) {
        return (EnumC8050b) Enum.valueOf(EnumC8050b.class, str);
    }

    public static EnumC8050b[] values() {
        return (EnumC8050b[]) f33890p.clone();
    }
}
