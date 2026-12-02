package p304j$.time.format;

import java.util.Locale;
import p304j$.time.temporal.C8495t;
import p304j$.time.temporal.WeekFields;

/* renamed from: j$.time.format.s */
/* loaded from: classes2.dex */
public final class C8454s extends C8445j {

    /* renamed from: g */
    public final char f36243g;

    /* renamed from: h */
    public final int f36244h;

    @Override // p304j$.time.format.C8445j, p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        return m14308f(c8461z.f36273b.f36176b).mo14288o(c8461z, sb);
    }

    @Override // p304j$.time.format.C8445j, p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        return m14308f(c8458w.f36263a.f36176b).mo14289q(c8458w, charSequence, i8);
    }

    public C8454s(char c6, int i8, int i9, int i10, int i11) {
        super(null, i9, i10, EnumC8434G.NOT_NEGATIVE, i11);
        this.f36243g = c6;
        this.f36244h = i8;
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: d */
    public final C8445j mo14291d() {
        if (this.f36216e == -1) {
            return this;
        }
        return new C8454s(this.f36243g, this.f36244h, this.f36213b, this.f36214c, -1);
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: e */
    public final C8445j mo14292e(int i8) {
        int i9 = this.f36216e + i8;
        return new C8454s(this.f36243g, this.f36244h, this.f36213b, this.f36214c, i9);
    }

    /* renamed from: f */
    public final C8445j m14308f(Locale locale) {
        C8495t c8495t;
        WeekFields m14347of = WeekFields.m14347of(locale);
        char c6 = this.f36243g;
        if (c6 == 'W') {
            c8495t = m14347of.f36310d;
        } else {
            if (c6 == 'Y') {
                C8495t c8495t2 = m14347of.f36312f;
                int i8 = this.f36244h;
                if (i8 == 2) {
                    return new C8451p(c8495t2, 2, 2, C8451p.f36236h, this.f36216e);
                }
                return new C8445j(c8495t2, i8, 19, i8 < 4 ? EnumC8434G.NORMAL : EnumC8434G.EXCEEDS_PAD, this.f36216e);
            }
            if (c6 == 'c' || c6 == 'e') {
                c8495t = m14347of.f36309c;
            } else {
                if (c6 != 'w') {
                    throw new IllegalStateException("unreachable");
                }
                c8495t = m14347of.f36311e;
            }
        }
        return new C8445j(c8495t, this.f36213b, this.f36214c, EnumC8434G.NOT_NEGATIVE, this.f36216e);
    }

    @Override // p304j$.time.format.C8445j
    public final String toString() {
        StringBuilder sb = new StringBuilder(30);
        sb.append("Localized(");
        int i8 = this.f36244h;
        char c6 = this.f36243g;
        if (c6 != 'Y') {
            if (c6 == 'W') {
                sb.append("WeekOfMonth");
            } else if (c6 == 'c' || c6 == 'e') {
                sb.append("DayOfWeek");
            } else if (c6 == 'w') {
                sb.append("WeekOfWeekBasedYear");
            }
            sb.append(",");
            sb.append(i8);
        } else if (i8 == 1) {
            sb.append("WeekBasedYear");
        } else if (i8 == 2) {
            sb.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb.append("WeekBasedYear,");
            sb.append(i8);
            sb.append(",19,");
            sb.append(i8 < 4 ? EnumC8434G.NORMAL : EnumC8434G.EXCEEDS_PAD);
        }
        sb.append(")");
        return sb.toString();
    }
}
