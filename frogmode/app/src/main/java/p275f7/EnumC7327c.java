package p275f7;

import java.util.concurrent.TimeUnit;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: f7.c */
/* loaded from: classes3.dex */
public final class EnumC7327c {

    /* renamed from: n */
    public static final EnumC7327c f30094n;

    /* renamed from: o */
    public static final EnumC7327c f30095o;

    /* renamed from: p */
    public static final EnumC7327c f30096p;

    /* renamed from: q */
    public static final EnumC7327c f30097q;

    /* renamed from: r */
    public static final EnumC7327c f30098r;

    /* renamed from: s */
    public static final EnumC7327c f30099s;

    /* renamed from: t */
    public static final /* synthetic */ EnumC7327c[] f30100t;

    /* renamed from: m */
    public final TimeUnit f30101m;

    static {
        EnumC7327c enumC7327c = new EnumC7327c("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f30094n = enumC7327c;
        EnumC7327c enumC7327c2 = new EnumC7327c("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        EnumC7327c enumC7327c3 = new EnumC7327c("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f30095o = enumC7327c3;
        EnumC7327c enumC7327c4 = new EnumC7327c("SECONDS", 3, TimeUnit.SECONDS);
        f30096p = enumC7327c4;
        EnumC7327c enumC7327c5 = new EnumC7327c("MINUTES", 4, TimeUnit.MINUTES);
        f30097q = enumC7327c5;
        EnumC7327c enumC7327c6 = new EnumC7327c("HOURS", 5, TimeUnit.HOURS);
        f30098r = enumC7327c6;
        EnumC7327c enumC7327c7 = new EnumC7327c("DAYS", 6, TimeUnit.DAYS);
        f30099s = enumC7327c7;
        EnumC7327c[] enumC7327cArr = {enumC7327c, enumC7327c2, enumC7327c3, enumC7327c4, enumC7327c5, enumC7327c6, enumC7327c7};
        f30100t = enumC7327cArr;
        AbstractC12295c.m19540q(enumC7327cArr);
    }

    public EnumC7327c(String str, int i8, TimeUnit timeUnit) {
        this.f30101m = timeUnit;
    }

    public static EnumC7327c valueOf(String str) {
        return (EnumC7327c) Enum.valueOf(EnumC7327c.class, str);
    }

    public static EnumC7327c[] values() {
        return (EnumC7327c[]) f30100t.clone();
    }
}
