package p175U4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: U4.e */
/* loaded from: classes3.dex */
public final class EnumC4780e {

    /* renamed from: n */
    public static final EnumC4780e f18946n;

    /* renamed from: o */
    public static final /* synthetic */ EnumC4780e[] f18947o;

    /* renamed from: p */
    public static final /* synthetic */ C3208b f18948p;

    /* renamed from: m */
    public final String f18949m;

    static {
        EnumC4780e enumC4780e = new EnumC4780e("ALL", 0, "All downloads");
        f18946n = enumC4780e;
        EnumC4780e[] enumC4780eArr = {enumC4780e, new EnumC4780e("UNWATCHED", 1, "Not finished"), new EnumC4780e("WATCHED", 2, "Watched"), new EnumC4780e("DOWNLOADING", 3, "Downloading")};
        f18947o = enumC4780eArr;
        f18948p = AbstractC12295c.m19540q(enumC4780eArr);
    }

    public EnumC4780e(String str, int i8, String str2) {
        this.f18949m = str2;
    }

    public static EnumC4780e valueOf(String str) {
        return (EnumC4780e) Enum.valueOf(EnumC4780e.class, str);
    }

    public static EnumC4780e[] values() {
        return (EnumC4780e[]) f18947o.clone();
    }
}
