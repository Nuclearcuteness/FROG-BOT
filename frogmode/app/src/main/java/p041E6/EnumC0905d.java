package p041E6;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: E6.d */
/* loaded from: classes3.dex */
public final class EnumC0905d {

    /* renamed from: m */
    public static final EnumC0905d f3262m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC0905d[] f3263n;

    static {
        EnumC0905d enumC0905d = new EnumC0905d("WARNING", 0);
        f3262m = enumC0905d;
        EnumC0905d[] enumC0905dArr = {enumC0905d, new EnumC0905d("ERROR", 1), new EnumC0905d("HIDDEN", 2)};
        f3263n = enumC0905dArr;
        AbstractC12295c.m19540q(enumC0905dArr);
    }

    public static EnumC0905d valueOf(String str) {
        return (EnumC0905d) Enum.valueOf(EnumC0905d.class, str);
    }

    public static EnumC0905d[] values() {
        return (EnumC0905d[]) f3263n.clone();
    }
}
