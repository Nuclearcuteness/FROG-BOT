package p304j$.time;

import java.util.Locale;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.C8416r;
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
public final class Month implements TemporalAccessor, InterfaceC8487l {
    public static final Month APRIL;
    public static final Month AUGUST;
    public static final Month DECEMBER;
    public static final Month FEBRUARY;
    public static final Month JANUARY;
    public static final Month JULY;
    public static final Month JUNE;
    public static final Month MARCH;
    public static final Month MAY;
    public static final Month NOVEMBER;
    public static final Month OCTOBER;
    public static final Month SEPTEMBER;

    /* renamed from: a */
    public static final Month[] f36075a;

    /* renamed from: b */
    public static final /* synthetic */ Month[] f36076b;

    public static Month valueOf(String str) {
        return (Month) Enum.valueOf(Month.class, str);
    }

    public static Month[] values() {
        return (Month[]) f36076b.clone();
    }

    static {
        Month month = new Month("JANUARY", 0);
        JANUARY = month;
        Month month2 = new Month("FEBRUARY", 1);
        FEBRUARY = month2;
        Month month3 = new Month("MARCH", 2);
        MARCH = month3;
        Month month4 = new Month("APRIL", 3);
        APRIL = month4;
        Month month5 = new Month("MAY", 4);
        MAY = month5;
        Month month6 = new Month("JUNE", 5);
        JUNE = month6;
        Month month7 = new Month("JULY", 6);
        JULY = month7;
        Month month8 = new Month("AUGUST", 7);
        AUGUST = month8;
        Month month9 = new Month("SEPTEMBER", 8);
        SEPTEMBER = month9;
        Month month10 = new Month("OCTOBER", 9);
        OCTOBER = month10;
        Month month11 = new Month("NOVEMBER", 10);
        NOVEMBER = month11;
        Month month12 = new Month("DECEMBER", 11);
        DECEMBER = month12;
        f36076b = new Month[]{month, month2, month3, month4, month5, month6, month7, month8, month9, month10, month11, month12};
        f36075a = values();
    }

    /* renamed from: V */
    public static Month m14156V(int i8) {
        if (i8 < 1 || i8 > 12) {
            throw new C8388b("Invalid value for MonthOfYear: " + i8);
        }
        return f36075a[i8 - 1];
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        C8457v c8457v = new C8457v();
        c8457v.m14320j(EnumC8476a.MONTH_OF_YEAR, textStyle);
        return c8457v.m14328r(locale, EnumC8433F.SMART, null).format(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.MONTH_OF_YEAR : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.MONTH_OF_YEAR) {
            return interfaceC8490o.mo14351o();
        }
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.MONTH_OF_YEAR) {
            return getValue();
        }
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.MONTH_OF_YEAR) {
            return getValue();
        }
        if (interfaceC8490o instanceof EnumC8476a) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return interfaceC8490o.mo14352q(this);
    }

    /* renamed from: T */
    public final int m14158T(boolean z8) {
        int i8 = AbstractC8465j.f36280a[ordinal()];
        return i8 != 1 ? (i8 == 2 || i8 == 3 || i8 == 4 || i8 == 5) ? 30 : 31 : z8 ? 29 : 28;
    }

    /* renamed from: U */
    public final int m14159U() {
        int i8 = AbstractC8465j.f36280a[ordinal()];
        if (i8 != 1) {
            return (i8 == 2 || i8 == 3 || i8 == 4 || i8 == 5) ? 30 : 31;
        }
        return 29;
    }

    /* renamed from: S */
    public final int m14157S(boolean z8) {
        switch (AbstractC8465j.f36280a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z8 ? 1 : 0) + 91;
            case 3:
                return (z8 ? 1 : 0) + 152;
            case 4:
                return (z8 ? 1 : 0) + 244;
            case 5:
                return (z8 ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z8 ? 1 : 0) + 60;
            case 8:
                return (z8 ? 1 : 0) + 121;
            case 9:
                return (z8 ? 1 : 0) + 182;
            case 10:
                return (z8 ? 1 : 0) + 213;
            case 11:
                return (z8 ? 1 : 0) + 274;
            default:
                return (z8 ? 1 : 0) + 335;
        }
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36333b) {
            return C8416r.f36142c;
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.MONTHS;
        }
        return AbstractC8491p.m14363c(this, c8426e);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        if (!AbstractC8385a.m14027M(temporal).equals(C8416r.f36142c)) {
            throw new C8388b("Adjustment only supported on ISO date-time");
        }
        return temporal.mo14089d(getValue(), EnumC8476a.MONTH_OF_YEAR);
    }
}
