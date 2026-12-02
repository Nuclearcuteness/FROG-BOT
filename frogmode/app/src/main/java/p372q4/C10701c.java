package p372q4;

import android.graphics.Bitmap;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import p041E6.InterfaceC0908g;
import p051F7.AbstractC1161d;
import p068H7.C1497g;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p412v4.AbstractC11539e;
import p412v4.AbstractC11547m;
import p449z7.C12472F;
import p449z7.C12487h;
import p449z7.C12503x;
import p449z7.C12505z;

/* renamed from: q4.c */
/* loaded from: classes.dex */
public final class C10701c {

    /* renamed from: a */
    public final C1497g f45588a;

    /* renamed from: b */
    public final C10700b f45589b;

    /* renamed from: c */
    public final Date f45590c;

    /* renamed from: d */
    public final String f45591d;

    /* renamed from: e */
    public final Date f45592e;

    /* renamed from: f */
    public final String f45593f;

    /* renamed from: g */
    public final Date f45594g;

    /* renamed from: h */
    public final long f45595h;

    /* renamed from: i */
    public final long f45596i;

    /* renamed from: j */
    public final String f45597j;

    /* renamed from: k */
    public final int f45598k;

    public C10701c(C1497g c1497g, C10700b c10700b) {
        int i8;
        this.f45588a = c1497g;
        this.f45589b = c10700b;
        this.f45598k = -1;
        if (c10700b != null) {
            this.f45595h = c10700b.f45584c;
            this.f45596i = c10700b.f45585d;
            C12503x c12503x = c10700b.f45587f;
            int size = c12503x.size();
            for (int i9 = 0; i9 < size; i9++) {
                String m19769h = c12503x.m19769h(i9);
                if (AbstractC7056w.m12384B0(m19769h, "Date", true)) {
                    String m19768a = c12503x.m19768a("Date");
                    this.f45590c = m19768a != null ? AbstractC1161d.m2369a(m19768a) : null;
                    this.f45591d = c12503x.m19772l(i9);
                } else if (AbstractC7056w.m12384B0(m19769h, "Expires", true)) {
                    String m19768a2 = c12503x.m19768a("Expires");
                    this.f45594g = m19768a2 != null ? AbstractC1161d.m2369a(m19768a2) : null;
                } else if (AbstractC7056w.m12384B0(m19769h, "Last-Modified", true)) {
                    String m19768a3 = c12503x.m19768a("Last-Modified");
                    this.f45592e = m19768a3 != null ? AbstractC1161d.m2369a(m19768a3) : null;
                    this.f45593f = c12503x.m19772l(i9);
                } else if (AbstractC7056w.m12384B0(m19769h, "ETag", true)) {
                    this.f45597j = c12503x.m19772l(i9);
                } else if (AbstractC7056w.m12384B0(m19769h, "Age", true)) {
                    String m19772l = c12503x.m19772l(i9);
                    Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                    Long m12395M0 = AbstractC7056w.m12395M0(m19772l);
                    if (m12395M0 != null) {
                        long longValue = m12395M0.longValue();
                        i8 = longValue > 2147483647L ? Integer.MAX_VALUE : longValue < 0 ? 0 : (int) longValue;
                    } else {
                        i8 = -1;
                    }
                    this.f45598k = i8;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ce, code lost:
    
        if (r4 > 0) goto L52;
     */
    /* JADX WARN: Type inference failed for: r5v1, types: [E6.g, java.lang.Object] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C10702d m17188a() {
        C10700b c10700b;
        long j8;
        C12505z c12505z;
        InterfaceC0908g interfaceC0908g;
        long j9;
        long j10;
        long j11;
        int i8;
        C1497g c1497g = this.f45588a;
        C10700b c10700b2 = this.f45589b;
        if (c10700b2 == null) {
            return new C10702d(c1497g, null);
        }
        C12505z c12505z2 = (C12505z) c1497g.f5254b;
        if (c12505z2.f52741j && !c10700b2.f45586e) {
            return new C10702d(c1497g, null);
        }
        ?? r52 = c10700b2.f45582a;
        C12487h c12487h = (C12487h) r52.getValue();
        if (c1497g.m3220f().f52658b || ((C12487h) r52.getValue()).f52658b || AbstractC5444k.m9023c(c10700b2.f45587f.m19768a("Vary"), "*")) {
            return new C10702d(c1497g, null);
        }
        C12487h m3220f = c1497g.m3220f();
        if (!m3220f.f52657a) {
            C12503x c12503x = (C12503x) c1497g.f5255c;
            String str = "If-Modified-Since";
            if (c12503x.m19768a("If-Modified-Since") == null && c12503x.m19768a("If-None-Match") == null) {
                long j12 = this.f45596i;
                Date date = this.f45590c;
                if (date != null) {
                    c10700b = c10700b2;
                    j8 = Math.max(0L, j12 - date.getTime());
                } else {
                    c10700b = c10700b2;
                    j8 = 0;
                }
                int i9 = this.f45598k;
                if (i9 != -1) {
                    c12505z = c12505z2;
                    interfaceC0908g = r52;
                    j8 = Math.max(j8, TimeUnit.SECONDS.toMillis(i9));
                } else {
                    c12505z = c12505z2;
                    interfaceC0908g = r52;
                }
                long j13 = this.f45595h;
                long m18822a = j8 + (j12 - j13) + (AbstractC11547m.m18822a() - j12);
                int i10 = ((C12487h) interfaceC0908g.getValue()).f52659c;
                Date date2 = this.f45592e;
                if (i10 != -1) {
                    j9 = TimeUnit.SECONDS.toMillis(i10);
                } else {
                    Date date3 = this.f45594g;
                    if (date3 != null) {
                        if (date != null) {
                            j12 = date.getTime();
                        }
                        j9 = date3.getTime() - j12;
                    } else {
                        if (date2 != null && c12505z.m19792g() == null) {
                            if (date != null) {
                                j13 = date.getTime();
                            }
                            long time = j13 - date2.getTime();
                            if (time > 0) {
                                j9 = time / 10;
                            }
                        }
                        j9 = 0;
                    }
                }
                int i11 = m3220f.f52659c;
                if (i11 != -1) {
                    j9 = Math.min(j9, TimeUnit.SECONDS.toMillis(i11));
                }
                int i12 = m3220f.f52665i;
                if (i12 != -1) {
                    j10 = m18822a;
                    j11 = TimeUnit.SECONDS.toMillis(i12);
                } else {
                    j10 = m18822a;
                    j11 = 0;
                }
                long millis = (c12487h.f52663g || (i8 = m3220f.f52664h) == -1) ? 0L : TimeUnit.SECONDS.toMillis(i8);
                if (!c12487h.f52657a && j10 + j11 < j9 + millis) {
                    return new C10702d(null, c10700b);
                }
                C10700b c10700b3 = c10700b;
                String str2 = this.f45597j;
                if (str2 != null) {
                    str = "If-None-Match";
                } else if (date2 != null) {
                    str2 = this.f45593f;
                    AbstractC5444k.m9025e(str2);
                } else {
                    if (date == null) {
                        return new C10702d(c1497g, null);
                    }
                    str2 = this.f45591d;
                    AbstractC5444k.m9025e(str2);
                }
                C12472F m3225k = c1497g.m3225k();
                m3225k.m19711a(str, str2);
                return new C10702d(m3225k.m19712b(), c10700b3);
            }
        }
        return new C10702d(c1497g, null);
    }
}
