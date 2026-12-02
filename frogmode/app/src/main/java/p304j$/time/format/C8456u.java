package p304j$.time.format;

import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.LocalDateTime;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.ZonedDateTime;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.time.zone.C8498b;
import p304j$.time.zone.C8502f;
import p304j$.time.zone.C8505i;
import p304j$.util.Objects;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.u */
/* loaded from: classes2.dex */
public final class C8456u extends C8455t {

    /* renamed from: i */
    public static final ConcurrentHashMap f36249i = new ConcurrentHashMap();

    /* renamed from: e */
    public final TextStyle f36250e;

    /* renamed from: f */
    public final boolean f36251f;

    /* renamed from: g */
    public final HashMap f36252g;

    /* renamed from: h */
    public final HashMap f36253h;

    public C8456u(TextStyle textStyle, boolean z8) {
        super(AbstractC8491p.f36336e, "ZoneText(" + textStyle + ")");
        this.f36252g = new HashMap();
        this.f36253h = new HashMap();
        Objects.m14410a(textStyle, "textStyle");
        this.f36250e = textStyle;
        this.f36251f = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0100  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // p304j$.time.format.C8455t, p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        ?? r02;
        TextStyle textStyle;
        TextStyle textStyle2;
        String[] strArr;
        ZoneId zoneId = (ZoneId) c8461z.m14338b(AbstractC8491p.f36332a);
        if (zoneId == null) {
            return false;
        }
        String mo14181n = zoneId.mo14181n();
        if (!(zoneId instanceof ZoneOffset)) {
            String str = null;
            Map map = null;
            if (!this.f36251f) {
                EnumC8476a enumC8476a = EnumC8476a.INSTANT_SECONDS;
                TemporalAccessor temporalAccessor = c8461z.f36272a;
                if (temporalAccessor.mo14078g(enumC8476a)) {
                    r02 = zoneId.mo14179T().m14394g(Instant.m14084T(temporalAccessor));
                } else {
                    EnumC8476a enumC8476a2 = EnumC8476a.EPOCH_DAY;
                    if (temporalAccessor.mo14078g(enumC8476a2)) {
                        EnumC8476a enumC8476a3 = EnumC8476a.NANO_OF_DAY;
                        if (temporalAccessor.mo14078g(enumC8476a3)) {
                            LocalDateTime mo14121z = LocalDate.m14097c0(temporalAccessor.mo14082x(enumC8476a2)).mo14121z(LocalTime.m14142X(temporalAccessor.mo14082x(enumC8476a3)));
                            Object m14392e = zoneId.mo14179T().m14392e(mo14121z);
                            if ((m14392e instanceof C8498b ? (C8498b) m14392e : null) == null) {
                                C8502f mo14179T = zoneId.mo14179T();
                                ZonedDateTime mo14138p = mo14121z.mo14138p(zoneId);
                                mo14138p.getClass();
                                r02 = mo14179T.m14394g(Instant.m14085U(mo14138p.toEpochSecond(), mo14138p.mo14198b().f36074d));
                            }
                        }
                    }
                }
                Locale locale = c8461z.f36273b.f36176b;
                textStyle = TextStyle.NARROW;
                textStyle2 = this.f36250e;
                if (textStyle2 != textStyle) {
                    ConcurrentHashMap concurrentHashMap = f36249i;
                    SoftReference softReference = (SoftReference) concurrentHashMap.get(mo14181n);
                    if (softReference == null || (map = (Map) softReference.get()) == null || (strArr = (String[]) map.get(locale)) == null) {
                        TimeZone timeZone = TimeZone.getTimeZone(mo14181n);
                        String[] strArr2 = {mo14181n, timeZone.getDisplayName(false, 1, locale), timeZone.getDisplayName(false, 0, locale), timeZone.getDisplayName(true, 1, locale), timeZone.getDisplayName(true, 0, locale), mo14181n, mo14181n};
                        if (map == null) {
                            map = new ConcurrentHashMap();
                        }
                        map.put(locale, strArr2);
                        concurrentHashMap.put(mo14181n, new SoftReference(map));
                        strArr = strArr2;
                    }
                    if (r02 == 0) {
                        str = strArr[textStyle2.f36200a + 1];
                    } else if (r02 == 1) {
                        str = strArr[textStyle2.f36200a + 3];
                    } else {
                        str = strArr[textStyle2.f36200a + 5];
                    }
                }
                if (str != null) {
                    mo14181n = str;
                }
            }
            r02 = 2;
            Locale locale2 = c8461z.f36273b.f36176b;
            textStyle = TextStyle.NARROW;
            textStyle2 = this.f36250e;
            if (textStyle2 != textStyle) {
            }
            if (str != null) {
            }
        }
        sb.append(mo14181n);
        return true;
    }

    @Override // p304j$.time.format.C8455t
    /* renamed from: a */
    public final C8449n mo14310a(C8458w c8458w) {
        C8449n c8449n;
        if (this.f36250e == TextStyle.NARROW) {
            return super.mo14310a(c8458w);
        }
        Locale locale = c8458w.f36263a.f36176b;
        boolean z8 = c8458w.f36264b;
        Set set = C8505i.f36385d;
        int size = set.size();
        HashMap hashMap = z8 ? this.f36252g : this.f36253h;
        Map.Entry entry = (Map.Entry) hashMap.get(locale);
        if (entry != null && ((Integer) entry.getKey()).intValue() == size && (c8449n = (C8449n) ((SoftReference) entry.getValue()).get()) != null) {
            return c8449n;
        }
        C8449n c8449n2 = c8458w.f36264b ? new C8449n("", null, null) : new C8448m("", null, null);
        String[][] zoneStrings = DateFormatSymbols.getInstance(locale).getZoneStrings();
        int length = zoneStrings.length;
        char c6 = 0;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                hashMap.put(locale, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(c8449n2)));
                return c8449n2;
            }
            String[] strArr = zoneStrings[i8];
            String str = strArr[c6];
            if (set.contains(str)) {
                c8449n2.m14306a(str, str);
                HashMap hashMap2 = AbstractC8435H.f36195d;
                String str2 = (String) hashMap2.get(str);
                HashMap hashMap3 = AbstractC8435H.f36198g;
                if (str2 == null && hashMap3.containsKey(str)) {
                    str = (String) hashMap3.get(str);
                    str2 = (String) hashMap2.get(str);
                }
                if (str2 != null) {
                    Map map = (Map) AbstractC8435H.f36197f.get(str2);
                    str = (map == null || !map.containsKey(locale.getCountry())) ? (String) AbstractC8435H.f36196e.get(str2) : (String) map.get(locale.getCountry());
                }
                if (hashMap3.containsKey(str)) {
                    str = (String) hashMap3.get(str);
                }
                for (int i9 = this.f36250e != TextStyle.FULL ? 2 : 1; i9 < strArr.length; i9 += 2) {
                    c8449n2.m14306a(strArr[i9], str);
                }
            }
            i8++;
            c6 = 0;
        }
    }
}
