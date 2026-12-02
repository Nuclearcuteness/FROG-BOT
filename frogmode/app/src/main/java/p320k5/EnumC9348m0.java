package p320k5;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k5.m0 */
/* loaded from: classes3.dex */
public final class EnumC9348m0 {

    /* renamed from: n */
    public static final EnumC9348m0 f39378n;

    /* renamed from: o */
    public static final EnumC9348m0 f39379o;

    /* renamed from: p */
    public static final EnumC9348m0 f39380p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC9348m0[] f39381q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f39382r;

    /* renamed from: m */
    public final String f39383m;

    static {
        EnumC9348m0 enumC9348m0 = new EnumC9348m0("VIDEO", 0, "Reality");
        f39378n = enumC9348m0;
        EnumC9348m0 enumC9348m02 = new EnumC9348m0("HENTAI", 1, "Hentai");
        f39379o = enumC9348m02;
        EnumC9348m0 enumC9348m03 = new EnumC9348m0("MODELS", 2, "Models");
        f39380p = enumC9348m03;
        EnumC9348m0[] enumC9348m0Arr = {enumC9348m0, enumC9348m02, enumC9348m03};
        f39381q = enumC9348m0Arr;
        f39382r = AbstractC12295c.m19540q(enumC9348m0Arr);
    }

    public EnumC9348m0(String str, int i8, String str2) {
        this.f39383m = str2;
    }

    public static EnumC9348m0 valueOf(String str) {
        return (EnumC9348m0) Enum.valueOf(EnumC9348m0.class, str);
    }

    public static EnumC9348m0[] values() {
        return (EnumC9348m0[]) f39381q.clone();
    }
}
