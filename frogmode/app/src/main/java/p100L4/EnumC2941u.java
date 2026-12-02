package p100L4;

import p101L5.C2967i;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.u */
/* loaded from: classes3.dex */
public final class EnumC2941u {

    /* renamed from: n */
    public static final C2967i f10622n;

    /* renamed from: o */
    public static final EnumC2941u f10623o;

    /* renamed from: p */
    public static final EnumC2941u f10624p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2941u[] f10625q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f10626r;

    /* renamed from: m */
    public final String f10627m;

    static {
        EnumC2941u enumC2941u = new EnumC2941u("OLDEST_FIRST", 0, "oldest");
        f10623o = enumC2941u;
        EnumC2941u enumC2941u2 = new EnumC2941u("NEWEST_FIRST", 1, "newest");
        f10624p = enumC2941u2;
        EnumC2941u[] enumC2941uArr = {enumC2941u, enumC2941u2};
        f10625q = enumC2941uArr;
        f10626r = AbstractC12295c.m19540q(enumC2941uArr);
        f10622n = new C2967i(22);
    }

    public EnumC2941u(String str, int i8, String str2) {
        this.f10627m = str2;
    }

    public static EnumC2941u valueOf(String str) {
        return (EnumC2941u) Enum.valueOf(EnumC2941u.class, str);
    }

    public static EnumC2941u[] values() {
        return (EnumC2941u[]) f10625q.clone();
    }

    /* renamed from: a */
    public final EnumC2941u m5225a() {
        EnumC2941u enumC2941u = f10623o;
        return this == enumC2941u ? f10624p : enumC2941u;
    }
}
