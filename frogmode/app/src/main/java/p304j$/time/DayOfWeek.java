package p304j$.time;

import java.util.Locale;
import p304j$.time.format.C8457v;
import p304j$.time.format.EnumC8433F;
import p304j$.time.format.TextStyle;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DayOfWeek implements TemporalAccessor, InterfaceC8487l {
    public static final DayOfWeek FRIDAY;
    public static final DayOfWeek MONDAY;
    public static final DayOfWeek SATURDAY;
    public static final DayOfWeek SUNDAY;
    public static final DayOfWeek THURSDAY;
    public static final DayOfWeek TUESDAY;
    public static final DayOfWeek WEDNESDAY;

    /* renamed from: a */
    public static final DayOfWeek[] f36053a;

    /* renamed from: b */
    public static final /* synthetic */ DayOfWeek[] f36054b;

    public static DayOfWeek valueOf(String str) {
        return (DayOfWeek) Enum.valueOf(DayOfWeek.class, str);
    }

    public static DayOfWeek[] values() {
        return (DayOfWeek[]) f36054b.clone();
    }

    static {
        DayOfWeek dayOfWeek = new DayOfWeek("MONDAY", 0);
        MONDAY = dayOfWeek;
        DayOfWeek dayOfWeek2 = new DayOfWeek("TUESDAY", 1);
        TUESDAY = dayOfWeek2;
        DayOfWeek dayOfWeek3 = new DayOfWeek("WEDNESDAY", 2);
        WEDNESDAY = dayOfWeek3;
        DayOfWeek dayOfWeek4 = new DayOfWeek("THURSDAY", 3);
        THURSDAY = dayOfWeek4;
        DayOfWeek dayOfWeek5 = new DayOfWeek("FRIDAY", 4);
        FRIDAY = dayOfWeek5;
        DayOfWeek dayOfWeek6 = new DayOfWeek("SATURDAY", 5);
        SATURDAY = dayOfWeek6;
        DayOfWeek dayOfWeek7 = new DayOfWeek("SUNDAY", 6);
        SUNDAY = dayOfWeek7;
        f36054b = new DayOfWeek[]{dayOfWeek, dayOfWeek2, dayOfWeek3, dayOfWeek4, dayOfWeek5, dayOfWeek6, dayOfWeek7};
        f36053a = values();
    }

    /* renamed from: S */
    public static DayOfWeek m14076S(int i8) {
        if (i8 < 1 || i8 > 7) {
            throw new C8388b("Invalid value for DayOfWeek: " + i8);
        }
        return f36053a[i8 - 1];
    }

    public int getValue() {
        return ordinal() + 1;
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        C8457v c8457v = new C8457v();
        c8457v.m14320j(EnumC8476a.DAY_OF_WEEK, textStyle);
        return c8457v.m14328r(locale, EnumC8433F.SMART, null).format(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.DAY_OF_WEEK : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.DAY_OF_WEEK) {
            return interfaceC8490o.mo14351o();
        }
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.DAY_OF_WEEK) {
            return getValue();
        }
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.DAY_OF_WEEK) {
            return getValue();
        }
        if (interfaceC8490o instanceof EnumC8476a) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return interfaceC8490o.mo14352q(this);
    }

    public DayOfWeek plus(long j8) {
        return f36053a[((((int) (j8 % 7)) + 7) + ordinal()) % 7];
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.DAYS;
        }
        return AbstractC8491p.m14363c(this, c8426e);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(getValue(), EnumC8476a.DAY_OF_WEEK);
    }
}
