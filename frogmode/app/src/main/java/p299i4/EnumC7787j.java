package p299i4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i4.j */
/* loaded from: classes.dex */
public final class EnumC7787j {

    /* renamed from: m */
    public static final EnumC7787j f31911m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC7787j[] f31912n;

    static {
        EnumC7787j enumC7787j = new EnumC7787j("IGNORE", 0);
        EnumC7787j enumC7787j2 = new EnumC7787j("RESPECT_PERFORMANCE", 1);
        f31911m = enumC7787j2;
        EnumC7787j[] enumC7787jArr = {enumC7787j, enumC7787j2, new EnumC7787j("RESPECT_ALL", 2)};
        f31912n = enumC7787jArr;
        AbstractC12295c.m19540q(enumC7787jArr);
    }

    public static EnumC7787j valueOf(String str) {
        return (EnumC7787j) Enum.valueOf(EnumC7787j.class, str);
    }

    public static EnumC7787j[] values() {
        return (EnumC7787j[]) f31912n.clone();
    }
}
