package p389s4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s4.d */
/* loaded from: classes.dex */
public final class EnumC10882d {

    /* renamed from: m */
    public static final EnumC10882d f46284m;

    /* renamed from: n */
    public static final EnumC10882d f46285n;

    /* renamed from: o */
    public static final EnumC10882d f46286o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC10882d[] f46287p;

    static {
        EnumC10882d enumC10882d = new EnumC10882d("EXACT", 0);
        f46284m = enumC10882d;
        EnumC10882d enumC10882d2 = new EnumC10882d("INEXACT", 1);
        f46285n = enumC10882d2;
        EnumC10882d enumC10882d3 = new EnumC10882d("AUTOMATIC", 2);
        f46286o = enumC10882d3;
        EnumC10882d[] enumC10882dArr = {enumC10882d, enumC10882d2, enumC10882d3};
        f46287p = enumC10882dArr;
        AbstractC12295c.m19540q(enumC10882dArr);
    }

    public static EnumC10882d valueOf(String str) {
        return (EnumC10882d) Enum.valueOf(EnumC10882d.class, str);
    }

    public static EnumC10882d[] values() {
        return (EnumC10882d[]) f46287p.clone();
    }
}
