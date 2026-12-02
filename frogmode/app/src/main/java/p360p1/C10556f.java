package p360p1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import p008B.AbstractC0203L;

/* renamed from: p1.f */
/* loaded from: classes3.dex */
public final class C10556f implements InterfaceC10557g {

    /* renamed from: c */
    public static final Locale[] f44731c = new Locale[0];

    /* renamed from: a */
    public final Locale[] f44732a;

    /* renamed from: b */
    public final String f44733b;

    static {
        new Locale("en", "XA");
        new Locale("ar", "XB");
        String[] split = "en-Latn".split("-", -1);
        if (split.length > 2) {
            new Locale(split[0], split[1], split[2]);
        } else if (split.length > 1) {
            new Locale(split[0], split[1]);
        } else {
            if (split.length != 1) {
                throw new IllegalArgumentException("Can not parse language tag: [en-Latn]");
            }
            new Locale(split[0]);
        }
    }

    public C10556f(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f44732a = f44731c;
            this.f44733b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < localeArr.length; i8++) {
            Locale locale = localeArr[i8];
            if (locale == null) {
                throw new NullPointerException(AbstractC0203L.m513n("list[", i8, "] is null"));
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                sb.append(locale2.getLanguage());
                String country = locale2.getCountry();
                if (country != null && !country.isEmpty()) {
                    sb.append('-');
                    sb.append(locale2.getCountry());
                }
                if (i8 < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.f44732a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f44733b = sb.toString();
    }

    @Override // p360p1.InterfaceC10557g
    /* renamed from: a */
    public final String mo17074a() {
        return this.f44733b;
    }

    @Override // p360p1.InterfaceC10557g
    /* renamed from: b */
    public final Object mo17075b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10556f)) {
            return false;
        }
        Locale[] localeArr = ((C10556f) obj).f44732a;
        Locale[] localeArr2 = this.f44732a;
        if (localeArr2.length != localeArr.length) {
            return false;
        }
        for (int i8 = 0; i8 < localeArr2.length; i8++) {
            if (!localeArr2[i8].equals(localeArr[i8])) {
                return false;
            }
        }
        return true;
    }

    @Override // p360p1.InterfaceC10557g
    public final Locale get(int i8) {
        if (i8 < 0) {
            return null;
        }
        Locale[] localeArr = this.f44732a;
        if (i8 < localeArr.length) {
            return localeArr[i8];
        }
        return null;
    }

    public final int hashCode() {
        int i8 = 1;
        for (Locale locale : this.f44732a) {
            i8 = (i8 * 31) + locale.hashCode();
        }
        return i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i8 = 0;
        while (true) {
            Locale[] localeArr = this.f44732a;
            if (i8 >= localeArr.length) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(localeArr[i8]);
            if (i8 < localeArr.length - 1) {
                sb.append(',');
            }
            i8++;
        }
    }
}
