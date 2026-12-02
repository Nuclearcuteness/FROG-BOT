package p100L4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.B */
/* loaded from: classes.dex */
public final class EnumC2795B {

    /* renamed from: p */
    public static final C2792A f9859p;

    /* renamed from: q */
    public static final EnumC2795B f9860q;

    /* renamed from: r */
    public static final EnumC2795B f9861r;

    /* renamed from: s */
    public static final EnumC2795B f9862s;

    /* renamed from: t */
    public static final EnumC2795B f9863t;

    /* renamed from: u */
    public static final EnumC2795B f9864u;

    /* renamed from: v */
    public static final EnumC2795B f9865v;

    /* renamed from: w */
    public static final EnumC2795B f9866w;

    /* renamed from: x */
    public static final /* synthetic */ EnumC2795B[] f9867x;

    /* renamed from: y */
    public static final /* synthetic */ C3208b f9868y;

    /* renamed from: m */
    public final String f9869m;

    /* renamed from: n */
    public final String f9870n;

    /* renamed from: o */
    public final String f9871o;

    static {
        EnumC2795B enumC2795B = new EnumC2795B("SCORE", 0, "score", "Score", "The star rating, and your own score in My library");
        f9860q = enumC2795B;
        EnumC2795B enumC2795B2 = new EnumC2795B("DUB", 1, "dub", "Dub marker", "The DUB tag on titles with an English dub");
        f9861r = enumC2795B2;
        EnumC2795B enumC2795B3 = new EnumC2795B("NEW_EPISODES", 2, "new_episodes", "New episodes", "The \"3 NEW\" count on a library title that has aired past you");
        f9862s = enumC2795B3;
        EnumC2795B enumC2795B4 = new EnumC2795B("PROGRESS", 3, "progress", "Episode progress", "How far into a library title you are, as 5/12");
        f9863t = enumC2795B4;
        EnumC2795B enumC2795B5 = new EnumC2795B("ADULT", 4, "adult", "Adult marker", "The 18+ tag on adult titles");
        f9864u = enumC2795B5;
        EnumC2795B enumC2795B6 = new EnumC2795B("TITLE", 5, "title", "Title", "The name under the artwork");
        f9865v = enumC2795B6;
        EnumC2795B enumC2795B7 = new EnumC2795B("DETAILS", 6, "details", "Details line", "Format, year and episode count under the title");
        f9866w = enumC2795B7;
        EnumC2795B[] enumC2795BArr = {enumC2795B, enumC2795B2, enumC2795B3, enumC2795B4, enumC2795B5, enumC2795B6, enumC2795B7};
        f9867x = enumC2795BArr;
        f9868y = AbstractC12295c.m19540q(enumC2795BArr);
        f9859p = new C2792A(0);
    }

    public EnumC2795B(String str, int i8, String str2, String str3, String str4) {
        this.f9869m = str2;
        this.f9870n = str3;
        this.f9871o = str4;
    }

    public static EnumC2795B valueOf(String str) {
        return (EnumC2795B) Enum.valueOf(EnumC2795B.class, str);
    }

    public static EnumC2795B[] values() {
        return (EnumC2795B[]) f9867x.clone();
    }
}
