package p159S4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: S4.S1 */
/* loaded from: classes3.dex */
public final class EnumC4110S1 {

    /* renamed from: n */
    public static final EnumC4110S1 f15155n;

    /* renamed from: o */
    public static final EnumC4110S1 f15156o;

    /* renamed from: p */
    public static final /* synthetic */ EnumC4110S1[] f15157p;

    /* renamed from: q */
    public static final /* synthetic */ C3208b f15158q;

    /* renamed from: m */
    public final String f15159m;

    static {
        EnumC4110S1 enumC4110S1 = new EnumC4110S1("EPISODES", 0, "Episodes");
        f15155n = enumC4110S1;
        EnumC4110S1 enumC4110S12 = new EnumC4110S1("RELATED", 1, "Related");
        f15156o = enumC4110S12;
        EnumC4110S1[] enumC4110S1Arr = {enumC4110S1, enumC4110S12};
        f15157p = enumC4110S1Arr;
        f15158q = AbstractC12295c.m19540q(enumC4110S1Arr);
    }

    public EnumC4110S1(String str, int i8, String str2) {
        this.f15159m = str2;
    }

    public static EnumC4110S1 valueOf(String str) {
        return (EnumC4110S1) Enum.valueOf(EnumC4110S1.class, str);
    }

    public static EnumC4110S1[] values() {
        return (EnumC4110S1[]) f15157p.clone();
    }
}
