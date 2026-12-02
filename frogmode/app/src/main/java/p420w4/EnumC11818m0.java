package p420w4;

import p100L4.EnumC2950x;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: w4.m0 */
/* loaded from: classes.dex */
public final class EnumC11818m0 {

    /* renamed from: q */
    public static final EnumC11818m0 f50056q;

    /* renamed from: r */
    public static final EnumC11818m0 f50057r;

    /* renamed from: s */
    public static final EnumC11818m0 f50058s;

    /* renamed from: t */
    public static final EnumC11818m0 f50059t;

    /* renamed from: u */
    public static final EnumC11818m0 f50060u;

    /* renamed from: v */
    public static final /* synthetic */ EnumC11818m0[] f50061v;

    /* renamed from: w */
    public static final /* synthetic */ C3208b f50062w;

    /* renamed from: m */
    public final String f50063m;

    /* renamed from: n */
    public final String f50064n;

    /* renamed from: o */
    public final String f50065o;

    /* renamed from: p */
    public final C11428g f50066p;

    static {
        EnumC11818m0 enumC11818m0 = new EnumC11818m0("HOME", 0, "home", "Home", "Inicio", AbstractC3488b.m6365F());
        f50056q = enumC11818m0;
        EnumC11818m0 enumC11818m02 = new EnumC11818m0("SEARCH", 1, "search", "Search", "Buscar", AbstractC3489c.m6448a0());
        f50057r = enumC11818m02;
        EnumC11818m0 enumC11818m03 = new EnumC11818m0("SCHEDULE", 2, "schedule", "Schedule", "Calendario", AbstractC12295c.m19542s());
        C11428g c11428g = AbstractC5779a.f22896f;
        if (c11428g == null) {
            C11427f c11427f = new C11427f("Filled.CollectionsBookmark", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i8 = AbstractC11418H.f48460a;
            long j8 = C10548x.f44714b;
            C10525d0 c10525d0 = new C10525d0(j8);
            C5144k0 c5144k0 = new C5144k0(3);
            c5144k0.m8413q(4.0f, 6.0f);
            c5144k0.m8409m(2.0f);
            c5144k0.m8421y(14.0f);
            c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            c5144k0.m8410n(14.0f);
            c5144k0.m8421y(-2.0f);
            c5144k0.m8409m(4.0f);
            c5144k0.m8420x(6.0f);
            c5144k0.m8405i();
            C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
            C10525d0 c10525d02 = new C10525d0(j8);
            C5144k0 c5144k02 = new C5144k0(3);
            c5144k02.m8413q(20.0f, 2.0f);
            c5144k02.m8411o(8.0f, 2.0f);
            c5144k02.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            c5144k02.m8421y(12.0f);
            c5144k02.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            c5144k02.m8410n(12.0f);
            c5144k02.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            c5144k02.m8411o(22.0f, 4.0f);
            c5144k02.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            c5144k02.m8405i();
            c5144k02.m8413q(20.0f, 12.0f);
            c5144k02.m8412p(-2.5f, -1.5f);
            c5144k02.m8411o(15.0f, 12.0f);
            c5144k02.m8411o(15.0f, 4.0f);
            c5144k02.m8410n(5.0f);
            c5144k02.m8421y(8.0f);
            c5144k02.m8405i();
            C11427f.m18650a(c11427f, c5144k02.f20693a, 0, c10525d02);
            c11428g = c11427f.m18651b();
            AbstractC5779a.f22896f = c11428g;
        }
        EnumC11818m0 enumC11818m04 = new EnumC11818m0("MORE", 3, "more", "My List", "Mi lista", c11428g);
        f50058s = enumC11818m04;
        EnumC11818m0 enumC11818m05 = new EnumC11818m0("DOWNLOADS", 4, "downloads", "Downloads", "Descargas", AbstractC3487a.m6310O());
        f50059t = enumC11818m05;
        EnumC11818m0 enumC11818m06 = new EnumC11818m0("SETTINGS", 5, "settings", "Settings", "Ajustes", AbstractC3487a.m6313R());
        f50060u = enumC11818m06;
        EnumC11818m0[] enumC11818m0Arr = {enumC11818m0, enumC11818m02, enumC11818m03, enumC11818m04, enumC11818m05, enumC11818m06};
        f50061v = enumC11818m0Arr;
        f50062w = AbstractC12295c.m19540q(enumC11818m0Arr);
    }

    public EnumC11818m0(String str, int i8, String str2, String str3, String str4, C11428g c11428g) {
        this.f50063m = str2;
        this.f50064n = str3;
        this.f50065o = str4;
        this.f50066p = c11428g;
    }

    public static EnumC11818m0 valueOf(String str) {
        return (EnumC11818m0) Enum.valueOf(EnumC11818m0.class, str);
    }

    public static EnumC11818m0[] values() {
        return (EnumC11818m0[]) f50061v.clone();
    }

    /* renamed from: a */
    public final String m19025a(EnumC2950x enumC2950x) {
        AbstractC5444k.m9028h(enumC2950x, "language");
        return EnumC2950x.m5230b(enumC2950x) ? this.f50065o : this.f50064n;
    }
}
