package p304j$.time.format;

import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.C */
/* loaded from: classes2.dex */
public class C8430C {

    /* renamed from: a */
    public static final ConcurrentHashMap f36167a = new ConcurrentHashMap(16, 0.75f, 2);

    /* renamed from: b */
    public static final C8428A f36168b = new C8428A();

    /* renamed from: c */
    public static final C8430C f36169c = new C8430C();

    /* renamed from: d */
    public String mo14274d(InterfaceC8490o interfaceC8490o, long j8, TextStyle textStyle, Locale locale) {
        Object m14271a = m14271a(interfaceC8490o, locale);
        if (m14271a instanceof C8429B) {
            return ((C8429B) m14271a).m14270a(j8, textStyle);
        }
        return null;
    }

    /* renamed from: c */
    public String mo14273c(InterfaceC8409k interfaceC8409k, InterfaceC8490o interfaceC8490o, long j8, TextStyle textStyle, Locale locale) {
        if (interfaceC8409k == C8416r.f36142c || !(interfaceC8490o instanceof EnumC8476a)) {
            return mo14274d(interfaceC8490o, j8, textStyle, locale);
        }
        return null;
    }

    /* renamed from: f */
    public Iterator mo14276f(InterfaceC8490o interfaceC8490o, TextStyle textStyle, Locale locale) {
        List list;
        Object m14271a = m14271a(interfaceC8490o, locale);
        if (!(m14271a instanceof C8429B) || (list = (List) ((C8429B) m14271a).f36166b.get(textStyle)) == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: e */
    public Iterator mo14275e(InterfaceC8409k interfaceC8409k, InterfaceC8490o interfaceC8490o, TextStyle textStyle, Locale locale) {
        if (interfaceC8409k == C8416r.f36142c || !(interfaceC8490o instanceof EnumC8476a)) {
            return mo14276f(interfaceC8490o, textStyle, locale);
        }
        return null;
    }

    /* renamed from: b */
    public static String m14272b(String str) {
        return str.substring(0, Character.charCount(str.codePointAt(0)));
    }

    /* renamed from: a */
    public static Object m14271a(InterfaceC8490o interfaceC8490o, Locale locale) {
        Object obj;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(interfaceC8490o, locale);
        ConcurrentHashMap concurrentHashMap = f36167a;
        V v5 = concurrentHashMap.get(simpleImmutableEntry);
        if (v5 != 0) {
            return v5;
        }
        HashMap hashMap = new HashMap();
        int i8 = 0;
        if (interfaceC8490o == EnumC8476a.ERA) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            String[] eras = dateFormatSymbols.getEras();
            while (i8 < eras.length) {
                if (!eras[i8].isEmpty()) {
                    long j8 = i8;
                    hashMap2.put(Long.valueOf(j8), eras[i8]);
                    hashMap3.put(Long.valueOf(j8), m14272b(eras[i8]));
                }
                i8++;
            }
            if (!hashMap2.isEmpty()) {
                hashMap.put(TextStyle.FULL, hashMap2);
                hashMap.put(TextStyle.SHORT, hashMap2);
                hashMap.put(TextStyle.NARROW, hashMap3);
            }
            obj = new C8429B(hashMap);
        } else if (interfaceC8490o == EnumC8476a.MONTH_OF_YEAR) {
            DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
            HashMap hashMap4 = new HashMap();
            HashMap hashMap5 = new HashMap();
            String[] months = dateFormatSymbols2.getMonths();
            for (int i9 = 0; i9 < months.length; i9++) {
                if (!months[i9].isEmpty()) {
                    long j9 = i9 + 1;
                    hashMap4.put(Long.valueOf(j9), months[i9]);
                    hashMap5.put(Long.valueOf(j9), m14272b(months[i9]));
                }
            }
            if (!hashMap4.isEmpty()) {
                hashMap.put(TextStyle.FULL, hashMap4);
                hashMap.put(TextStyle.NARROW, hashMap5);
            }
            HashMap hashMap6 = new HashMap();
            String[] shortMonths = dateFormatSymbols2.getShortMonths();
            while (i8 < shortMonths.length) {
                if (!shortMonths[i8].isEmpty()) {
                    hashMap6.put(Long.valueOf(i8 + 1), shortMonths[i8]);
                }
                i8++;
            }
            if (!hashMap6.isEmpty()) {
                hashMap.put(TextStyle.SHORT, hashMap6);
            }
            obj = new C8429B(hashMap);
        } else if (interfaceC8490o == EnumC8476a.DAY_OF_WEEK) {
            DateFormatSymbols dateFormatSymbols3 = DateFormatSymbols.getInstance(locale);
            HashMap hashMap7 = new HashMap();
            String[] weekdays = dateFormatSymbols3.getWeekdays();
            hashMap7.put(1L, weekdays[2]);
            hashMap7.put(2L, weekdays[3]);
            hashMap7.put(3L, weekdays[4]);
            hashMap7.put(4L, weekdays[5]);
            hashMap7.put(5L, weekdays[6]);
            hashMap7.put(6L, weekdays[7]);
            hashMap7.put(7L, weekdays[1]);
            hashMap.put(TextStyle.FULL, hashMap7);
            HashMap hashMap8 = new HashMap();
            hashMap8.put(1L, m14272b(weekdays[2]));
            hashMap8.put(2L, m14272b(weekdays[3]));
            hashMap8.put(3L, m14272b(weekdays[4]));
            hashMap8.put(4L, m14272b(weekdays[5]));
            hashMap8.put(5L, m14272b(weekdays[6]));
            hashMap8.put(6L, m14272b(weekdays[7]));
            hashMap8.put(7L, m14272b(weekdays[1]));
            hashMap.put(TextStyle.NARROW, hashMap8);
            HashMap hashMap9 = new HashMap();
            String[] shortWeekdays = dateFormatSymbols3.getShortWeekdays();
            hashMap9.put(1L, shortWeekdays[2]);
            hashMap9.put(2L, shortWeekdays[3]);
            hashMap9.put(3L, shortWeekdays[4]);
            hashMap9.put(4L, shortWeekdays[5]);
            hashMap9.put(5L, shortWeekdays[6]);
            hashMap9.put(6L, shortWeekdays[7]);
            hashMap9.put(7L, shortWeekdays[1]);
            hashMap.put(TextStyle.SHORT, hashMap9);
            obj = new C8429B(hashMap);
        } else if (interfaceC8490o == EnumC8476a.AMPM_OF_DAY) {
            DateFormatSymbols dateFormatSymbols4 = DateFormatSymbols.getInstance(locale);
            HashMap hashMap10 = new HashMap();
            HashMap hashMap11 = new HashMap();
            String[] amPmStrings = dateFormatSymbols4.getAmPmStrings();
            while (i8 < amPmStrings.length) {
                if (!amPmStrings[i8].isEmpty()) {
                    long j10 = i8;
                    hashMap10.put(Long.valueOf(j10), amPmStrings[i8]);
                    hashMap11.put(Long.valueOf(j10), m14272b(amPmStrings[i8]));
                }
                i8++;
            }
            if (!hashMap10.isEmpty()) {
                hashMap.put(TextStyle.FULL, hashMap10);
                hashMap.put(TextStyle.SHORT, hashMap10);
                hashMap.put(TextStyle.NARROW, hashMap11);
            }
            obj = new C8429B(hashMap);
        } else {
            obj = "";
        }
        concurrentHashMap.putIfAbsent(simpleImmutableEntry, obj);
        return concurrentHashMap.get(simpleImmutableEntry);
    }
}
