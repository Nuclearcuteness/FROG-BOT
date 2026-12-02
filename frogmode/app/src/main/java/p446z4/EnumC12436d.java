package p446z4;

import p442z0.AbstractC12295c;
import p445z3.C12387i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z4.d */
/* loaded from: classes.dex */
public final class EnumC12436d {

    /* renamed from: n */
    public static final C12387i f52427n;

    /* renamed from: o */
    public static final EnumC12436d f52428o;

    /* renamed from: p */
    public static final EnumC12436d f52429p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC12436d[] f52430q;

    /* renamed from: m */
    public final String f52431m;

    static {
        EnumC12436d enumC12436d = new EnumC12436d("ANILIST", 0, "AniList");
        f52428o = enumC12436d;
        EnumC12436d enumC12436d2 = new EnumC12436d("MAL", 1, "MyAnimeList");
        f52429p = enumC12436d2;
        EnumC12436d[] enumC12436dArr = {enumC12436d, enumC12436d2};
        f52430q = enumC12436dArr;
        AbstractC12295c.m19540q(enumC12436dArr);
        f52427n = new C12387i();
    }

    public EnumC12436d(String str, int i8, String str2) {
        this.f52431m = str2;
    }

    public static EnumC12436d valueOf(String str) {
        return (EnumC12436d) Enum.valueOf(EnumC12436d.class, str);
    }

    public static EnumC12436d[] values() {
        return (EnumC12436d[]) f52430q.clone();
    }
}
