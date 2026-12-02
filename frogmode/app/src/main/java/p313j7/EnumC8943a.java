package p313j7;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j7.a */
/* loaded from: classes.dex */
public final class EnumC8943a {

    /* renamed from: m */
    public static final EnumC8943a f37468m;

    /* renamed from: n */
    public static final EnumC8943a f37469n;

    /* renamed from: o */
    public static final EnumC8943a f37470o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC8943a[] f37471p;

    static {
        EnumC8943a enumC8943a = new EnumC8943a("SUSPEND", 0);
        f37468m = enumC8943a;
        EnumC8943a enumC8943a2 = new EnumC8943a("DROP_OLDEST", 1);
        f37469n = enumC8943a2;
        EnumC8943a enumC8943a3 = new EnumC8943a("DROP_LATEST", 2);
        f37470o = enumC8943a3;
        EnumC8943a[] enumC8943aArr = {enumC8943a, enumC8943a2, enumC8943a3};
        f37471p = enumC8943aArr;
        AbstractC12295c.m19540q(enumC8943aArr);
    }

    public static EnumC8943a valueOf(String str) {
        return (EnumC8943a) Enum.valueOf(EnumC8943a.class, str);
    }

    public static EnumC8943a[] values() {
        return (EnumC8943a[]) f37471p.clone();
    }
}
