package p184V4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: V4.q */
/* loaded from: classes3.dex */
public final class EnumC5007q {

    /* renamed from: A */
    public static final /* synthetic */ C3208b f20254A;

    /* renamed from: p */
    public static final C5004p f20255p;

    /* renamed from: q */
    public static final EnumC5007q f20256q;

    /* renamed from: r */
    public static final EnumC5007q f20257r;

    /* renamed from: s */
    public static final EnumC5007q f20258s;

    /* renamed from: t */
    public static final EnumC5007q f20259t;

    /* renamed from: u */
    public static final EnumC5007q f20260u;

    /* renamed from: v */
    public static final EnumC5007q f20261v;

    /* renamed from: w */
    public static final EnumC5007q f20262w;

    /* renamed from: x */
    public static final EnumC5007q f20263x;

    /* renamed from: y */
    public static final EnumC5007q f20264y;

    /* renamed from: z */
    public static final /* synthetic */ EnumC5007q[] f20265z;

    /* renamed from: m */
    public final String f20266m;

    /* renamed from: n */
    public final String f20267n;

    /* renamed from: o */
    public final String f20268o;

    static {
        EnumC5007q enumC5007q = new EnumC5007q("CONTINUE", 0, "continue", "Continue Watching", "Continue Watching");
        f20256q = enumC5007q;
        EnumC5007q enumC5007q2 = new EnumC5007q("FOR_YOU", 1, "for_you", "For You", "For you");
        f20257r = enumC5007q2;
        EnumC5007q enumC5007q3 = new EnumC5007q("BECAUSE", 2, "because", "Because you watched…", "Because you watched…");
        f20258s = enumC5007q3;
        EnumC5007q enumC5007q4 = new EnumC5007q("NEWEST", 3, "newest", "New Episodes", "Latest releases");
        f20259t = enumC5007q4;
        EnumC5007q enumC5007q5 = new EnumC5007q("TRENDING", 4, "trending", "Trending", "Trending now");
        f20260u = enumC5007q5;
        EnumC5007q enumC5007q6 = new EnumC5007q("POPULAR", 5, "popular", "Popular This Season", "Popular this season");
        f20261v = enumC5007q6;
        EnumC5007q enumC5007q7 = new EnumC5007q("TOP_RATED", 6, "top_rated", "Top Rated", "Top rated");
        f20262w = enumC5007q7;
        EnumC5007q enumC5007q8 = new EnumC5007q("MOVIES", 7, "movies", "Movies", "Movies");
        f20263x = enumC5007q8;
        EnumC5007q enumC5007q9 = new EnumC5007q("UPCOMING", 8, "upcoming", "Upcoming", "Upcoming");
        f20264y = enumC5007q9;
        EnumC5007q[] enumC5007qArr = {enumC5007q, enumC5007q2, enumC5007q3, enumC5007q4, enumC5007q5, enumC5007q6, enumC5007q7, enumC5007q8, enumC5007q9};
        f20265z = enumC5007qArr;
        f20254A = AbstractC12295c.m19540q(enumC5007qArr);
        f20255p = new C5004p();
    }

    public EnumC5007q(String str, int i8, String str2, String str3, String str4) {
        this.f20266m = str2;
        this.f20267n = str3;
        this.f20268o = str4;
    }

    /* renamed from: a */
    public static C3208b m8217a() {
        return f20254A;
    }

    public static EnumC5007q valueOf(String str) {
        return (EnumC5007q) Enum.valueOf(EnumC5007q.class, str);
    }

    public static EnumC5007q[] values() {
        return (EnumC5007q[]) f20265z.clone();
    }
}
