package p320k5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.d */
/* loaded from: classes3.dex */
public final class EnumC9257d {

    /* renamed from: o */
    public static final EnumC9257d f39021o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC9257d[] f39022p;

    /* renamed from: q */
    public static final /* synthetic */ C3208b f39023q;

    /* renamed from: m */
    public final String f39024m;

    /* renamed from: n */
    public final String f39025n;

    static {
        EnumC9257d enumC9257d = new EnumC9257d(0, "ANIME", "Anime", "HENTAI_ANIME");
        f39021o = enumC9257d;
        EnumC9257d[] enumC9257dArr = {enumC9257d, new EnumC9257d(1, "MANGA", "Manga", "HENTAI_MANGA")};
        f39022p = enumC9257dArr;
        f39023q = AbstractC12295c.m19540q(enumC9257dArr);
    }

    public EnumC9257d(int i8, String str, String str2, String str3) {
        this.f39024m = str2;
        this.f39025n = str3;
    }

    public static EnumC9257d valueOf(String str) {
        return (EnumC9257d) Enum.valueOf(EnumC9257d.class, str);
    }

    public static EnumC9257d[] values() {
        return (EnumC9257d[]) f39022p.clone();
    }
}
