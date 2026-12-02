package p304j$.time.format;

import java.util.ArrayList;
import p304j$.time.ZoneId;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.util.Objects;

/* renamed from: j$.time.format.w */
/* loaded from: classes2.dex */
public final class C8458w {

    /* renamed from: a */
    public final DateTimeFormatter f36263a;

    /* renamed from: b */
    public boolean f36264b = true;

    /* renamed from: c */
    public boolean f36265c = true;

    /* renamed from: d */
    public final ArrayList f36266d;

    /* renamed from: e */
    public ArrayList f36267e;

    public C8458w(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f36266d = arrayList;
        this.f36267e = null;
        this.f36263a = dateTimeFormatter;
        arrayList.add(new C8432E());
    }

    /* renamed from: d */
    public final InterfaceC8409k m14332d() {
        InterfaceC8409k interfaceC8409k = m14331c().f36183c;
        if (interfaceC8409k != null) {
            return interfaceC8409k;
        }
        C8416r c8416r = this.f36263a.f36179e;
        return c8416r == null ? C8416r.f36142c : c8416r;
    }

    /* renamed from: a */
    public final boolean m14330a(char c6, char c8) {
        if (this.f36264b) {
            return c6 == c8;
        }
        return m14329b(c6, c8);
    }

    /* renamed from: h */
    public final boolean m14336h(CharSequence charSequence, int i8, CharSequence charSequence2, int i9, int i10) {
        if (i8 + i10 <= charSequence.length() && i9 + i10 <= charSequence2.length()) {
            if (this.f36264b) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (charSequence.charAt(i8 + i11) == charSequence2.charAt(i9 + i11)) {
                    }
                }
                return true;
            }
            for (int i12 = 0; i12 < i10; i12++) {
                char charAt = charSequence.charAt(i8 + i12);
                char charAt2 = charSequence2.charAt(i9 + i12);
                if (charAt == charAt2 || Character.toUpperCase(charAt) == Character.toUpperCase(charAt2) || Character.toLowerCase(charAt) == Character.toLowerCase(charAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m14329b(char c6, char c8) {
        return c6 == c8 || Character.toUpperCase(c6) == Character.toUpperCase(c8) || Character.toLowerCase(c6) == Character.toLowerCase(c8);
    }

    /* renamed from: c */
    public final C8432E m14331c() {
        return (C8432E) this.f36266d.get(r0.size() - 1);
    }

    /* renamed from: e */
    public final Long m14333e(EnumC8476a enumC8476a) {
        return (Long) m14331c().f36181a.get(enumC8476a);
    }

    /* renamed from: g */
    public final int m14335g(InterfaceC8490o interfaceC8490o, long j8, int i8, int i9) {
        Objects.m14410a(interfaceC8490o, "field");
        Long l8 = (Long) m14331c().f36181a.put(interfaceC8490o, Long.valueOf(j8));
        return (l8 == null || l8.longValue() == j8) ? i9 : ~i8;
    }

    /* renamed from: f */
    public final void m14334f(ZoneId zoneId) {
        Objects.m14410a(zoneId, "zone");
        m14331c().f36182b = zoneId;
    }

    public final String toString() {
        return m14331c().toString();
    }
}
