package p219Z4;

import android.content.Context;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.util.Base64;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import java.security.SecureRandom;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p057G4.AbstractC1258P;
import p057G4.C1247E;
import p057G4.C1248F;
import p057G4.C1263V;
import p057G4.C1285n;
import p057G4.InterfaceC1255M;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7703r;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p445z3.C12387i;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.EnumC12436d;

/* renamed from: Z4.y */
/* loaded from: classes3.dex */
public final class C5841y extends AbstractC6201Y {

    /* renamed from: b */
    public final C9528m0 f23035b;

    /* renamed from: c */
    public final C9497U f23036c;

    /* renamed from: d */
    public C1248F f23037d;

    /* renamed from: e */
    public C7636F0 f23038e;

    /* renamed from: f */
    public C7703r f23039f;

    /* renamed from: g */
    public C7703r f23040g;

    /* renamed from: h */
    public String f23041h;

    /* renamed from: i */
    public String f23042i;

    /* renamed from: j */
    public final C9528m0 f23043j;

    /* renamed from: k */
    public final C9497U f23044k;

    /* renamed from: l */
    public C7636F0 f23045l;

    public C5841y() {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C5827k.f23006a);
        this.f23035b = m15748b;
        this.f23036c = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(C1157z.f3959m);
        this.f23043j = m15748b2;
        this.f23044k = new C9497U(m15748b2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9620e(C5841y c5841y, String str, String str2, AbstractC3097c abstractC3097c) {
        C5834r c5834r;
        int i8;
        String m19686k;
        String m19685j;
        c5841y.getClass();
        try {
            if (abstractC3097c instanceof C5834r) {
                c5834r = (C5834r) abstractC3097c;
                int i9 = c5834r.f23016r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c5834r.f23016r = i9 - Integer.MIN_VALUE;
                    Object obj = c5834r.f23014p;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c5834r.f23016r;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (AbstractC5444k.m9023c(str, "anilist")) {
                            C12438e c12438e = C12438e.f52436a;
                            byte[] bArr = new byte[24];
                            new SecureRandom().nextBytes(bArr);
                            m19686k = Base64.encodeToString(bArr, 11);
                            AbstractC5444k.m9027g(m19686k, "let(...)");
                        } else {
                            C12447k c12447k = C12447k.f52458a;
                            m19686k = C12447k.m19686k(24);
                        }
                        if (AbstractC5444k.m9023c(str, "anilist")) {
                            C12438e c12438e2 = C12438e.f52436a;
                            m19685j = Uri.parse("https://anilist.co/api/v2/oauth/authorize").buildUpon().appendQueryParameter("client_id", "45552").appendQueryParameter("response_type", "token").appendQueryParameter("state", m19686k).build().toString();
                            AbstractC5444k.m9027g(m19685j, "toString(...)");
                        } else {
                            C12447k c12447k2 = C12447k.f52458a;
                            if (str2 == null) {
                                throw new C1263V("The TV supplied no PKCE challenge");
                            }
                            m19685j = C12447k.m19685j(m19686k, str2);
                        }
                        c5841y.f23041h = m19686k;
                        c5841y.f23042i = str;
                        C7703r m13220a = AbstractC7635F.m13220a();
                        c5841y.f23040g = m13220a;
                        C5826j c5826j = new C5826j(m19685j, str);
                        C9528m0 c9528m0 = c5841y.f23035b;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c5826j);
                        c5834r.f23016r = 1;
                        obj = m13220a.m13329C(c5834r);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    return (InterfaceC1255M) obj;
                }
            }
            if (i8 != 0) {
            }
            return (InterfaceC1255M) obj;
        } finally {
            c5841y.f23040g = null;
            c5841y.f23041h = null;
            c5841y.f23042i = null;
        }
        c5834r = new C5834r(c5841y, abstractC3097c);
        Object obj2 = c5834r.f23014p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c5834r.f23016r;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9621f(C5841y c5841y, InterfaceC2717d interfaceC2717d) {
        C5835s c5835s;
        int i8;
        c5841y.getClass();
        if (interfaceC2717d instanceof C5835s) {
            c5835s = (C5835s) interfaceC2717d;
            int i9 = c5835s.f23019r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c5835s.f23019r = i9 - Integer.MIN_VALUE;
                Object obj = c5835s.f23017p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c5835s.f23019r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C7703r m13220a = AbstractC7635F.m13220a();
                    c5841y.f23039f = m13220a;
                    C5836t c5836t = new C5836t(m13220a, null);
                    c5835s.f23019r = 1;
                    obj = AbstractC7635F.m13218J(120000L, c5836t, c5835s);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool == null ? bool.booleanValue() : false;
                c5841y.f23039f = null;
                return Boolean.valueOf(booleanValue);
            }
        }
        c5835s = new C5835s(c5841y, interfaceC2717d);
        Object obj2 = c5835s.f23017p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c5835s.f23019r;
        if (i8 != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        if (bool2 == null) {
        }
        c5841y.f23039f = null;
        return Boolean.valueOf(booleanValue);
    }

