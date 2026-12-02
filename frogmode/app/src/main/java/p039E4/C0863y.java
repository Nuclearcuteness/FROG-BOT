package p039E4;

import android.content.SharedPreferences;
import android.os.Build;
import com.anilili.data.model.HomeCollections;
import com.anilili.data.model.Media;
import com.anilili.data.model.Media$$serializer;
import com.anilili.data.model.MediaRecommendationConnection;
import com.anilili.data.model.MediaRelationConnection;
import com.anilili.data.model.Page;
import com.anilili.data.model.SchedulePage;
import com.anilili.data.model.StudioConnection;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlinx.serialization.KSerializer;
import org.chromium.net.UrlRequest;
import p015B6.C0367e;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0916o;
import p048F4.C1084a;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p078J.C1799C0;
import p091K4.AbstractC2554o8;
import p091K4.C2270Tb;
import p091K4.C2424f4;
import p091K4.C2438g4;
import p091K4.C2452h4;
import p091K4.C2466i4;
import p091K4.C2494k4;
import p091K4.C2614sc;
import p091K4.EnumC2302W4;
import p109M4.C3057n0;
import p109M4.ThreadFactoryC3040f;
import p141Q4.AbstractC3676Q;
import p141Q4.C3679c;
import p141Q4.EnumC3683g;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.C5115V0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p414v7.C11561E;
import p414v7.C11563G;
import p414v7.C11588d;
import p414v7.C11589d0;
import p414v7.C11616r;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;

