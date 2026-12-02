package p413v6;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: v6.i */
/* loaded from: classes.dex */
public final class EnumC11556i {

    /* renamed from: m */
    public static final EnumC11556i f49166m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC11556i[] f49167n;

    static {
        EnumC11556i enumC11556i = new EnumC11556i("DARKER", 0);
        EnumC11556i enumC11556i2 = new EnumC11556i("LIGHTER", 1);
        EnumC11556i enumC11556i3 = new EnumC11556i("NEARER", 2);
        f49166m = enumC11556i3;
        EnumC11556i[] enumC11556iArr = {enumC11556i, enumC11556i2, enumC11556i3, new EnumC11556i("FARTHER", 3)};
        f49167n = enumC11556iArr;
        AbstractC12295c.m19540q(enumC11556iArr);
    }

    public static EnumC11556i valueOf(String str) {
        return (EnumC11556i) Enum.valueOf(EnumC11556i.class, str);
    }

    public static EnumC11556i[] values() {
        return (EnumC11556i[]) f49167n.clone();
    }
}
