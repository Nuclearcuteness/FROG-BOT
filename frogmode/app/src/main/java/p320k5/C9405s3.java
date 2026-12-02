package p320k5;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p050F6.C1146o;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7034a;
import p266e7.C7047n;
import p329l5.AbstractC9761T2;
import p333m0.AbstractC10102f;
import p414v7.C11563G;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;

/* renamed from: k5.s3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9405s3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f39728m;

    public /* synthetic */ C9405s3(int i8) {
        this.f39728m = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Set set = null;
        switch (this.f39728m) {
            case 0:
                C12470D c12470d = AbstractC10102f.f43270b;
                if (c12470d == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a = c12470d.m19709a();
                m19709a.f52525k = null;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                m19709a.m19706b(7L, timeUnit);
                m19709a.m19708d(10L, timeUnit);
                m19709a.m19705a(15L, timeUnit);
                return new C12470D(m19709a);
            case 1:
                InputStream resourceAsStream = C9352m4.class.getResourceAsStream("/iptv-english-feeds.txt");
                if (resourceAsStream != null) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, AbstractC7034a.f28352a), 8192);
                    try {
                        set = AbstractC6904o.m12201D0(AbstractC6904o.m12203p0(new C1146o(1, bufferedReader)));
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC3488b.m6408s(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                return set == null ? C1120B.f3914m : set;
            case 2:
                String[] iSOCountries = Locale.getISOCountries();
                AbstractC5444k.m9027g(iSOCountries, "getISOCountries(...)");
                int m2224c0 = AbstractC1125G.m2224c0(iSOCountries.length);
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                for (String str : iSOCountries) {
                    linkedHashMap.put(str, new Locale.Builder().setRegion(str).build().getDisplayCountry(Locale.ENGLISH));
                }
                return linkedHashMap;
            case 3:
                C12470D c12470d2 = AbstractC10102f.f43270b;
                if (c12470d2 == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a2 = c12470d2.m19709a();
                m19709a2.f52525k = null;
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                m19709a2.m19706b(5L, timeUnit2);
                m19709a2.m19705a(10L, timeUnit2);
                return new C12470D(m19709a2);
            case 4:
                C9215Y5 c9215y5 = C9215Y5.f38841a;
                C12469C m19709a3 = C9215Y5.m15370g().m19709a();
                m19709a3.m19705a(14L, TimeUnit.SECONDS);
                return new C12470D(m19709a3);
            case 5:
                return new C11588d(C9145Q6.INSTANCE, 0);
            case 6:
                return new C7047n("(?:m(?:" + AbstractC1147p.m2306R0(EnumC9062H4.f37936A, "|", null, null, 0, null, new C9124O3(18), 30) + ")-i-?[0-9]+-e-?[0-9]+(?:-t[0-9]+)?|m" + EnumC9062H4.f37943x.f37946m + "-i-?[0-9]+-e-?[0-9]+-full)");
            case 7:
                C11589d0 c11589d0 = C11589d0.f49223a;
                return new C11563G(c11589d0, c11589d0);
            case 8:
                C12470D c12470d3 = AbstractC10102f.f43270b;
                if (c12470d3 == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a4 = c12470d3.m19709a();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                m19709a4.m19706b(2L, timeUnit3);
                m19709a4.m19705a(3L, timeUnit3);
                m19709a4.f52522h = false;
                return new C12470D(m19709a4);
            case 9:
                C12470D c12470d4 = AbstractC10102f.f43270b;
                if (c12470d4 == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a5 = c12470d4.m19709a();
                m19709a5.m19705a(6L, TimeUnit.SECONDS);
                m19709a5.f52522h = false;
                return new C12470D(m19709a5);
            case 10:
                return AbstractC5157r.m8562Q(0);
            case 11:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                throw new IllegalStateException("no palette");
            case AbstractC12295c.f51960e /* 15 */:
                throw new IllegalStateException("no mode");
            case 16:
                throw new IllegalStateException("no app state");
            case 17:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            case 18:
                List list = AbstractC9761T2.f41287a;
                return c0900b;
            case 19:
                return AbstractC5157r.m8564S(EnumC9062H4.f37937r, C5112U.f20651r);
            case 20:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            case 21:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            case 22:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            case 23:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case 24:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case 25:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case 26:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case 27:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case 28:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            default:
                return AbstractC5157r.m8564S(EnumC9176U2.f38596n, C5112U.f20651r);
        }
    }
}
