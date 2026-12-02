package p239b5;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p109M4.C3057n0;
import p125O4.AbstractC3305N2;
import p125O4.C3285I2;
import p125O4.C3301M2;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5173z;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p282g5.AbstractC7501g;
import p282g5.AbstractC7510p;
import p282g5.C7511q;
import p291h5.AbstractC7598c;
import p293h7.AbstractC7635F;
import p300i5.AbstractC7808B3;
import p300i5.AbstractC7937O3;
import p300i5.AbstractC8008W3;
import p300i5.AbstractC8134j3;
import p300i5.AbstractC8154l3;
import p300i5.AbstractC8174n3;
import p300i5.C8013X;
import p300i5.EnumC8040a;
import p320k5.AbstractC9300h2;
import p320k5.C9119N7;
import p320k5.C9278f0;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;

/* renamed from: b5.P */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6365P implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f25725m;

    public /* synthetic */ C6365P(int i8) {
        this.f25725m = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        int i8 = 0;
        switch (this.f25725m) {
            case 0:
                C6349A0 c6349a0 = C6349A0.f25652a;
                C6349A0.m10962d(C6348A.f25651a);
                return c0900b;
            case 1:
                C6349A0 c6349a02 = C6349A0.f25652a;
                C6349A0.m10963e(false);
                return c0900b;
            case 2:
                return AbstractC5157r.m8564S(null, C5112U.f20651r);
            case 3:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            case 4:
                C5115V0 c5115v0 = AbstractC7501g.f30946a;
                return Float.valueOf(1.0f);
            case 5:
                C5115V0 c5115v02 = AbstractC7501g.f30946a;
                return null;
            case 6:
                return new C7511q(null, null, null, null, 63);
            case 7:
                C5115V0 c5115v03 = AbstractC7510p.f30974a;
                return Boolean.FALSE;
            case 8:
                AbstractC7598c.m13194a();
                return c0900b;
            case 9:
                AbstractC7598c.m13194a();
                return c0900b;
            case 10:
                return new C11588d(C8013X.INSTANCE, 0);
            case 11:
                float f8 = AbstractC8134j3.f34648a;
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return AbstractC8154l3.m13772a(500, 400);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5173z c5173z = AbstractC8174n3.f34871a;
                return Boolean.FALSE;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5115V0 c5115v04 = AbstractC7808B3.f31995a;
                return null;
            case AbstractC12295c.f51960e /* 15 */:
                float f9 = AbstractC7937O3.f33126a;
                return c0900b;
            case 16:
                C9528m0 c9528m0 = AbstractC3305N2.f11885d;
                Object value = c9528m0.getValue();
                C3285I2 c3285i2 = value instanceof C3285I2 ? (C3285I2) value : null;
                if (c3285i2 != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j8 = c3285i2.f11831b;
                    if (j8 >= elapsedRealtime) {
                        elapsedRealtime = j8;
                    }
                    long j9 = (15 * 60000) + elapsedRealtime;
                    C3057n0.f11008a.m5415e("SleepTimer extended minutes=15");
                    c9528m0.m15773k(null, new C3285I2(c3285i2.f11830a, j9));
                    AbstractC3305N2.m5864e();
                    AbstractC3305N2.f11884c = AbstractC7635F.m13243x(AbstractC3305N2.f11883b, null, null, new C3301M2(j9, null), 3);
                }
                return c0900b;
            case 17:
                C5173z c5173z2 = AbstractC8008W3.f33583a;
                return null;
            case 18:
                return AbstractC5157r.m8564S(EnumC8040a.f33825o, C5112U.f20651r);
            case 19:
                return AbstractC5157r.m8564S(null, C5112U.f20651r);
            case 20:
                C12470D c12470d = AbstractC10102f.f43270b;
                if (c12470d == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a = c12470d.m19709a();
                m19709a.f52525k = null;
                C5179E c5179e = C9278f0.f39114e;
                AbstractC5444k.m9028h(c5179e, "cookieJar");
                m19709a.f52524j = c5179e;
                m19709a.f52522h = true;
                m19709a.f52523i = true;
                return new C12470D(m19709a);
            case 21:
                return Long.valueOf(System.nanoTime() / 1000000);
            case 22:
                C12469C c12469c = new C12469C();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c12469c.m19706b(15L, timeUnit);
                c12469c.m19708d(45L, timeUnit);
                c12469c.m19705a(10L, TimeUnit.MINUTES);
                c12469c.f52522h = false;
                return new C12470D(c12469c);
            case 23:
                C12469C c12469c2 = new C12469C();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c12469c2.m19706b(4L, timeUnit2);
                c12469c2.m19708d(6L, timeUnit2);
                c12469c2.m19705a(12L, timeUnit2);
                c12469c2.f52522h = false;
                return new C12470D(c12469c2);
            case 24:
                C12469C c12469c3 = new C12469C();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c12469c3.m19706b(6L, timeUnit3);
                c12469c3.m19705a(12L, timeUnit3);
                return new C12470D(c12469c3);
            case 25:
                String[] iSOLanguages = Locale.getISOLanguages();
                AbstractC5444k.m9027g(iSOLanguages, "getISOLanguages(...)");
                ArrayList arrayList = new ArrayList(iSOLanguages.length);
                for (String str : iSOLanguages) {
                    arrayList.add(Locale.forLanguageTag(str));
                }
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    linkedHashMap.put(((Locale) obj).getISO3Language(), obj);
                }
                return linkedHashMap;
            case 26:
                C5115V0 c5115v05 = AbstractC9300h2.f39203a;
                return null;
            case 27:
                return new C11588d(C11589d0.f49223a, 0);
            case 28:
                return new C11588d(C9119N7.INSTANCE, 0);
            default:
                C12470D c12470d2 = AbstractC10102f.f43270b;
                if (c12470d2 == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a2 = c12470d2.m19709a();
                m19709a2.f52525k = null;
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                m19709a2.m19706b(3L, timeUnit4);
                m19709a2.m19708d(4L, timeUnit4);
                m19709a2.m19705a(5L, timeUnit4);
                return new C12470D(m19709a2);
        }
    }
}
