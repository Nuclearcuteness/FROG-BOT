package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.i */
/* loaded from: classes.dex */
public final class EnumC2901i {

    /* renamed from: p */
    public static final C0027a f10444p;

    /* renamed from: q */
    public static final EnumC2901i f10445q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2901i[] f10446r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10447s;

    /* renamed from: m */
    public final String f10448m;

    /* renamed from: n */
    public final String f10449n;

    /* renamed from: o */
    public final int f10450o;

    static {
        EnumC2901i enumC2901i = new EnumC2901i(0, 0, "BLACK", "black", "Black");
        f10445q = enumC2901i;
        EnumC2901i[] enumC2901iArr = {enumC2901i, new EnumC2901i(1, 4868682, "GRAY", "gray", "Gray"), new EnumC2901i(2, 1059395, "NAVY", "navy", "Navy"), new EnumC2901i(3, 16777215, "WHITE", "white", "White")};
        f10446r = enumC2901iArr;
        f10447s = AbstractC12295c.m19540q(enumC2901iArr);
        f10444p = new C0027a(16);
    }

    public EnumC2901i(int i8, int i9, String str, String str2, String str3) {
        this.f10448m = str2;
        this.f10449n = str3;
        this.f10450o = i9;
    }

    public static EnumC2901i valueOf(String str) {
        return (EnumC2901i) Enum.valueOf(EnumC2901i.class, str);
    }

    public static EnumC2901i[] values() {
        return (EnumC2901i[]) f10446r.clone();
    }
}
