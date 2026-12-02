package p100L4;

import java.util.Locale;
import p002A1.C0027a;
import p119N6.C3208b;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: L4.x */
/* loaded from: classes.dex */
public final class EnumC2950x {

    /* renamed from: n */
    public static final C0027a f10659n;

    /* renamed from: o */
    public static final EnumC2950x f10660o;

    /* renamed from: p */
    public static final EnumC2950x f10661p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC2950x[] f10662q;

    /* renamed from: r */
    public static final /* synthetic */ C3208b f10663r;

    /* renamed from: m */
    public final String f10664m;

    static {
        EnumC2950x enumC2950x = new EnumC2950x("SYSTEM", 0, "system");
        f10660o = enumC2950x;
        EnumC2950x enumC2950x2 = new EnumC2950x("ENGLISH", 1, "en");
        EnumC2950x enumC2950x3 = new EnumC2950x("SPANISH", 2, "es");
        f10661p = enumC2950x3;
        EnumC2950x[] enumC2950xArr = {enumC2950x, enumC2950x2, enumC2950x3};
        f10662q = enumC2950xArr;
        f10663r = AbstractC12295c.m19540q(enumC2950xArr);
        f10659n = new C0027a(27);
    }

    public EnumC2950x(String str, int i8, String str2) {
        this.f10664m = str2;
    }

    /* renamed from: a */
    public static C3208b m5229a() {
        return f10663r;
    }

    /* renamed from: b */
    public static boolean m5230b(EnumC2950x enumC2950x) {
        String language = Locale.getDefault().getLanguage();
        enumC2950x.getClass();
        AbstractC5444k.m9028h(language, "systemLanguage");
        if (enumC2950x != f10661p) {
            return enumC2950x == f10660o && language.equalsIgnoreCase("es");
        }
        return true;
    }

    public static EnumC2950x valueOf(String str) {
        return (EnumC2950x) Enum.valueOf(EnumC2950x.class, str);
    }

    public static EnumC2950x[] values() {
        return (EnumC2950x[]) f10662q.clone();
    }
}
