package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.k */
/* loaded from: classes3.dex */
public final class EnumC2909k {

    /* renamed from: q */
    public static final C2967i f10486q;

    /* renamed from: r */
    public static final EnumC2909k f10487r;

    /* renamed from: s */
    public static final /* synthetic */ EnumC2909k[] f10488s;

    /* renamed from: t */
    public static final /* synthetic */ C3208b f10489t;

    /* renamed from: m */
    public final String f10490m;

    /* renamed from: n */
    public final String f10491n;

    /* renamed from: o */
    public final String f10492o;

    /* renamed from: p */
    public final String f10493p;

    static {
        EnumC2909k enumC2909k = new EnumC2909k(0, "SANS", "sans", "Sans", null, null);
        f10487r = enumC2909k;
        EnumC2909k[] enumC2909kArr = {enumC2909k, new EnumC2909k(1, "SERIF", "serif", "Serif", "serif", "serif"), new EnumC2909k(2, "MONOSPACE", "mono", "Mono", "monospace", "monospace"), new EnumC2909k(3, "CONDENSED", "condensed", "Narrow", "sans-serif-condensed", "'sans-serif-condensed', 'Roboto Condensed', sans-serif"), new EnumC2909k(4, "CASUAL", "casual", "Casual", "casual", "casual, 'Coming Soon', 'Comic Sans MS', cursive"), new EnumC2909k(5, "CURSIVE", "cursive", "Script", "cursive", "'Dancing Script', cursive")};
        f10488s = enumC2909kArr;
        f10489t = AbstractC12295c.m19540q(enumC2909kArr);
        f10486q = new C2967i(20);
    }

    public EnumC2909k(int i8, String str, String str2, String str3, String str4, String str5) {
        this.f10490m = str2;
        this.f10491n = str3;
        this.f10492o = str4;
        this.f10493p = str5;
    }

    public static EnumC2909k valueOf(String str) {
        return (EnumC2909k) Enum.valueOf(EnumC2909k.class, str);
    }

    public static EnumC2909k[] values() {
        return (EnumC2909k[]) f10488s.clone();
    }
}
