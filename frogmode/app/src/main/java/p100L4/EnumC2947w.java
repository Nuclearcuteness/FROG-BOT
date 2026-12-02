package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.w */
/* loaded from: classes3.dex */
public final class EnumC2947w {

    /* renamed from: p */
    public static final EnumC2947w f10644p;

    /* renamed from: q */
    public static final EnumC2947w f10645q;

    /* renamed from: r */
    public static final EnumC2947w f10646r;

    /* renamed from: s */
    public static final EnumC2947w f10647s;

    /* renamed from: t */
    public static final EnumC2947w f10648t;

    /* renamed from: u */
    public static final EnumC2947w f10649u;

    /* renamed from: v */
    public static final /* synthetic */ EnumC2947w[] f10650v;

    /* renamed from: w */
    public static final /* synthetic */ C3208b f10651w;

    /* renamed from: m */
    public final String f10652m;

    /* renamed from: n */
    public final String f10653n;

    /* renamed from: o */
    public final boolean f10654o;

    static {
        EnumC2947w enumC2947w = new EnumC2947w("NAVIGATION", 0, "Navigation bar", "Blur the page behind the bottom menu", false);
        f10644p = enumC2947w;
        EnumC2947w enumC2947w2 = new EnumC2947w("HOME", 1, "Home", "Genre pills, spotlight tags, card buttons and the header", false);
        f10645q = enumC2947w2;
        EnumC2947w enumC2947w3 = new EnumC2947w("DETAILS", 2, "Details", "The header once you scroll down a title", true);
        f10646r = enumC2947w3;
        EnumC2947w enumC2947w4 = new EnumC2947w("BROWSE", 3, "Browse", "The search header over the results", true);
        f10647s = enumC2947w4;
        EnumC2947w enumC2947w5 = new EnumC2947w("POPUPS", 4, "Popups", "Blur the screen behind popups and sheets", false);
        f10648t = enumC2947w5;
        EnumC2947w enumC2947w6 = new EnumC2947w("REFRESH", 5, "Refresh spinner", "The circle you pull down to reload a page", true);
        f10649u = enumC2947w6;
        EnumC2947w[] enumC2947wArr = {enumC2947w, enumC2947w2, enumC2947w3, enumC2947w4, enumC2947w5, enumC2947w6};
        f10650v = enumC2947wArr;
        f10651w = AbstractC12295c.m19540q(enumC2947wArr);
    }

    public EnumC2947w(String str, int i8, String str2, String str3, boolean z8) {
        this.f10652m = str2;
        this.f10653n = str3;
        this.f10654o = z8;
    }

    /* renamed from: b */
    public static C3208b m5227b() {
        return f10651w;
    }

    public static EnumC2947w valueOf(String str) {
        return (EnumC2947w) Enum.valueOf(EnumC2947w.class, str);
    }

    public static EnumC2947w[] values() {
        return (EnumC2947w[]) f10650v.clone();
    }

    /* renamed from: a */
    public final boolean m5228a() {
        return this.f10654o;
    }
}
