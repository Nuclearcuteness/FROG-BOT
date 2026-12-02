package p100L4;

import p002A1.C0027a;
import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.s */
/* loaded from: classes.dex */
public final class EnumC2935s {

    /* renamed from: p */
    public static final C0027a f10601p;

    /* renamed from: q */
    public static final EnumC2935s f10602q;

    /* renamed from: r */
    public static final /* synthetic */ EnumC2935s[] f10603r;

    /* renamed from: s */
    public static final /* synthetic */ C3208b f10604s;

    /* renamed from: m */
    public final String f10605m;

    /* renamed from: n */
    public final String f10606n;

    /* renamed from: o */
    public final Integer f10607o;

    static {
        EnumC2935s enumC2935s = new EnumC2935s(0, null, "BEST", "best", "Best available");
        f10602q = enumC2935s;
        EnumC2935s[] enumC2935sArr = {enumC2935s, new EnumC2935s(1, 1080, "P1080", "1080", "1080p"), new EnumC2935s(2, 720, "P720", "720", "720p"), new EnumC2935s(3, 480, "P480", "480", "480p"), new EnumC2935s(4, 360, "P360", "360", "360p")};
        f10603r = enumC2935sArr;
        f10604s = AbstractC12295c.m19540q(enumC2935sArr);
        f10601p = new C0027a(24);
    }

    public EnumC2935s(int i8, Integer num, String str, String str2, String str3) {
        this.f10605m = str2;
        this.f10606n = str3;
        this.f10607o = num;
    }

    /* renamed from: a */
    public static C3208b m5224a() {
        return f10604s;
    }

    public static EnumC2935s valueOf(String str) {
        return (EnumC2935s) Enum.valueOf(EnumC2935s.class, str);
    }

    public static EnumC2935s[] values() {
        return (EnumC2935s[]) f10603r.clone();
    }
}
