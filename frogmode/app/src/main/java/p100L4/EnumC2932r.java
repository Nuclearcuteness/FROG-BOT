package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.r */
/* loaded from: classes.dex */
public final class EnumC2932r {

    /* renamed from: o */
    public static final C0027a f10590o;

    /* renamed from: p */
    public static final EnumC2932r f10591p;

    /* renamed from: q */
    public static final EnumC2932r f10592q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2932r[] f10593r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10594s;

    /* renamed from: m */
    public final String f10595m;

    /* renamed from: n */
    public final String f10596n;

    static {
        EnumC2932r enumC2932r = new EnumC2932r(0, "APP_ONLY", "app", "Frog Anime library");
        f10591p = enumC2932r;
        EnumC2932r enumC2932r2 = new EnumC2932r(1, "DEVICE_ONLY", "device", "Device Downloads");
        f10592q = enumC2932r2;
        EnumC2932r[] enumC2932rArr = {enumC2932r, enumC2932r2, new EnumC2932r(2, "BOTH", "both", "Both")};
        f10593r = enumC2932rArr;
        f10594s = AbstractC12295c.m19540q(enumC2932rArr);
        f10590o = new C0027a(23);
    }

    public EnumC2932r(int i8, String str, String str2, String str3) {
        this.f10595m = str2;
        this.f10596n = str3;
    }

    /* renamed from: a */
    public static C3208b m5221a() {
        return f10594s;
    }

    public static EnumC2932r valueOf(String str) {
        return (EnumC2932r) Enum.valueOf(EnumC2932r.class, str);
    }

    public static EnumC2932r[] values() {
        return (EnumC2932r[]) f10593r.clone();
    }

    /* renamed from: b */
    public final boolean m5222b() {
        return this != f10592q;
    }

    /* renamed from: c */
    public final boolean m5223c() {
        return this != f10591p;
    }
}
