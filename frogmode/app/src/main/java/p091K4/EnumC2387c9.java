package p091K4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: K4.c9 */
/* loaded from: classes3.dex */
public final class EnumC2387c9 {

    /* renamed from: m */
    public static final EnumC2387c9 f8652m;

    /* renamed from: n */
    public static final EnumC2387c9 f8653n;

    /* renamed from: o */
    public static final EnumC2387c9 f8654o;

    /* renamed from: p */
    public static final EnumC2387c9 f8655p;

    /* renamed from: q */
    public static final EnumC2387c9 f8656q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2387c9[] f8657r;

    static {
        EnumC2387c9 enumC2387c9 = new EnumC2387c9("INVALID_PROGRESS", 0);
        f8652m = enumC2387c9;
        EnumC2387c9 enumC2387c92 = new EnumC2387c9("MISSING_MAL_ID", 1);
        f8653n = enumC2387c92;
        EnumC2387c9 enumC2387c93 = new EnumC2387c9("ALREADY_AT_OR_AHEAD", 2);
        f8654o = enumC2387c93;
        EnumC2387c9 enumC2387c94 = new EnumC2387c9("REMOTE_COMPLETED", 3);
        f8655p = enumC2387c94;
        EnumC2387c9 enumC2387c95 = new EnumC2387c9("NO_CHANGE", 4);
        f8656q = enumC2387c95;
        EnumC2387c9[] enumC2387c9Arr = {enumC2387c9, enumC2387c92, enumC2387c93, enumC2387c94, enumC2387c95};
        f8657r = enumC2387c9Arr;
        AbstractC12295c.m19540q(enumC2387c9Arr);
    }

    public static EnumC2387c9 valueOf(String str) {
        return (EnumC2387c9) Enum.valueOf(EnumC2387c9.class, str);
    }

    public static EnumC2387c9[] values() {
        return (EnumC2387c9[]) f8657r.clone();
    }
}
