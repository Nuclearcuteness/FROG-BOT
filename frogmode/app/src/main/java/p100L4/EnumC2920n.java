package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.n */
/* loaded from: classes.dex */
public final class EnumC2920n {

    /* renamed from: p */
    public static final C0027a f10544p;

    /* renamed from: q */
    public static final EnumC2920n f10545q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2920n[] f10546r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10547s;

    /* renamed from: m */
    public final String f10548m;

    /* renamed from: n */
    public final String f10549n;

    /* renamed from: o */
    public final int f10550o;

    static {
        EnumC2920n enumC2920n = new EnumC2920n(0, 16777215, "WHITE", "white", "White");
        f10545q = enumC2920n;
        EnumC2920n[] enumC2920nArr = {enumC2920n, new EnumC2920n(1, 16771899, "YELLOW", "yellow", "Yellow"), new EnumC2920n(2, 5099745, "CYAN", "cyan", "Cyan"), new EnumC2920n(3, 8505220, "GREEN", "green", "Green"), new EnumC2920n(4, 16744619, "MAGENTA", "magenta", "Magenta")};
        f10546r = enumC2920nArr;
        f10547s = AbstractC12295c.m19540q(enumC2920nArr);
        f10544p = new C0027a(20);
    }

    public EnumC2920n(int i8, int i9, String str, String str2, String str3) {
        this.f10548m = str2;
        this.f10549n = str3;
        this.f10550o = i9;
    }

    public static EnumC2920n valueOf(String str) {
        return (EnumC2920n) Enum.valueOf(EnumC2920n.class, str);
    }

    public static EnumC2920n[] values() {
        return (EnumC2920n[]) f10546r.clone();
    }
}
