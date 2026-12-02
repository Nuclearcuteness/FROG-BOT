package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.g */
/* loaded from: classes3.dex */
public final class EnumC2893g {

    /* renamed from: p */
    public static final C2967i f10408p;

    /* renamed from: q */
    public static final EnumC2893g f10409q;

    /* renamed from: r */
    public static final EnumC2893g f10410r;

    /* renamed from: s */
    public static final EnumC2893g f10411s;

    /* renamed from: t */
    public static final /* synthetic */ EnumC2893g[] f10412t;

    /* renamed from: u */
    public static final /* synthetic */ C3208b f10413u;

    /* renamed from: m */
    public final String f10414m;

    /* renamed from: n */
    public final String f10415n;

    /* renamed from: o */
    public final String f10416o;

    static {
        EnumC2893g enumC2893g = new EnumC2893g("NONE", 0, "none", "None", "The plain background colour above");
        f10409q = enumC2893g;
        EnumC2893g enumC2893g2 = new EnumC2893g("ANIME", 1, "anime", "From an anime", "Pick a title, then one of its backdrops");
        f10410r = enumC2893g2;
        EnumC2893g enumC2893g3 = new EnumC2893g("IMAGE", 2, "image", "Your own image", "A picture from this device");
        f10411s = enumC2893g3;
        EnumC2893g[] enumC2893gArr = {enumC2893g, enumC2893g2, enumC2893g3};
        f10412t = enumC2893gArr;
        f10413u = AbstractC12295c.m19540q(enumC2893gArr);
        f10408p = new C2967i(19);
    }

    public EnumC2893g(String str, int i8, String str2, String str3, String str4) {
        this.f10414m = str2;
        this.f10415n = str3;
        this.f10416o = str4;
    }

    /* renamed from: a */
    public static C3208b m5206a() {
        return f10413u;
    }

    public static EnumC2893g valueOf(String str) {
        return (EnumC2893g) Enum.valueOf(EnumC2893g.class, str);
    }

    public static EnumC2893g[] values() {
        return (EnumC2893g[]) f10412t.clone();
    }
}