/* renamed from: E4.y */
/* loaded from: classes.dex */
public final /* synthetic */ class C0863y implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f3058m;

    public /* synthetic */ C0863y(int i8) {
        this.f3058m = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c2 A[SYNTHETIC] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        KSerializer _childSerializers$_anonymous_;
        KSerializer _childSerializers$_anonymous_$0;
        KSerializer _childSerializers$_anonymous_$1;
        KSerializer _childSerializers$_anonymous_$2;
        KSerializer _childSerializers$_anonymous_$3;
        KSerializer _childSerializers$_anonymous_$4;
        KSerializer _childSerializers$_anonymous_2;
        KSerializer _childSerializers$_anonymous_$12;
        KSerializer _childSerializers$_anonymous_$22;
        KSerializer _childSerializers$_anonymous_3;
        KSerializer _childSerializers$_anonymous_4;
        KSerializer _childSerializers$_anonymous_5;
        KSerializer _childSerializers$_anonymous_6;
        KSerializer _childSerializers$_anonymous_7;
        C0911j c0911j;
        Object m7903z;
        Object[] objArr = 0;
        switch (this.f3058m) {
            case 0:
                return new C11588d(C11616r.f49266a, 1);
            case 1:
                return new C11563G(C11589d0.f49223a, C0859u.INSTANCE);
            case 2:
                _childSerializers$_anonymous_ = HomeCollections._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            case 3:
                _childSerializers$_anonymous_$0 = HomeCollections._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            case 4:
                _childSerializers$_anonymous_$1 = HomeCollections._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            case 5:
                _childSerializers$_anonymous_$2 = HomeCollections._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            case 6:
                _childSerializers$_anonymous_$3 = HomeCollections._childSerializers$_anonymous_$3();
                return _childSerializers$_anonymous_$3;
            case 7:
                _childSerializers$_anonymous_$4 = HomeCollections._childSerializers$_anonymous_$4();
                return _childSerializers$_anonymous_$4;
            case 8:
                _childSerializers$_anonymous_2 = Media._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_2;
            case 9:
                _childSerializers$_anonymous_$12 = Media._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$12;
            case 10:
                _childSerializers$_anonymous_$22 = Media._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$22;
            case 11:
                _childSerializers$_anonymous_3 = MediaRecommendationConnection._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_3;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                _childSerializers$_anonymous_4 = MediaRelationConnection._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_4;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                _childSerializers$_anonymous_5 = Page._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_5;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                _childSerializers$_anonymous_6 = SchedulePage._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_6;
            case AbstractC12295c.f51960e /* 15 */:
                _childSerializers$_anonymous_7 = StudioConnection._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_7;
            case 16:
                List<EnumC2302W4> m2345h0 = AbstractC1148q.m2345h0(EnumC2302W4.f8340v, EnumC2302W4.f8339u);
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
                for (EnumC2302W4 enumC2302W4 : m2345h0) {
                    C2466i4 c2466i4 = C2466i4.f8928b;
                    String str = enumC2302W4.f8346p;
                    AbstractC5444k.m9025e(str);
                    arrayList.add(C2466i4.m4680b(enumC2302W4, str, "doh-auto-".concat(enumC2302W4.f8343m)));
                }
                return arrayList;
            case 17:
                long currentTimeMillis = System.currentTimeMillis();
                SharedPreferences sharedPreferences = C2466i4.f8934h;
                Set<String> set = C1120B.f3914m;
                Set<String> stringSet = sharedPreferences != null ? sharedPreferences.getStringSet("engaged_networks", set) : null;
                if (stringSet != null) {
                    set = stringSet;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : set) {
                    AbstractC5444k.m9025e(str2);
                    List m12369r1 = AbstractC7049p.m12369r1(str2, new char[]{'@'}, 2, 2);
                    if (m12369r1.size() != 2) {
                        m12369r1 = null;
                    }
                    if (m12369r1 != null) {
                        String str3 = (String) m12369r1.get(0);
                        Long m12395M0 = AbstractC7056w.m12395M0((String) m12369r1.get(1));
                        if (m12395M0 != null) {
                            if (currentTimeMillis - m12395M0.longValue() >= 2592000000L) {
                                m12395M0 = null;
                            }
                            if (m12395M0 != null) {
                                c0911j = new C0911j(str3, Long.valueOf(m12395M0.longValue()));
                                if (c0911j == null) {
                                    arrayList2.add(c0911j);
                                }
                            }
                        }
                    }
                    c0911j = null;
                    if (c0911j == null) {
                    }
                }
                Map m2232k0 = AbstractC1125G.m2232k0(arrayList2);
                C2452h4 c2452h4 = new C2452h4();
                C0367e c0367e = new C0367e();
                C2466i4 c2466i42 = C2466i4.f8928b;
                return new C2494k4(c2452h4, new C1084a(14), c0367e, new C1799C0(), new C2424f4(objArr == true ? 1 : 0), m2232k0);
            case 18:
                return new C11588d(C11589d0.f49223a, 0);
            case 19:
                return new C11588d(C11589d0.f49223a, 0);
            case 20:
                return new C11588d(C11561E.f49173a, 0);
            case 21:
                return new C11588d(Media$$serializer.INSTANCE, 0);
            case 22:
                if (Build.VERSION.SDK_INT >= 25) {
                    return null;
                }
                C0916o c0916o = AbstractC2554o8.f9208a;
                try {
                    KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                    keyStore.load(null, null);
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory.init((KeyStore) null);
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    AbstractC5444k.m9027g(trustManagers, "getTrustManagers(...)");
                    ArrayList arrayList3 = new ArrayList();
                    for (TrustManager trustManager : trustManagers) {
                        if (trustManager instanceof X509TrustManager) {
                            arrayList3.add(trustManager);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        X509Certificate[] acceptedIssuers = ((X509TrustManager) obj).getAcceptedIssuers();
                        AbstractC5444k.m9027g(acceptedIssuers, "getAcceptedIssuers(...)");
                        AbstractC1154w.m2361v0(arrayList4, AbstractC1145n.m2259S(acceptedIssuers));
                    }
                    int size2 = arrayList4.size();
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = arrayList4.get(i10);
                        i10++;
                        int i11 = i9 + 1;
                        if (i9 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        keyStore.setCertificateEntry("system-" + i9, (X509Certificate) obj2);
                        i9 = i11;
                    }
                    keyStore.setCertificateEntry("isrg-root-x1", AbstractC2554o8.m4782a());
                    TrustManagerFactory trustManagerFactory2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory2.init(keyStore);
                    TrustManager[] trustManagers2 = trustManagerFactory2.getTrustManagers();
                    AbstractC5444k.m9027g(trustManagers2, "getTrustManagers(...)");
                    ArrayList arrayList5 = new ArrayList();
                    for (TrustManager trustManager2 : trustManagers2) {
                        if (trustManager2 instanceof X509TrustManager) {
                            arrayList5.add(trustManager2);
                        }
                    }
                    m7903z = (X509TrustManager) AbstractC1147p.m2301M0(arrayList5);
                    C3057n0.f11008a.m5415e("LegacyTrustAnchors merged ISRG Root X1 sdk=" + Build.VERSION.SDK_INT + " systemAnchors=" + arrayList4.size() + " installed=" + (m7903z != null));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("LegacyTrustAnchors could not merge ISRG Root X1", m1988a);
                }
                return (X509TrustManager) (m7903z instanceof C0913l ? null : m7903z);
            case 23:
                C0916o c0916o2 = AbstractC2554o8.f9208a;
                C12469C m4783b = AbstractC2554o8.m4783b(new C12469C());
                m4783b.m19707c(C2466i4.f8928b);
                m4783b.f52517c.add(C2438g4.f8837a);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                m4783b.m19706b(3L, timeUnit);
                m4783b.m19708d(3L, timeUnit);
                m4783b.m19705a(3L, timeUnit);
                return new C12470D(m4783b);
            case 24:
                return new C11588d(C2270Tb.INSTANCE, 0);
            case 25:
                return new C11588d(C2614sc.INSTANCE, 0);
            case 26:
                C11589d0 c11589d0 = C11589d0.f49223a;
                return new C11563G(c11589d0, c11589d0);
            case 27:
                return Executors.newFixedThreadPool(4, new ThreadFactoryC3040f(1));
            case 28:
                return new C3679c(EnumC3683g.f13380m, 360, false, null, 1.0f, null);
            default:
                C5115V0 c5115v0 = AbstractC3676Q.f13356a;
                return Float.valueOf(1.0f);
        }
    }
}
