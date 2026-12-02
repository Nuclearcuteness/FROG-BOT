package p159S4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: S4.n0 */
/* loaded from: classes.dex */
public final class EnumC4170n0 {

    /* renamed from: n */
    public static final EnumC4170n0 f15580n;

    /* renamed from: o */
    public static final EnumC4170n0 f15581o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC4170n0[] f15582p;

    /* renamed from: q */
    public static final /* synthetic */ C3208b f15583q;

    /* renamed from: m */
    public final String f15584m;

    static {
        EnumC4170n0 enumC4170n0 = new EnumC4170n0("HOME", 0, "Home");
        f15580n = enumC4170n0;
        EnumC4170n0 enumC4170n02 = new EnumC4170n0("EPISODES", 1, "Episodes");
        f15581o = enumC4170n02;
        EnumC4170n0[] enumC4170n0Arr = {enumC4170n0, enumC4170n02, new EnumC4170n0("RELATED", 2, "Related")};
        f15582p = enumC4170n0Arr;
        f15583q = AbstractC12295c.m19540q(enumC4170n0Arr);
    }

    public EnumC4170n0(String str, int i8, String str2) {
        this.f15584m = str2;
    }

    public static EnumC4170n0 valueOf(String str) {
        return (EnumC4170n0) Enum.valueOf(EnumC4170n0.class, str);
    }

    public static EnumC4170n0[] values() {
        return (EnumC4170n0[]) f15582p.clone();
    }
}