    /* renamed from: g */
    public static final String m9622g(C5841y c5841y, String str) {
        c5841y.getClass();
        if (AbstractC5444k.m9023c(str, "anilist")) {
            C12387i c12387i = EnumC12436d.f52427n;
            return "AniList";
        }
        if (!AbstractC5444k.m9023c(str, "mal")) {
            return str;
        }
        C12387i c12387i2 = EnumC12436d.f52427n;
        return "MyAnimeList";
    }

    @Override // androidx.lifecycle.AbstractC6201Y
    /* renamed from: d */
    public final void mo359d() {
        C7636F0 c7636f0 = this.f23038e;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        m9625j();
    }

    /* renamed from: h */
    public final void m9623h(C1285n c1285n, String str) {
        AbstractC5444k.m9028h(c1285n, "tv");
        AbstractC5444k.m9028h(str, "service");
        C7636F0 c7636f0 = this.f23038e;
        if (c7636f0 == null || !c7636f0.mo13202b()) {
            C5829m c5829m = new C5829m(c1285n.f4404a);
            C9528m0 c9528m0 = this.f23035b;
            c9528m0.getClass();
            c9528m0.m15773k(null, c5829m);
            this.f23038e = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C5838v(this, c1285n, str, null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m9624i(Context context) {
        C0913l c0913l;
        Object m7903z;
        WifiManager.MulticastLock createMulticastLock;
        AbstractC5444k.m9028h(context, "context");
        if (this.f23037d != null) {
            return;
        }
        C1248F c1248f = new C1248F(context, AbstractC6195S.m10581j(this));
        this.f23037d = c1248f;
        if (c1248f.f4322g == null) {
            for (C0911j c0911j : AbstractC4802a.m7953x()) {
                String str = (String) c0911j.f3268m;
                String str2 = (String) c0911j.f3269n;
                C9528m0 c9528m0 = AbstractC1258P.f4355a;
                AbstractC1258P.m2672a("This phone is " + str2 + " (" + str + ")");
            }
            if (AbstractC4802a.m7953x().isEmpty()) {
                AbstractC1258P.m2672a("WARNING this phone has no site-local IPv4 — is Wi-Fi on?");
            }
            try {
                WifiManager wifiManager = c1248f.f4318c;
                if (wifiManager == null || (createMulticastLock = wifiManager.createMulticastLock("anilili-pairing")) == 0) {
                    c0913l = null;
                } else {
                    createMulticastLock.setReferenceCounted(false);
                    createMulticastLock.acquire();
                    c0913l = createMulticastLock;
                }
            } catch (Throwable th) {
                c0913l = AbstractC4759u.m7903z(th);
            }
            boolean z8 = c0913l instanceof C0913l;
            Object obj = c0913l;
            if (z8) {
                obj = null;
            }
            WifiManager.MulticastLock multicastLock = (WifiManager.MulticastLock) obj;
            c1248f.f4323h = multicastLock;
            C9528m0 c9528m02 = AbstractC1258P.f4355a;
            AbstractC1258P.m2672a((multicastLock == null || !multicastLock.isHeld()) ? "Multicast lock NOT held — discovery may fail on some Wi-Fi chipsets" : "Multicast lock held");
            C1247E c1247e = new C1247E(c1248f);
            c1248f.f4322g = c1247e;
            try {
                c1248f.f4317b.discoverServices("_anilili._tcp.", 1, c1247e);
                m7903z = C0900B.f3255a;
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                c1248f.f4322g = null;
                C9528m0 c9528m03 = AbstractC1258P.f4355a;
                AbstractC1258P.m2672a("mDNS discoverServices threw: ".concat(m1988a.getClass().getSimpleName()));
                C3057n0.f11008a.m5419t("Pairing discovery could not start", m1988a);
            }
        }
        this.f23045l = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C5839w(c1248f, this, null), 3);
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C5840x(this, null), 3);
    }

    /* renamed from: j */
    public final void m9625j() {
        C7636F0 c7636f0 = this.f23045l;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f23045l = null;
        C1248F c1248f = this.f23037d;
        if (c1248f != null) {
            c1248f.m2660b();
        }
        this.f23037d = null;
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = this.f23043j;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
    }
}
