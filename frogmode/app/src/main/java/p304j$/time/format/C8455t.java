package p304j$.time.format;

import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Set;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.zone.C8505i;

/* renamed from: j$.time.format.t */
/* loaded from: classes2.dex */
public class C8455t implements InterfaceC8440e {

    /* renamed from: c */
    public static volatile AbstractMap.SimpleImmutableEntry f36245c;

    /* renamed from: d */
    public static volatile AbstractMap.SimpleImmutableEntry f36246d;

    /* renamed from: a */
    public final C8426e f36247a;

    /* renamed from: b */
    public final String f36248b;

    /* renamed from: a */
    public C8449n mo14310a(C8458w c8458w) {
        Set<String> set = C8505i.f36385d;
        int size = set.size();
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = c8458w.f36264b ? f36245c : f36246d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                try {
                    simpleImmutableEntry = c8458w.f36264b ? f36245c : f36246d;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        Integer valueOf = Integer.valueOf(size);
                        C8449n c8449n = c8458w.f36264b ? new C8449n("", null, null) : new C8448m("", null, null);
                        for (String str : set) {
                            c8449n.m14306a(str, str);
                        }
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(valueOf, c8449n);
                        if (c8458w.f36264b) {
                            f36245c = simpleImmutableEntry;
                        } else {
                            f36246d = simpleImmutableEntry;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (C8449n) simpleImmutableEntry.getValue();
    }

    public C8455t(C8426e c8426e, String str) {
        this.f36247a = c8426e;
        this.f36248b = str;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        ZoneId zoneId = (ZoneId) c8461z.m14338b(this.f36247a);
        if (zoneId == null) {
            return false;
        }
        sb.append(zoneId.mo14181n());
        return true;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        int i9;
        int length = charSequence.length();
        if (i8 > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i8 == length) {
            return ~i8;
        }
        char charAt = charSequence.charAt(i8);
        if (charAt == '+' || charAt == '-') {
            return m14309b(c8458w, charSequence, i8, i8, C8446k.f36218e);
        }
        int i10 = i8 + 2;
        if (length >= i10) {
            char charAt2 = charSequence.charAt(i8 + 1);
            if (c8458w.m14330a(charAt, 'U') && c8458w.m14330a(charAt2, 'T')) {
                int i11 = i8 + 3;
                if (length >= i11 && c8458w.m14330a(charSequence.charAt(i10), 'C')) {
                    return m14309b(c8458w, charSequence, i8, i11, C8446k.f36219f);
                }
                return m14309b(c8458w, charSequence, i8, i10, C8446k.f36219f);
            }
            if (c8458w.m14330a(charAt, 'G') && length >= (i9 = i8 + 3) && c8458w.m14330a(charAt2, 'M') && c8458w.m14330a(charSequence.charAt(i10), 'T')) {
                int i12 = i8 + 4;
                if (length >= i12 && c8458w.m14330a(charSequence.charAt(i9), '0')) {
                    c8458w.m14334f(ZoneId.m14178of("GMT0"));
                    return i12;
                }
                return m14309b(c8458w, charSequence, i8, i9, C8446k.f36219f);
            }
        }
        C8449n mo14310a = mo14310a(c8458w);
        ParsePosition parsePosition = new ParsePosition(i8);
        String m14307c = mo14310a.m14307c(charSequence, parsePosition);
        if (m14307c == null) {
            if (!c8458w.m14330a(charAt, 'Z')) {
                return ~i8;
            }
            c8458w.m14334f(ZoneOffset.UTC);
            return i8 + 1;
        }
        c8458w.m14334f(ZoneId.m14178of(m14307c));
        return parsePosition.getIndex();
    }

    /* renamed from: b */
    public static int m14309b(C8458w c8458w, CharSequence charSequence, int i8, int i9, C8446k c8446k) {
        String upperCase = charSequence.subSequence(i8, i9).toString().toUpperCase();
        if (i9 >= charSequence.length()) {
            c8458w.m14334f(ZoneId.m14178of(upperCase));
            return i9;
        }
        if (charSequence.charAt(i9) != '0' && !c8458w.m14330a(charSequence.charAt(i9), 'Z')) {
            C8458w c8458w2 = new C8458w(c8458w.f36263a);
            c8458w2.f36264b = c8458w.f36264b;
            c8458w2.f36265c = c8458w.f36265c;
            int mo14289q = c8446k.mo14289q(c8458w2, charSequence, i9);
            try {
                if (mo14289q < 0) {
                    if (c8446k == C8446k.f36218e) {
                        return ~i8;
                    }
                    c8458w.m14334f(ZoneId.m14178of(upperCase));
                    return i9;
                }
                c8458w.m14334f(ZoneId.m14176V(upperCase, ZoneOffset.m14185b0((int) c8458w2.m14333e(EnumC8476a.OFFSET_SECONDS).longValue())));
                return mo14289q;
            } catch (C8388b unused) {
                return ~i8;
            }
        }
        c8458w.m14334f(ZoneId.m14178of(upperCase));
        return i9;
    }

    public final String toString() {
        return this.f36248b;
    }
}
