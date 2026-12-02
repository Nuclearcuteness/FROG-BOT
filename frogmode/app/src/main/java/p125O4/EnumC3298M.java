package p125O4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.M */
/* loaded from: classes3.dex */
public final class EnumC3298M {

    /* renamed from: m */
    public static final EnumC3298M f11849m;

    /* renamed from: n */
    public static final EnumC3298M f11850n;

    /* renamed from: o */
    public static final EnumC3298M f11851o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC3298M[] f11852p;

    static {
        EnumC3298M enumC3298M = new EnumC3298M("DOWNLOADS", 0);
        f11849m = enumC3298M;
        EnumC3298M enumC3298M2 = new EnumC3298M("REMOVABLE", 1);
        f11850n = enumC3298M2;
        EnumC3298M enumC3298M3 = new EnumC3298M("PICKED_FOLDER", 2);
        f11851o = enumC3298M3;
        EnumC3298M[] enumC3298MArr = {enumC3298M, enumC3298M2, enumC3298M3};
        f11852p = enumC3298MArr;
        AbstractC12295c.m19540q(enumC3298MArr);
    }

    public static EnumC3298M valueOf(String str) {
        return (EnumC3298M) Enum.valueOf(EnumC3298M.class, str);
    }

    public static EnumC3298M[] values() {
        return (EnumC3298M[]) f11852p.clone();
    }
}
