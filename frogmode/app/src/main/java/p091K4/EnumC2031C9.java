package p091K4;

import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: K4.C9 */
/* loaded from: classes3.dex */
public final class EnumC2031C9 {

    /* renamed from: n */
    public static final EnumC2031C9 f7359n;

    /* renamed from: o */
    public static final EnumC2031C9 f7360o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC2031C9[] f7361p;

    /* renamed from: m */
    public final String f7362m;

    static {
        EnumC2031C9 enumC2031C9 = new EnumC2031C9("SUB", 0, "sub");
        f7359n = enumC2031C9;
        EnumC2031C9 enumC2031C92 = new EnumC2031C9("DUB", 1, "dub");
        f7360o = enumC2031C92;
        EnumC2031C9[] enumC2031C9Arr = {enumC2031C9, enumC2031C92};
        f7361p = enumC2031C9Arr;
        AbstractC12295c.m19540q(enumC2031C9Arr);
    }

    public EnumC2031C9(String str, int i8, String str2) {
        this.f7362m = str2;
    }

    public static EnumC2031C9 valueOf(String str) {
        return (EnumC2031C9) Enum.valueOf(EnumC2031C9.class, str);
    }

    public static EnumC2031C9[] values() {
        return (EnumC2031C9[]) f7361p.clone();
    }
}
