package p247c4;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.security.keystore.KeyGenParameterSpec;
import android.text.Editable;
import android.text.Selection;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.AbstractC6206b0;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.work.impl.WorkDatabase_Impl;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.SourceVariant;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.chromium.net.UrlRequest;
import p001A0.C0020b;
import p002A1.C0027a;
import p009B0.C0287d;
import p009B0.C0291h;
import p009B0.C0292i;
import p009B0.C0307x;
import p028D1.C0522B;
import p028D1.C0523C;
import p028D1.C0533e;
import p028D1.C0543o;
import p028D1.C0548t;
import p028D1.C0549u;
import p028D1.C0553y;
import p028D1.InterfaceC0546r;
import p036E1.C0716a;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0917p;
import p041E6.EnumC0909h;
import p042E7.C0937j;
import p044F0.InterfaceC1041r;
import p047F3.C1079r;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p058G5.C1300c;
import p062H0.C1351G;
import p068H7.C1493c;
import p068H7.C1497g;
import p070I0.C1633q;
import p070I0.C1660z;
import p085J7.AbstractC1957d;
import p091K4.AbstractC2017B9;
import p091K4.AbstractC2436g2;
import p091K4.AbstractC2499k9;
import p091K4.C2040D4;
import p091K4.C2093H1;
import p091K4.C2104Hc;
import p091K4.C2133K;
import p091K4.C2146Kc;
import p091K4.C2160Lc;
import p091K4.C2174Mc;
import p091K4.C2188Nc;
import p091K4.C2300W2;
import p091K4.C2422f2;
import p091K4.C2450h2;
import p091K4.C2465i3;
import p091K4.C2508l4;
import p091K4.C2522m4;
import p091K4.C2536n4;
import p091K4.C2550o4;
import p091K4.C2564p4;
import p091K4.C2578q4;
import p091K4.C2592r4;
import p091K4.C2620t4;
import p095L.C2770w;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p106M1.C2998c;
import p109M4.AbstractC3046i;
import p109M4.C3057n0;
import p109M4.C3073v0;
import p111M6.AbstractC3097c;
import p122O1.C3239d;
import p125O4.C3284I1;
import p129P.AbstractC3489c;
import p171U0.AbstractC4640a;
import p171U0.C4641b;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p180V0.C4856e;
import p180V0.C4876y;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5125b;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5438e;
import p198X0.C5607a;
import p198X0.C5608b;
import p198X0.InterfaceC5609c;
import p199X1.AbstractC5617G;
import p206Y.C5707d;
import p225a2.InterfaceC5898v;
import p236b2.C6319e;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p254d2.C6823b;
import p261e0.AbstractC6929b;
import p261e0.C6933f;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p268f0.C7070l;
import p268f0.InterfaceC7068j;
import p281g4.C7494k;
import p293h7.C7691l;
import p295i0.AbstractC7737p;
import p304j$.util.DesugarCollections;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p311j5.AbstractC8939a;
import p326l2.C9566b;
import p333m0.AbstractC10108l;
import p334m1.AbstractC10111c;
import p349o.AbstractC10303E;
import p352o2.C10338a;
import p359p0.InterfaceC10545u;
import p372q4.InterfaceC10703e;
import p377r0.C10740b;
import p379r2.AbstractC10763o;
import p384s.AbstractC10815F;
import p384s.AbstractC10832l;
import p384s.C10833m;
import p384s.C10840t;
import p384s.C10844x;
import p392t.AbstractC10901a;
import p395t2.AbstractC11002y;
import p395t2.C10992o;
import p395t2.C10993p;
import p395t2.C10994q;
import p395t2.C11000w;
import p395t2.InterfaceC10997t;
import p412v4.ComponentCallbacks2C11545k;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11868y;
import p423w7.C11869z;
import p437y4.AbstractC12248u1;
import p437y4.C12150L1;
import p437y4.C12153M1;
import p437y4.C12156N1;
import p437y4.EnumC12162P1;
import p442z0.AbstractC12295c;
import p444z2.C12359a;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: c4.A */
/* loaded from: classes.dex */
public final class C6491A implements InterfaceC5609c, InterfaceC5898v, InterfaceC7068j, InterfaceC10703e {

    /* renamed from: m */
    public final /* synthetic */ int f26213m;

    /* renamed from: n */
    public Object f26214n;

    /* renamed from: o */
    public Object f26215o;

    /* renamed from: p */
    public Object f26216p;

    public /* synthetic */ C6491A(Object obj, Object obj2, Object obj3, int i8) {
        this.f26213m = i8;
        this.f26214n = obj;
        this.f26215o = obj2;
        this.f26216p = obj3;
    }

    /* renamed from: E */
    public static SecretKey m11258E() {
        KeyGenParameterSpec.Builder blockModes;
        KeyGenParameterSpec.Builder encryptionPaddings;
        KeyGenParameterSpec.Builder keySize;
        KeyGenParameterSpec build;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey("miruro_anilist_token_key_v1", null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        AbstractC10763o.m17270h();
        blockModes = AbstractC10763o.m17266d().setBlockModes("GCM");
        encryptionPaddings = blockModes.setEncryptionPaddings("NoPadding");
        keySize = encryptionPaddings.setKeySize(256);
        build = keySize.build();
        keyGenerator.init(build);
        SecretKey generateKey = keyGenerator.generateKey();
        AbstractC5444k.m9027g(generateKey, "run(...)");
        return generateKey;
    }

    /* renamed from: H */
    public static String m11259H(double d8, int i8, SourceVariant sourceVariant, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return lowerCase + ":" + sourceVariant.getRoute() + ":" + i8 + ":" + d8;
    }

    /* renamed from: O */
    public static void m11260O(C6491A c6491a, C4876y c4876y, C0543o c0543o, Object obj) {
        c6491a.getClass();
        c0543o.getClass();
        C4856e c4856e = new C4856e(c4876y);
        synchronized (((C2792A) c6491a.f26216p)) {
            try {
                if (obj == null) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: P */
    public static long m11261P(C6491A c6491a, String str, int i8, double d8, EnumC12162P1 enumC12162P1, Exception exc, SourceVariant sourceVariant, String str2, String str3, int i9) {
        Exception exc2 = (i9 & 16) != 0 ? null : exc;
        String str4 = (i9 & 64) != 0 ? "" : str2;
        String str5 = (i9 & 128) != 0 ? null : str3;
        c6491a.getClass();
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        String message = exc2 != null ? exc2.getMessage() : null;
        String str6 = message != null ? message : "";
        if (str6.length() != 0) {
            str4 = str6;
        }
        boolean z8 = false;
        long j8 = 600000;
        if (!AbstractC12248u1.m19464d(str5, str4)) {
            if (!AbstractC1147p.m2294F0(AbstractC12248u1.f51754c, str5)) {
                EnumC7048o enumC7048o = EnumC7048o.f28389n;
                if (!AbstractC8939a.m14909c("\\bHTTP\\s+(?:403|404)\\b").m12322a(str4)) {
                    if (!AbstractC7049p.m12340O0(str4, "no native HLS server", false) && !AbstractC7049p.m12340O0(str4, "episode page is unavailable", false)) {
                        if (enumC12162P1 != EnumC12162P1.f51306p) {
                            j8 = 120000;
                            if (enumC12162P1 != EnumC12162P1.f51304n && enumC12162P1 != EnumC12162P1.f51305o) {
                                j8 = 60000;
                            }
                        }
                    }
                }
            }
            j8 = 300000;
        }
        long longValue = ((Number) ((InterfaceC5040a) c6491a.f26214n).mo15a()).longValue();
        ((ConcurrentHashMap) c6491a.f26215o).put(m11259H(d8, i8, sourceVariant, str), new C12156N1(longValue + j8, enumC12162P1));
        String lowerCase = str4.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        boolean m19464d = AbstractC12248u1.m19464d(str5, lowerCase);
        boolean z9 = (str5 != null && AbstractC12248u1.f51753b.m12325e(str5)) || AbstractC12248u1.f51752a.m12322a(lowerCase);
        if (enumC12162P1 != EnumC12162P1.f51306p || m19464d || z9) {
            if (enumC12162P1 != EnumC12162P1.f51304n && !z9) {
                List m2345h0 = AbstractC1148q.m2345h0("failed to connect", "unable to resolve host", "connection reset", "timed out", "timeout");
                if (!(m2345h0 instanceof Collection) || !m2345h0.isEmpty()) {
                    Iterator it = m2345h0.iterator();
                    while (it.hasNext()) {
                        if (AbstractC7049p.m12340O0(lowerCase, (CharSequence) it.next(), false)) {
                        }
                    }
                }
                if (!m19464d || z8) {
                    String lowerCase2 = str.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                    ConcurrentMap$EL.compute((ConcurrentHashMap) c6491a.f26216p, lowerCase2, new C3284I1(new C12150L1(longValue, m19464d), 3));
                    return j8;
                }
            }
            z8 = true;
            if (!m19464d) {
            }
            String lowerCase22 = str.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase22, "toLowerCase(...)");
            ConcurrentMap$EL.compute((ConcurrentHashMap) c6491a.f26216p, lowerCase22, new C3284I1(new C12150L1(longValue, m19464d), 3));
            return j8;
        }
        return j8;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|(1:(4:9|10|11|12)(2:60|61))(7:62|63|64|65|66|67|(1:69)(1:70))|13|14|15|(3:17|(1:19)(1:49)|(6:23|24|25|(1:27)|28|(5:30|31|(1:33)(1:41)|34|(1:39)(2:36|37))))(2:50|(1:52))|48))|77|6|(0)(0)|13|14|15|(0)(0)|48|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ec, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11262R(C6491A c6491a, C2550o4 c2550o4, byte[] bArr, C2564p4 c2564p4, String str, String str2, String str3, C11869z c11869z, AbstractC3097c abstractC3097c) {
        C2536n4 c2536n4;
        int i8;
        byte[] bArr2;
        C2564p4 c2564p42;
        String str4;
        byte[] bArr3;
        Object m7903z;
        Throwable m1988a;
        String m19048e;
        Object m7903z2;
        Object m7903z3;
        if (abstractC3097c instanceof C2536n4) {
            c2536n4 = (C2536n4) abstractC3097c;
            int i9 = c2536n4.f9146t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2536n4.f9146t = i9 - Integer.MIN_VALUE;
                Object obj = c2536n4.f9145s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2536n4.f9146t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C11837A c11837a = new C11837A();
                    AbstractC10108l.m16139r0(c11837a, "s", c2550o4.m4781c());
                    C11862s c11862s = (C11862s) c6491a.f26215o;
                    C11868y c11868y = C11869z.Companion;
                    String m19039c = c11862s.m19039c(c11868y.serializer(), c11869z);
                    byte[] bArr4 = new byte[c2564p4.m4793a()];
                    new SecureRandom().nextBytes(bArr4);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(1, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(c2564p4.m4794b(), bArr4));
                    byte[] bytes = m19039c.getBytes(AbstractC7034a.f28352a);
                    AbstractC5444k.m9027g(bytes, "getBytes(...)");
                    byte[] doFinal = cipher.doFinal(bytes);
                    AbstractC5444k.m9027g(doFinal, "doFinal(...)");
                    String encodeToString = Base64.encodeToString(AbstractC1145n.m2282p0(bArr4, doFinal), 2);
                    AbstractC5444k.m9027g(encodeToString, "encodeToString(...)");
                    AbstractC10108l.m16139r0(c11837a, "d", encodeToString);
                    C11869z m19033a = c11837a.m19033a();
                    try {
                        str4 = str + str3;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        String m19039c2 = ((C11862s) c6491a.f26215o).m19039c(c11868y.serializer(), m19033a);
                        c2536n4.f9142p = c6491a;
                        c2536n4.f9143q = bArr;
                        c2536n4.f9144r = c2564p4;
                        c2536n4.f9146t = 1;
                        obj = c6491a.m11279M(str4, m19039c2, str2, c2536n4);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        bArr3 = bArr;
                        c2564p42 = c2564p4;
                    } catch (Throwable th2) {
                        th = th2;
                        bArr2 = bArr;
                        c2564p42 = c2564p4;
                        m7903z = AbstractC4759u.m7903z(th);
                        bArr3 = bArr2;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        return null;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C2564p4 c2564p43 = c2536n4.f9144r;
                    bArr3 = c2536n4.f9143q;
                    C6491A c6491a2 = c2536n4.f9142p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        c2564p42 = c2564p43;
                        c6491a = c6491a2;
                    } catch (Throwable th3) {
                        th = th3;
                        c2564p42 = c2564p43;
                        c6491a = c6491a2;
                        bArr2 = bArr3;
                        m7903z = AbstractC4759u.m7903z(th);
                        bArr3 = bArr2;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                        return null;
                    }
                }
                m7903z = (C11869z) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                    Object obj2 = ((C11869z) m7903z).get("d");
                    AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                    if (abstractC11841E != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E)) != null) {
                        try {
                            c6491a.getClass();
                            m7903z2 = m11266n(m19048e, bArr3, c2564p42);
                        } catch (Throwable th4) {
                            m7903z2 = AbstractC4759u.m7903z(th4);
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = null;
                        }
                        String str5 = (String) m7903z2;
                        if (str5 != null) {
                            try {
                                AbstractC11857n m19040d = ((C11862s) c6491a.f26215o).m19040d(str5);
                                m7903z3 = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                            } catch (Throwable th5) {
                                m7903z3 = AbstractC4759u.m7903z(th5);
                            }
                            if (m7903z3 instanceof C0913l) {
                                return null;
                            }
                            return m7903z3;
                        }
                    }
                } else if (m1988a instanceof CancellationException) {
                    throw m1988a;
                }
                return null;
            }
        }
        c2536n4 = new C2536n4(abstractC3097c);
        Object obj3 = c2536n4.f9145s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2536n4.f9146t;
        if (i8 != 0) {
        }
        m7903z = (C11869z) obj3;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
        return null;
    }

    /* renamed from: Z */
    public static List m11263Z(Media media) {
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: b */
    public static final void m11264b(C6491A c6491a, Network network, boolean z8) {
        boolean z9;
        Network[] allNetworks = ((ConnectivityManager) c6491a.f26214n).getAllNetworks();
        int length = allNetworks.length;
        boolean z10 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                break;
            }
            Network network2 = allNetworks[i8];
            if (AbstractC5444k.m9023c(network2, network)) {
                z9 = z8;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) c6491a.f26214n).getNetworkCapabilities(network2);
                z9 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z9) {
                z10 = true;
                break;
            }
            i8++;
        }
        ComponentCallbacks2C11545k componentCallbacks2C11545k = (ComponentCallbacks2C11545k) c6491a.f26215o;
        synchronized (componentCallbacks2C11545k) {
            try {
                if (((C7494k) componentCallbacks2C11545k.f49140m.get()) != null) {
                    componentCallbacks2C11545k.f49144q = z10;
                } else {
                    componentCallbacks2C11545k.m18821b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    public static AbstractC11002y m11265k(Class cls, C6319e c6319e) {
        try {
            return (AbstractC11002y) cls.getConstructor(C6319e.class).newInstance(c6319e);
        } catch (Exception e3) {
            throw new IllegalStateException("Downloader factory missing", e3);
        }
    }

    /* renamed from: n */
    public static String m11266n(String str, byte[] bArr, C2564p4 c2564p4) {
        byte[] decode = Base64.decode(str, 0);
        if (decode.length <= (c2564p4.m4794b() / 8) + c2564p4.m4793a()) {
            throw new IllegalArgumentException("BabaStream payload is too short");
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(c2564p4.m4794b(), decode, 0, c2564p4.m4793a()));
        byte[] doFinal = cipher.doFinal(decode, c2564p4.m4793a(), decode.length - c2564p4.m4793a());
        AbstractC5444k.m9027g(doFinal, "doFinal(...)");
        return new String(doFinal, AbstractC7034a.f28352a);
    }

    /* renamed from: o */
    public static boolean m11267o(Editable editable, KeyEvent keyEvent, boolean z8) {
        C0523C[] c0523cArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (c0523cArr = (C0523C[]) editable.getSpans(selectionStart, selectionEnd, C0523C.class)) != null && c0523cArr.length > 0) {
                for (C0523C c0523c : c0523cArr) {
                    int spanStart = editable.getSpanStart(c0523c);
                    int spanEnd = editable.getSpanEnd(c0523c);
                    if ((z8 && spanStart == selectionStart) || ((!z8 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: t */
    public static Integer m11268t(Media media) {
        Integer episode;
        Integer episodes = media.getEpisodes();
        if (episodes != null) {
            if (episodes.intValue() <= 0) {
                episodes = null;
            }
            if (episodes != null) {
                return episodes;
            }
        }
        NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
        if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
            int intValue = episode.intValue() - 1;
            Integer valueOf = Integer.valueOf(intValue);
            if (intValue > 0) {
                return valueOf;
            }
        }
        return null;
    }

    /* renamed from: A */
    public EnumC6458m m11269A() {
        return ((C10740b) this.f26216p).f45700m.f45697b;
    }

    /* renamed from: B */
    public long m11270B() {
        return ((C10740b) this.f26216p).f45700m.f45699d;
    }

    /* renamed from: C */
    public ArrayList m11271C(String str) {
        C1079r m2161c = C1079r.m2161c(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        m2161c.mo2166h(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f26214n;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            ArrayList arrayList = new ArrayList(m19516K.getCount());
            while (m19516K.moveToNext()) {
                arrayList.add(m19516K.getString(0));
            }
            return arrayList;
        } finally {
            m19516K.close();
            m2161c.m2167i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public AbstractC6201Y m11272D(C5438e c5438e, String str) {
        AbstractC6201Y mo3666a;
        AbstractC5444k.m9028h(str, "key");
        C6208c0 c6208c0 = (C6208c0) this.f26214n;
        c6208c0.getClass();
        LinkedHashMap linkedHashMap = c6208c0.f24860a;
        AbstractC6201Y abstractC6201Y = (AbstractC6201Y) linkedHashMap.get(str);
        boolean m9018d = c5438e.m9018d(abstractC6201Y);
        InterfaceC6204a0 interfaceC6204a0 = (InterfaceC6204a0) this.f26215o;
        if (m9018d) {
            if (interfaceC6204a0 instanceof AbstractC6206b0) {
                AbstractC5444k.m9025e(abstractC6201Y);
                ((AbstractC6206b0) interfaceC6204a0).mo10585d(abstractC6201Y);
            }
            AbstractC5444k.m9026f(abstractC6201Y, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return abstractC6201Y;
        }
        C2998c c2998c = new C2998c((AbstractC2997b) this.f26216p);
        ((LinkedHashMap) c2998c.f10826a).put(C3239d.f11694a, str);
        try {
            try {
                mo3666a = interfaceC6204a0.mo3667b(c5438e, c2998c);
            } catch (AbstractMethodError unused) {
                mo3666a = interfaceC6204a0.mo3668c(AbstractC3489c.m6444X(c5438e), c2998c);
            }
        } catch (AbstractMethodError unused2) {
            mo3666a = interfaceC6204a0.mo3666a(AbstractC3489c.m6444X(c5438e));
        }
        AbstractC5444k.m9028h(mo3666a, "viewModel");
        AbstractC6201Y abstractC6201Y2 = (AbstractC6201Y) linkedHashMap.put(str, mo3666a);
        if (abstractC6201Y2 != null) {
            abstractC6201Y2.m10590b();
        }
        return mo3666a;
    }

    /* renamed from: F */
    public boolean m11273F(CharSequence charSequence, int i8, int i9, C0522B c0522b) {
        boolean m16174a;
        if ((c0522b.f1876c & 3) == 0) {
            C0533e c0533e = (C0533e) this.f26216p;
            C0716a m1279b = c0522b.m1279b();
            int m1578a = m1279b.m1578a(8);
            short s7 = m1578a != 0 ? ((ByteBuffer) m1279b.f2508p).getShort(m1578a + m1279b.f2505m) : (short) 0;
            c0533e.getClass();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23 || s7 <= i10) {
                ThreadLocal threadLocal = C0533e.f1885b;
                if (threadLocal.get() == null) {
                    threadLocal.set(new StringBuilder());
                }
                StringBuilder sb = (StringBuilder) threadLocal.get();
                sb.setLength(0);
                while (i8 < i9) {
                    sb.append(charSequence.charAt(i8));
                    i8++;
                }
                m16174a = AbstractC10111c.m16174a(c0533e.f1886a, sb.toString());
            } else {
                m16174a = false;
            }
            int i11 = c0522b.f1876c & 4;
            c0522b.f1876c = m16174a ? i11 | 2 : i11 | 1;
        }
        return (c0522b.f1876c & 3) == 2;
    }

    /* renamed from: G */
    public void m11274G(String str, Set set) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(set, "tags");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C6517z c6517z = new C6517z((String) it.next(), str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f26214n;
            workDatabase_Impl.m10812b();
            workDatabase_Impl.m10813c();
            try {
                ((C6493b) this.f26215o).m11312f(c6517z);
                workDatabase_Impl.m10827q();
            } finally {
                workDatabase_Impl.m10821k();
            }
        }
    }

    /* renamed from: I */
    public String m11275I() {
        Object m7903z;
        String string;
        Object m7903z2;
        String str = (String) this.f26214n;
        boolean m9023c = AbstractC5444k.m9023c(str, "anilist_token_v2");
        SharedPreferences sharedPreferences = (SharedPreferences) this.f26215o;
        if (m9023c && (string = sharedPreferences.getString("anilist_token", null)) != null) {
            try {
                m11282S(string);
                m7903z2 = C0900B.f3255a;
            } catch (Throwable th) {
                m7903z2 = AbstractC4759u.m7903z(th);
            }
            if (C0914m.m1988a(m7903z2) != null) {
                sharedPreferences.edit().remove("anilist_token").apply();
            }
        }
        String string2 = sharedPreferences.getString(str, null);
        if (string2 == null) {
            return null;
        }
        try {
            m7903z = m11298l(string2);
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        if (C0914m.m1988a(m7903z) != null) {
            sharedPreferences.edit().remove(str).apply();
        }
        return (String) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: J */
    public AbstractC11002y m11276J(int i8, C6319e c6319e) {
        AbstractC11002y m11265k;
        if (i8 == 0) {
            m11265k = m11265k(C9566b.class.asSubclass(AbstractC11002y.class), c6319e);
        } else if (i8 == 1) {
            m11265k = m11265k(C12359a.class.asSubclass(AbstractC11002y.class), c6319e);
        } else {
            if (i8 != 2) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unsupported type: "));
            }
            m11265k = m11265k(C10338a.class.asSubclass(AbstractC11002y.class), c6319e);
        }
        ((SparseArray) this.f26216p).put(i8, m11265k);
        return m11265k;
    }

    /* renamed from: K */
    public void m11277K() {
        C1660z c1660z = ((C1351G) this.f26214n).f4673v;
        if (c1660z != null) {
            c1660z.m3596z();
        }
    }

    /* renamed from: L */
    public C0911j m11278L(C2160Lc c2160Lc, int i8) {
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = 0;
        while (i9 < i8) {
            i9++;
            AbstractC11857n m19040d = ((C11862s) this.f26215o).m19040d(m11305v("https://anime.uniquestream.net/api/v1/season/" + c2160Lc.m4312a() + "/episodes?limit=20&page=" + i9));
            C11849f c11849f = m19040d instanceof C11849f ? (C11849f) m19040d : null;
            if (c11849f != null) {
                AbstractC1154w.m2361v0(arrayList, AbstractC4881d.m8083Q(c11849f));
                List list = c11849f.f50146m;
                i10 += list.size();
                Integer m4313b = c2160Lc.m4313b();
                if (list.size() < 20 || (m4313b != null && i10 >= m4313b.intValue())) {
                    break;
                }
            } else {
                break;
            }
        }
        return new C0911j(arrayList, Integer.valueOf(i9));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11279M(String str, String str2, String str3, AbstractC3097c abstractC3097c) {
        C2508l4 c2508l4;
        int i8;
        C11869z c11869z;
        if (abstractC3097c instanceof C2508l4) {
            c2508l4 = (C2508l4) abstractC3097c;
            int i9 = c2508l4.f9060r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2508l4.f9060r = i9 - Integer.MIN_VALUE;
                Object obj = c2508l4.f9058p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2508l4.f9060r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12472F c12472f = new C12472F();
                    c12472f.m19719i(str);
                    c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                    c12472f.m19715e("Accept", "application/json,*/*");
                    c12472f.m19715e("Referer", str3);
                    Pattern pattern = C12468B.f52508d;
                    c12472f.m19717g("POST", C12481b.m19748d(str2, AbstractC12474H.m19727g("application/json")));
                    C1497g m19712b = c12472f.m19712b();
                    c2508l4.f9060r = 1;
                    obj = m11303s(m19712b, c2508l4);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC11857n m19040d = ((C11862s) this.f26215o).m19040d((String) obj);
                c11869z = !(m19040d instanceof C11869z) ? (C11869z) m19040d : null;
                if (c11869z == null) {
                    return c11869z;
                }
                throw new IllegalStateException("BabaStream returned no object");
            }
        }
        c2508l4 = new C2508l4(this, abstractC3097c);
        Object obj3 = c2508l4.f9058p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2508l4.f9060r;
        if (i8 != 0) {
        }
        AbstractC11857n m19040d2 = ((C11862s) this.f26215o).m19040d((String) obj3);
        if (!(m19040d2 instanceof C11869z)) {
        }
        if (c11869z == null) {
        }
    }

    /* renamed from: N */
    public Object m11280N(CharSequence charSequence, int i8, int i9, int i10, boolean z8, InterfaceC0546r interfaceC0546r) {
        char c6;
        C0549u c0549u = new C0549u((C0553y) ((C6502k) this.f26215o).f26239o);
        int i11 = i8;
        int codePointAt = Character.codePointAt(charSequence, i8);
        int i12 = 0;
        boolean z9 = true;
        int i13 = i11;
        while (i13 < i9 && i12 < i10 && z9) {
            SparseArray sparseArray = c0549u.f1921c.f1939a;
            C0553y c0553y = sparseArray == null ? null : (C0553y) sparseArray.get(codePointAt);
            if (c0549u.f1919a == 2) {
                if (c0553y != null) {
                    c0549u.f1921c = c0553y;
                    c0549u.f1924f++;
                } else {
                    if (codePointAt == 65038) {
                        c0549u.m1362a();
                    } else if (codePointAt != 65039) {
                        C0553y c0553y2 = c0549u.f1921c;
                        if (c0553y2.f1940b != null) {
                            if (c0549u.f1924f != 1) {
                                c0549u.f1922d = c0553y2;
                                c0549u.m1362a();
                            } else if (c0549u.m1363b()) {
                                c0549u.f1922d = c0549u.f1921c;
                                c0549u.m1362a();
                            } else {
                                c0549u.m1362a();
                            }
                            c6 = 3;
                        } else {
                            c0549u.m1362a();
                        }
                    }
                    c6 = 1;
                }
                c6 = 2;
            } else if (c0553y == null) {
                c0549u.m1362a();
                c6 = 1;
            } else {
                c0549u.f1919a = 2;
                c0549u.f1921c = c0553y;
                c0549u.f1924f = 1;
                c6 = 2;
            }
            c0549u.f1923e = codePointAt;
            if (c6 == 1) {
                i13 = Character.charCount(Character.codePointAt(charSequence, i11)) + i11;
                if (i13 < i9) {
                    codePointAt = Character.codePointAt(charSequence, i13);
                }
            } else if (c6 == 2) {
                int charCount = Character.charCount(codePointAt) + i13;
                if (charCount < i9) {
                    codePointAt = Character.codePointAt(charSequence, charCount);
                }
                i13 = charCount;
            } else if (c6 == 3) {
                if (z8 || !m11273F(charSequence, i11, i13, c0549u.f1922d.f1940b)) {
                    z9 = interfaceC0546r.mo1358j(charSequence, i11, i13, c0549u.f1922d.f1940b);
                    i12++;
                }
            }
            i11 = i13;
        }
        if (c0549u.f1919a == 2 && c0549u.f1921c.f1940b != null && ((c0549u.f1924f > 1 || c0549u.m1363b()) && i12 < i10 && z9 && (z8 || !m11273F(charSequence, i11, i13, c0549u.f1921c.f1940b)))) {
            interfaceC0546r.mo1358j(charSequence, i11, i13, c0549u.f1921c.f1940b);
        }
        return interfaceC0546r.mo1357a();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|8|(1:(1:(1:(1:(1:(6:15|16|(1:18)(1:43)|19|(1:21)(1:42)|(1:40)(3:25|(1:27)|(1:39)(5:29|(1:31)(1:38)|(1:33)(1:37)|34|35)))(2:44|45))(8:46|47|(1:49)(1:64)|50|(1:52)(1:63)|(1:54)(1:62)|55|(1:61)(3:57|(6:60|16|(0)(0)|19|(0)(0)|(2:23|40)(1:41))|59)))(4:65|66|67|(1:72)(3:69|(8:71|47|(0)(0)|50|(0)(0)|(0)(0)|55|(0)(0))|59)))(9:73|74|(9:76|(1:78)(1:93)|(1:80)(1:92)|81|(3:83|(1:85)(1:91)|(2:87|(1:89)))|(0)(0)|19|(0)(0)|(0)(0))|94|(3:98|(4:100|66|67|(0)(0))|59)|(0)(0)|19|(0)(0)|(0)(0)))(2:101|102))(3:153|154|(2:156|59))|103|104|105|(2:107|(1:109)(6:110|111|112|(1:114)|115|(3:117|(1:143)(1:123)|(1:140)(7:129|130|131|(1:133)|134|(9:136|74|(0)|94|(3:96|98|(0))|(0)(0)|19|(0)(0)|(0)(0))|59))(1:144)))(2:148|(1:151)(1:150))))|159|6|7|8|(0)(0)|103|104|105|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x009d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x00d6, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01da, code lost:
    
        if (p266e7.AbstractC7049p.m12340O0(r6, "verify", r13) == r13) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a0  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11281Q(String str, String str2, AbstractC3097c abstractC3097c) {
        C2522m4 c2522m4;
        int i8;
        Throwable m1988a;
        Object m7903z;
        C2564p4 m4073h;
        C2578q4 m4075j;
        String m4809a;
        Object m7903z2;
        boolean z8;
        byte[] bArr;
        String str3;
        C2550o4 c2550o4;
        String str4;
        C2564p4 c2564p4;
        C2578q4 c2578q4;
        String str5;
        C11869z c11869z;
        String str6;
        C2564p4 c2564p42;
        String str7;
        byte[] bArr2;
        String str8;
        C2564p4 c2564p43;
        C2550o4 c2550o42;
        String str9;
        AbstractC11841E abstractC11841E;
        AbstractC11841E abstractC11841E2;
        String m19048e;
        String str10 = str;
        if (abstractC3097c instanceof C2522m4) {
            c2522m4 = (C2522m4) abstractC3097c;
            int i9 = c2522m4.f9107y;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2522m4.f9107y = i9 - Integer.MIN_VALUE;
                C2522m4 c2522m42 = c2522m4;
                Object obj = c2522m42.f9105w;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2522m42.f9107y;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2522m42.f9098p = str10;
                    c2522m42.f9107y = 1;
                    C12472F c12472f = new C12472F();
                    c12472f.m19719i(str10);
                    c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                    c12472f.m19715e("Accept", "text/html,*/*");
                    c12472f.m19715e("Referer", str2);
                    c12472f.m19714d();
                    obj = m11303s(c12472f.m19712b(), c2522m42);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else if (i8 == 1) {
                    str10 = c2522m42.f9098p;
                    AbstractC4759u.m7881Y(obj);
                } else {
                    if (i8 != 2) {
                        if (i8 == 3) {
                            String str11 = c2522m42.f9104v;
                            str3 = c2522m42.f9103u;
                            c2578q4 = (C2578q4) c2522m42.f9102t;
                            C2564p4 c2564p44 = c2522m42.f9101s;
                            bArr = c2522m42.f9100r;
                            c2550o4 = c2522m42.f9099q;
                            String str12 = c2522m42.f9098p;
                            AbstractC4759u.m7881Y(obj);
                            str6 = str11;
                            c2564p42 = c2564p44;
                            str7 = str12;
                            String str13 = str3;
                            bArr2 = bArr;
                            str8 = (String) obj;
                            if (str8 != null) {
                                return null;
                            }
                            String m4810b = c2578q4.m4810b();
                            C11837A c11837a = new C11837A();
                            AbstractC10108l.m16138q0(c11837a, "ts", new Long(System.currentTimeMillis()));
                            AbstractC10108l.m16139r0(c11837a, "token", str8);
                            AbstractC10108l.m16139r0(c11837a, "mode", "invisible");
                            C11869z m19033a = c11837a.m19033a();
                            c2522m42.f9098p = str7;
                            c2522m42.f9099q = c2550o4;
                            c2522m42.f9100r = bArr2;
                            c2522m42.f9101s = c2564p42;
                            c2522m42.f9102t = str13;
                            c2522m42.f9103u = str6;
                            c2522m42.f9104v = null;
                            c2522m42.f9107y = 4;
                            c2564p43 = c2564p42;
                            c2550o42 = c2550o4;
                            obj = m11262R(this, c2550o42, bArr2, c2564p43, str6, str7, m4810b, m19033a, c2522m42);
                            if (obj != obj2) {
                                str9 = str13;
                                C11869z c11869z2 = (C11869z) obj;
                                if (c11869z2 == null) {
                                }
                                if (!(r0 instanceof AbstractC11841E)) {
                                }
                                if (AbstractC5444k.m9023c(abstractC11841E == null ? AbstractC11858o.m19048e(abstractC11841E) : null, "ok")) {
                                }
                            }
                            return obj2;
                        }
                        if (i8 != 4) {
                            if (i8 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str4 = c2522m42.f9098p;
                            AbstractC4759u.m7881Y(obj);
                            c11869z = (C11869z) obj;
                            AbstractC11857n abstractC11857n = c11869z != null ? (AbstractC11857n) c11869z.get("u") : null;
                            abstractC11841E2 = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                            if (abstractC11841E2 != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E2)) != null) {
                                if (AbstractC7049p.m12354c1(m19048e)) {
                                    m19048e = null;
                                }
                                if (m19048e == null) {
                                    return null;
                                }
                                Object obj3 = c11869z.get("t");
                                AbstractC11841E abstractC11841E3 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                                return new C2592r4(m19048e, AbstractC1957d.m4074i(m19048e, abstractC11841E3 != null ? AbstractC11858o.m19048e(abstractC11841E3) : null), str4);
                            }
                        }
                        String str14 = c2522m42.f9103u;
                        String str15 = (String) c2522m42.f9102t;
                        c2564p43 = c2522m42.f9101s;
                        byte[] bArr3 = c2522m42.f9100r;
                        C2550o4 c2550o43 = c2522m42.f9099q;
                        String str16 = c2522m42.f9098p;
                        AbstractC4759u.m7881Y(obj);
                        str6 = str14;
                        c2550o42 = c2550o43;
                        str9 = str15;
                        bArr2 = bArr3;
                        str7 = str16;
                        C11869z c11869z22 = (C11869z) obj;
                        AbstractC11857n abstractC11857n2 = c11869z22 == null ? (AbstractC11857n) c11869z22.get("t") : null;
                        abstractC11841E = !(abstractC11857n2 instanceof AbstractC11841E) ? (AbstractC11841E) abstractC11857n2 : null;
                        if (AbstractC5444k.m9023c(abstractC11841E == null ? AbstractC11858o.m19048e(abstractC11841E) : null, "ok")) {
                            return null;
                        }
                        C11837A c11837a2 = new C11837A();
                        AbstractC10108l.m16138q0(c11837a2, "ts", Long.valueOf(System.currentTimeMillis()));
                        C11869z m19033a2 = c11837a2.m19033a();
                        c2522m42.f9098p = str6;
                        c2522m42.f9099q = null;
                        c2522m42.f9100r = null;
                        c2522m42.f9101s = null;
                        c2522m42.f9102t = null;
                        c2522m42.f9103u = null;
                        c2522m42.f9107y = 5;
                        obj = m11262R(this, c2550o42, bArr2, c2564p43, str6, str7, str9, m19033a2, c2522m42);
                        if (obj != obj2) {
                            str4 = str6;
                            c11869z = (C11869z) obj;
                            if (c11869z != null) {
                            }
                            if (abstractC11857n instanceof AbstractC11841E) {
                            }
                            return abstractC11841E2 != null ? null : null;
                        }
                        return obj2;
                    }
                    str4 = c2522m42.f9104v;
                    str3 = c2522m42.f9103u;
                    c2578q4 = (C2578q4) c2522m42.f9102t;
                    C2564p4 c2564p45 = c2522m42.f9101s;
                    byte[] bArr4 = c2522m42.f9100r;
                    C2550o4 c2550o44 = c2522m42.f9099q;
                    str5 = c2522m42.f9098p;
                    AbstractC4759u.m7881Y(obj);
                    c2564p4 = c2564p45;
                    bArr = bArr4;
                    z8 = true;
                    c2550o4 = c2550o44;
                    c11869z = (C11869z) obj;
                    if (c11869z != null) {
                        Object obj4 = c11869z.get("t");
                        AbstractC11841E abstractC11841E4 = obj4 instanceof AbstractC11841E ? (AbstractC11841E) obj4 : null;
                        if (AbstractC5444k.m9023c(abstractC11841E4 != null ? AbstractC11858o.m19048e(abstractC11841E4) : null, "error")) {
                            Object obj5 = c11869z.get("m");
                            AbstractC11841E abstractC11841E5 = obj5 instanceof AbstractC11841E ? (AbstractC11841E) obj5 : null;
                            if (abstractC11841E5 != null) {
                                String m19048e2 = AbstractC11858o.m19048e(abstractC11841E5);
                                if (m19048e2 != null) {
                                }
                            }
                        }
                        if (c11869z != null) {
                        }
                        if (abstractC11857n instanceof AbstractC11841E) {
                        }
                        if (abstractC11841E2 != null) {
                        }
                    }
                    if (c2578q4.m4810b() != null && c2550o4.m4779a() != null) {
                        String m4779a = c2550o4.m4779a();
                        c2522m42.f9098p = str5;
                        c2522m42.f9099q = c2550o4;
                        c2522m42.f9100r = bArr;
                        c2522m42.f9101s = c2564p4;
                        c2522m42.f9102t = c2578q4;
                        c2522m42.f9103u = str3;
                        c2522m42.f9104v = str4;
                        c2522m42.f9107y = 3;
                        obj = ((C2040D4) this.f26216p).m4214f(m4779a, c2522m42);
                        if (obj != obj2) {
                            C2564p4 c2564p46 = c2564p4;
                            str6 = str4;
                            c2564p42 = c2564p46;
                            str7 = str5;
                            String str132 = str3;
                            bArr2 = bArr;
                            str8 = (String) obj;
                            if (str8 != null) {
                            }
                        }
                        return obj2;
                    }
                    if (c11869z != null) {
                    }
                    if (abstractC11857n instanceof AbstractC11841E) {
                    }
                    if (abstractC11841E2 != null) {
                    }
                }
                Object m7903z3 = (String) obj;
                String str17 = str10;
                m1988a = C0914m.m1988a(m7903z3);
                if (m1988a == null) {
                    if (m1988a instanceof CancellationException) {
                        throw m1988a;
                    }
                    return null;
                }
                String str18 = (String) m7903z3;
                C2550o4 m4072g = AbstractC1957d.m4072g(str18, (C11862s) this.f26215o);
                if (m4072g == null) {
                    return null;
                }
                try {
                    m7903z = Base64.decode(m4072g.m4780b(), 0);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                byte[] bArr5 = (byte[]) m7903z;
                if (bArr5 == null) {
                    return null;
                }
                byte[] bArr6 = (bArr5.length == 16 || bArr5.length == 24 || bArr5.length == 32) ? bArr5 : null;
                if (bArr6 == null || (m4073h = AbstractC1957d.m4073h(str18)) == null || (m4809a = (m4075j = AbstractC1957d.m4075j(str18)).m4809a()) == null) {
                    return null;
                }
                try {
                    URI uri = new URI(str17);
                    m7903z2 = uri.getScheme() + "://" + uri.getAuthority();
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                if (m7903z2 instanceof C0913l) {
                    m7903z2 = "";
                }
                String str19 = (String) m7903z2;
                C11837A c11837a3 = new C11837A();
                AbstractC10108l.m16138q0(c11837a3, "ts", Long.valueOf(System.currentTimeMillis()));
                C11869z m19033a3 = c11837a3.m19033a();
                c2522m42.f9098p = str17;
                c2522m42.f9099q = m4072g;
                c2522m42.f9100r = bArr6;
                c2522m42.f9101s = m4073h;
                c2522m42.f9102t = m4075j;
                c2522m42.f9103u = m4809a;
                c2522m42.f9104v = str19;
                c2522m42.f9107y = 2;
                byte[] bArr7 = bArr6;
                z8 = true;
                obj = m11262R(this, m4072g, bArr7, m4073h, str19, str17, m4809a, m19033a3, c2522m42);
                if (obj != obj2) {
                    bArr = bArr7;
                    str3 = m4809a;
                    c2550o4 = m4072g;
                    str4 = str19;
                    c2564p4 = m4073h;
                    c2578q4 = m4075j;
                    str5 = str17;
                    c11869z = (C11869z) obj;
                    if (c11869z != null) {
                    }
                    if (c2578q4.m4810b() != null) {
                        String m4779a2 = c2550o4.m4779a();
                        c2522m42.f9098p = str5;
                        c2522m42.f9099q = c2550o4;
                        c2522m42.f9100r = bArr;
                        c2522m42.f9101s = c2564p4;
                        c2522m42.f9102t = c2578q4;
                        c2522m42.f9103u = str3;
                        c2522m42.f9104v = str4;
                        c2522m42.f9107y = 3;
                        obj = ((C2040D4) this.f26216p).m4214f(m4779a2, c2522m42);
                        if (obj != obj2) {
                        }
                    }
                    if (c11869z != null) {
                    }
                    if (abstractC11857n instanceof AbstractC11841E) {
                    }
                    if (abstractC11841E2 != null) {
                    }
                }
                return obj2;
            }
        }
        c2522m4 = new C2522m4(this, abstractC3097c);
        C2522m4 c2522m422 = c2522m4;
        Object obj6 = c2522m422.f9105w;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2522m422.f9107y;
        if (i8 != 0) {
        }
        Object m7903z32 = (String) obj6;
        String str172 = str10;
        m1988a = C0914m.m1988a(m7903z32);
        if (m1988a == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0046  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m11282S(String str) {
        String m11302r;
        String str2;
        AbstractC5444k.m9028h(str, "token");
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                m11302r = m11302r(str, m11258E(), false);
            } catch (Throwable th) {
                Throwable m1988a = C0914m.m1988a(AbstractC4759u.m7903z(th));
                if (m1988a != null) {
                    AbstractC3046i.m5396d("Keystore unavailable; using software token key", m1988a);
                }
            }
            SharedPreferences.Editor edit = ((SharedPreferences) this.f26215o).edit();
            str2 = (String) this.f26214n;
            SharedPreferences.Editor putString = edit.putString(str2, m11302r);
            if (AbstractC5444k.m9023c(str2, "anilist_token_v2")) {
                putString.remove("anilist_token");
            }
            putString.apply();
        }
        m11302r = m11302r(str, m11288Y(), true);
        SharedPreferences.Editor edit2 = ((SharedPreferences) this.f26215o).edit();
        str2 = (String) this.f26214n;
        SharedPreferences.Editor putString2 = edit2.putString(str2, m11302r);
        if (AbstractC5444k.m9023c(str2, "anilist_token_v2")) {
        }
        putString2.apply();
    }

    /* renamed from: T */
    public void m11283T(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == AbstractC5125b.f20659a) {
            this.f26216p = obj;
            return;
        }
        synchronized (this.f26215o) {
            C6933f c6933f = (C6933f) ((AtomicReference) this.f26214n).get();
            int m12227a = c6933f.m12227a(id);
            if (m12227a < 0) {
                ((AtomicReference) this.f26214n).set(c6933f.m12228b(id, obj));
            } else {
                c6933f.f27773c[m12227a] = obj;
            }
        }
    }

    /* renamed from: U */
    public void m11284U(InterfaceC10545u interfaceC10545u) {
        ((C10740b) this.f26216p).f45700m.f45698c = interfaceC10545u;
    }

    /* renamed from: V */
    public void m11285V(InterfaceC6447b interfaceC6447b) {
        ((C10740b) this.f26216p).f45700m.f45696a = interfaceC6447b;
    }

    /* renamed from: W */
    public void m11286W(EnumC6458m enumC6458m) {
        ((C10740b) this.f26216p).f45700m.f45697b = enumC6458m;
    }

    /* renamed from: X */
    public void m11287X(long j8) {
        ((C10740b) this.f26216p).f45700m.f45699d = j8;
    }

    /* renamed from: Y */
    public SecretKeySpec m11288Y() {
        byte[] bArr;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f26215o;
        String string = sharedPreferences.getString("legacy_api22_software_key", null);
        if (string != null) {
            bArr = Base64.decode(string, 2);
        } else {
            byte[] bArr2 = new byte[32];
            new SecureRandom().nextBytes(bArr2);
            sharedPreferences.edit().putString("legacy_api22_software_key", Base64.encodeToString(bArr2, 2)).apply();
            bArr = bArr2;
        }
        return new SecretKeySpec(bArr, "AES");
    }

    /* renamed from: a */
    public synchronized boolean m11289a(String str) {
        Object m7903z;
        try {
            AbstractC5444k.m9028h(str, "body");
            int i8 = 0;
            if (str.length() > 16384) {
                return false;
            }
            try {
                Object m19040d = AbstractC11847d.f50142d.m19040d(str);
                m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            C11869z c11869z = (C11869z) m7903z;
            if (c11869z == null) {
                return false;
            }
            Object obj = c11869z.get("fallback");
            AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
            String m4720a = AbstractC2499k9.m4720a(abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null);
            if (m4720a == null) {
                return false;
            }
            Object obj2 = c11869z.get("failed");
            C11849f c11849f = obj2 instanceof C11849f ? (C11849f) obj2 : null;
            if (c11849f == null) {
                return false;
            }
            if (c11849f.f50146m.size() > 64) {
                return false;
            }
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c11849f, 10));
            for (AbstractC11857n abstractC11857n : c11849f.f50146m) {
                AbstractC11841E abstractC11841E2 = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                String m4720a2 = AbstractC2499k9.m4720a(abstractC11841E2 != null ? AbstractC11858o.m19048e(abstractC11841E2) : null);
                if (m4720a2 == null) {
                    return false;
                }
                arrayList.add(m4720a2);
            }
            long longValue = ((Number) ((C1633q) this.f26214n).mo15a()).longValue();
            Set entrySet = ((LinkedHashMap) this.f26215o).entrySet();
            AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
            AbstractC1154w.m2365z0(entrySet, new C2620t4(1, longValue));
            this.f26216p = m4720a;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj3 = arrayList.get(i9);
                i9++;
                if (!AbstractC5444k.m9023c((String) obj3, m4720a)) {
                    arrayList2.add(obj3);
                }
            }
            int size2 = arrayList2.size();
            while (i8 < size2) {
                Object obj4 = arrayList2.get(i8);
                i8++;
                ((LinkedHashMap) this.f26215o).put((String) obj4, Long.valueOf(300000 + longValue));
            }
            while (((LinkedHashMap) this.f26215o).size() > 64) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f26215o;
                Set keySet = linkedHashMap.keySet();
                AbstractC5444k.m9027g(keySet, "<get-keys>(...)");
                linkedHashMap.remove(AbstractC1147p.m2298J0(keySet));
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a0 */
    public void m11290a0() {
        C7070l c7070l = (C7070l) this.f26214n;
        LinkedHashMap linkedHashMap = c7070l.f28432c;
        String str = (String) this.f26215o;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((AbstractC5445l) this.f26216p);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        c7070l.f28432c.put(str, list);
    }

    /* renamed from: b0 */
    public void m11291b0() {
        ArrayList arrayList = (ArrayList) this.f26215o;
        if (arrayList.isEmpty()) {
            AbstractC5157r.m8585g0("empty stack");
            throw null;
        }
        this.f26216p = arrayList.remove(arrayList.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m11292c(long j8, List list, boolean z8) {
        long j9;
        long j10;
        C0291h c0291h;
        C0291h c0291h2;
        C0292i c0292i = (C0292i) this.f26215o;
        C10840t c10840t = (C10840t) this.f26216p;
        c10840t.f46091e = 0;
        long[] jArr = c10840t.f46087a;
        char c6 = 7;
        if (jArr != AbstractC10815F.f46021a) {
            AbstractC1145n.m2274h0(jArr);
            long[] jArr2 = c10840t.f46087a;
            int i8 = c10840t.f46090d;
            int i9 = i8 >> 3;
            long j11 = 255 << ((i8 & 7) << 3);
            j9 = 255;
            jArr2[i9] = ((~j11) & jArr2[i9]) | j11;
        } else {
            j9 = 255;
        }
        AbstractC1145n.m2273g0(c10840t.f46089c, null, 0, c10840t.f46090d);
        c10840t.f46092f = AbstractC10815F.m17364c(c10840t.f46090d) - c10840t.f46091e;
        int size = list.size();
        C0292i c0292i2 = c0292i;
        boolean z9 = true;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC7737p abstractC7737p = (AbstractC7737p) list.get(i10);
            if (z9) {
                C5707d c5707d = c0292i2.f952a;
                int i11 = c5707d.f22632o;
                if (i11 > 0) {
                    ?? r15 = c5707d.f22630m;
                    int i12 = 0;
                    while (true) {
                        c0291h2 = r15[i12];
                        if (AbstractC5444k.m9023c(((C0291h) c0291h2).f944b, abstractC7737p)) {
                            break;
                        }
                        int i13 = i12 + 1;
                        if (i13 >= i11) {
                            break;
                        } else {
                            i12 = i13;
                        }
                    }
                    c0291h = c0291h2;
                    if (c0291h == null) {
                        c0291h.f950h = true;
                        c0291h.f945c.m1012b(j8);
                        Object m17435b = c10840t.m17435b(j8);
                        Object obj = m17435b;
                        if (m17435b == null) {
                            C10844x c10844x = new C10844x();
                            c10840t.m17437d(j8, c10844x);
                            obj = c10844x;
                        }
                        ((C10844x) obj).m17454a(c0291h);
                        c0292i2 = c0291h;
                    } else {
                        z9 = false;
                    }
                }
                c0291h2 = 0;
                c0291h = c0291h2;
                if (c0291h == null) {
                }
            }
            c0291h = new C0291h(abstractC7737p);
            c0291h.f945c.m1012b(j8);
            Object m17435b2 = c10840t.m17435b(j8);
            Object obj2 = m17435b2;
            if (m17435b2 == null) {
                C10844x c10844x2 = new C10844x();
                c10840t.m17437d(j8, c10844x2);
                obj2 = c10844x2;
            }
            ((C10844x) obj2).m17454a(c0291h);
            c0292i2.f952a.m9502b(c0291h);
            c0292i2 = c0291h;
        }
        if (!z8) {
            return;
        }
        long[] jArr3 = c10840t.f46088b;
        Object[] objArr = c10840t.f46089c;
        long[] jArr4 = c10840t.f46087a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j12 = jArr4[i14];
            if ((((~j12) << c6) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((j12 & j9) < 128) {
                        int i17 = (i14 << 3) + i16;
                        j10 = j12;
                        long j13 = jArr3[i17];
                        C10844x c10844x3 = (C10844x) objArr[i17];
                        C5707d c5707d2 = c0292i.f952a;
                        int i18 = c5707d2.f22632o;
                        if (i18 > 0) {
                            Object[] objArr2 = c5707d2.f22630m;
                            int i19 = 0;
                            while (true) {
                                ((C0291h) objArr2[i19]).m684i(j13, c10844x3);
                                int i20 = i19 + 1;
                                if (i20 >= i18) {
                                    break;
                                } else {
                                    i19 = i20;
                                }
                            }
                            j12 = j10 >> 8;
                        }
                    } else {
                        j10 = j12;
                    }
                    j12 = j10 >> 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            }
            i14++;
            c6 = 7;
        }
    }

    @Override // p198X0.InterfaceC5609c
    /* renamed from: c0 */
    public Locale mo8979c0(String str) {
        Locale forLanguageTag = Locale.forLanguageTag(str);
        if (AbstractC5444k.m9023c(forLanguageTag.toLanguageTag(), "und")) {
            Log.e("Locale", "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return forLanguageTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.util.List] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2450h2 m11293e(Media media) {
        C1157z c1157z;
        ?? r02;
        Object next;
        C2450h2 c2450h2;
        Object m7903z;
        C0917p c0917p;
        Integer num;
        double d8;
        double d9;
        Double valueOf;
        double d10;
        Integer m11268t;
        Object m7903z2;
        C6491A c6491a = this;
        Integer valueOf2 = Integer.valueOf(media.getId());
        Map map = (Map) c6491a.f26215o;
        C2450h2 c2450h22 = (C2450h2) map.get(valueOf2);
        if (c2450h22 != null) {
            return c2450h22;
        }
        Integer valueOf3 = Integer.valueOf(media.getId());
        Map map2 = (Map) c6491a.f26216p;
        Long l8 = (Long) map2.get(valueOf3);
        if (l8 != null) {
            if (System.currentTimeMillis() - l8.longValue() < 21600000) {
                throw new IllegalStateException("AnimeKhor has no entry for this title");
            }
        }
        List<String> m11263Z = m11263Z(media);
        ArrayList arrayList = new ArrayList();
        for (String str : m11263Z) {
            AbstractC1154w.m2361v0(arrayList, AbstractC1148q.m2345h0(str, AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(':', str, str)).toString()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((String) obj).length() >= 3) {
                arrayList2.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList2.get(i9);
            i9++;
            String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList3.add(obj2);
            }
        }
        Iterator it = AbstractC1147p.m2326l1(arrayList3, 3).iterator();
        Throwable th = null;
        while (true) {
            boolean hasNext = it.hasNext();
            c1157z = C1157z.f3959m;
            if (!hasNext) {
                r02 = 0;
                break;
            }
            String str2 = (String) it.next();
            try {
                C7047n c7047n = AbstractC2436g2.f8821a;
                String encode = URLEncoder.encode(str2, StandardCharsets.UTF_8.name());
                AbstractC5444k.m9027g(encode, "encode(...)");
                m7903z2 = AbstractC2436g2.m4649d(c6491a.m11305v("https://animekhor.org/?s=" + encode));
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            Throwable m1988a = C0914m.m1988a(m7903z2);
            if (m1988a != null) {
                th = m1988a;
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = c1157z;
            }
            if (((List) m7903z2).isEmpty()) {
                m7903z2 = null;
            }
            r02 = (List) m7903z2;
            if (r02 != 0) {
                break;
            }
        }
        if (r02 != 0) {
            c1157z = r02;
        }
        if (c1157z.isEmpty() && th != null) {
            throw th;
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : c1157z) {
            if (hashSet2.add(((C2422f2) obj3).m4613b())) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
        int size3 = arrayList4.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj4 = arrayList4.get(i10);
            i10++;
            C2422f2 c2422f2 = (C2422f2) obj4;
            if (!c2422f2.m4614c()) {
                Iterator it2 = m11263Z(media).iterator();
                if (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    C7047n c7047n2 = AbstractC2017B9.f7277a;
                    double m4176p = AbstractC2017B9.m4176p(str3, c2422f2.m4612a());
                    while (it2.hasNext()) {
                        String str4 = (String) it2.next();
                        C7047n c7047n3 = AbstractC2017B9.f7277a;
                        m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str4, c2422f2.m4612a()));
                    }
                    d9 = 1.0d;
                    valueOf = Double.valueOf(m4176p);
                } else {
                    valueOf = null;
                    d9 = 1.0d;
                }
                r17 = valueOf != null ? valueOf.doubleValue() : 0.0d;
                if ((AbstractC7056w.m12384B0(media.getFormat(), "MOVIE", true) || ((m11268t = m11268t(media)) != null && m11268t.intValue() == 1)) != c2422f2.m4615d()) {
                    r17 *= 0.65d;
                }
                if (r17 > d9) {
                    d10 = d9;
                    arrayList5.add(new C0911j(c2422f2, Double.valueOf(d10)));
                }
            }
            d10 = r17;
            arrayList5.add(new C0911j(c2422f2, Double.valueOf(d10)));
        }
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList5.size();
        int i11 = 0;
        while (i11 < size4) {
            Object obj5 = arrayList5.get(i11);
            i11++;
            if (((Number) ((C0911j) obj5).f3269n).doubleValue() >= 0.28d) {
                arrayList6.add(obj5);
            }
        }
        List<C0911j> m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList6, new C2133K(11)), 3);
        Integer m11268t2 = m11268t(media);
        ArrayList arrayList7 = new ArrayList();
        for (C0911j c0911j : m2326l1) {
            C2422f2 c2422f22 = (C2422f2) c0911j.f3268m;
            double doubleValue = ((Number) c0911j.f3269n).doubleValue();
            try {
                m7903z = c6491a.m11305v(c2422f22.m4613b());
            } catch (Throwable th3) {
                m7903z = AbstractC4759u.m7903z(th3);
            }
            Throwable m1988a2 = C0914m.m1988a(m7903z);
            if (m1988a2 != null) {
                C3057n0.f11008a.m5419t("AnimeKhor page failed " + c2422f22.m4613b(), m1988a2);
                th = m1988a2;
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str5 = (String) m7903z;
            if (str5 != null) {
                Map m4648c = AbstractC2436g2.m4648c(str5);
                if (!m4648c.isEmpty()) {
                    int size5 = m4648c.size();
                    if (m11268t2 == null || m11268t2.intValue() <= 0 || size5 <= 0) {
                        num = m11268t2;
                        d8 = 1.0d;
                    } else {
                        double min = Math.min(size5, m11268t2.intValue());
                        int max = Math.max(size5, m11268t2.intValue());
                        num = m11268t2;
                        d8 = ((min / max) * 0.55d) + 0.45d;
                    }
                    c0917p = new C0917p(c2422f22, m4648c, Double.valueOf(doubleValue * d8));
                    if (c0917p == null) {
                        arrayList7.add(c0917p);
                    }
                    c6491a = this;
                    m11268t2 = num;
                }
            }
            num = m11268t2;
            c0917p = null;
            if (c0917p == null) {
            }
            c6491a = this;
            m11268t2 = num;
        }
        Iterator it3 = arrayList7.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                double doubleValue2 = ((Number) ((C0917p) next).m1990a()).doubleValue();
                do {
                    Object next2 = it3.next();
                    double doubleValue3 = ((Number) ((C0917p) next2).m1990a()).doubleValue();
                    if (Double.compare(doubleValue2, doubleValue3) < 0) {
                        next = next2;
                        doubleValue2 = doubleValue3;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        C0917p c0917p2 = (C0917p) next;
        if (c0917p2 != null) {
            c2450h2 = new C2450h2(((C2422f2) c0917p2.m1991b()).m4612a(), (Map) c0917p2.m1992c());
        } else {
            if (th != null) {
                throw th;
            }
            c2450h2 = null;
        }
        if (c2450h2 != null) {
            map.put(Integer.valueOf(media.getId()), c2450h2);
            return c2450h2;
        }
        map2.put(Integer.valueOf(media.getId()), Long.valueOf(System.currentTimeMillis()));
        throw new IllegalStateException("AnimeKhor has no entry for this title");
    }

    /* renamed from: f */
    public C2174Mc m11294f(Media media) {
        C11862s c11862s;
        String str;
        Object m7903z;
        Integer valueOf = Integer.valueOf(media.getId());
        Map map = (Map) this.f26216p;
        C2174Mc c2174Mc = (C2174Mc) map.get(valueOf);
        if (c2174Mc != null) {
            return c2174Mc;
        }
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2276j0.get(i9);
            i9++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(arrayList), 3);
        if (m2326l1.isEmpty()) {
            throw new IllegalStateException("UniqueStream needs an AniList title");
        }
        C1157z c1157z = C1157z.f3959m;
        Iterator it = m2326l1.iterator();
        List list = c1157z;
        Throwable th = null;
        do {
            boolean hasNext = it.hasNext();
            c11862s = (C11862s) this.f26215o;
            if (!hasNext) {
                break;
            }
            try {
                String encode = URLEncoder.encode((String) it.next(), StandardCharsets.UTF_8.name());
                AbstractC5444k.m9027g(encode, "encode(...)");
                m7903z = AbstractC4881d.m8084R(c11862s.m19040d(m11305v("https://anime.uniquestream.net/api/v1/search?query=" + encode + "&limit=20")));
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                th = m1988a;
            }
            if (m7903z instanceof C0913l) {
                m7903z = c1157z;
            }
            list = (List) m7903z;
        } while (list.isEmpty());
        if (list.isEmpty()) {
            if (th == null || (str = th.getMessage()) == null) {
                str = "empty search results";
            }
            throw new IllegalStateException(AbstractC5147m.m8443n("UniqueStream has no entry for this title (", str, ")").toString());
        }
        List m2324j1 = AbstractC1147p.m2324j1(list, new C2188Nc(0, m2326l1));
        Integer idMal = media.getIdMal();
        String num = idMal != null ? idMal.toString() : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = AbstractC1147p.m2326l1(m2324j1, 4).iterator();
        loop2: while (it2.hasNext()) {
            try {
                AbstractC1154w.m2361v0(arrayList2, AbstractC4881d.m8085S(c11862s.m19040d(m11305v("https://anime.uniquestream.net/api/v1/series/" + ((C2146Kc) it2.next()).m4282a()))));
            } catch (Throwable th3) {
                AbstractC4759u.m7903z(th3);
            }
            if (num != null && !arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    if (AbstractC5444k.m9023c(((C2160Lc) obj2).m4314c(), num)) {
                        break loop2;
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList2.get(i11);
            i11++;
            if (hashSet.add(((C2160Lc) obj3).m4312a())) {
                arrayList3.add(obj3);
            }
        }
        List m8089W = AbstractC4881d.m8089W(arrayList3, num, m2326l1);
        if (m8089W.isEmpty()) {
            throw new IllegalStateException("UniqueStream has no season for this title");
        }
        List<C2160Lc> list2 = m8089W;
        ArrayList arrayList4 = new ArrayList();
        int i12 = 15;
        for (C2160Lc c2160Lc : list2) {
            if (i12 <= 0) {
                break;
            }
            C0911j m11278L = m11278L(c2160Lc, i12);
            List list3 = (List) m11278L.f3268m;
            int intValue = ((Number) m11278L.f3269n).intValue();
            AbstractC1154w.m2361v0(arrayList4, list3);
            i12 -= intValue;
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList4.size();
        while (i8 < size4) {
            Object obj4 = arrayList4.get(i8);
            i8++;
            if (hashSet2.add(Integer.valueOf(((C2104Hc) obj4).m4251a()))) {
                arrayList5.add(obj4);
            }
        }
        if (!arrayList5.isEmpty()) {
            map.put(Integer.valueOf(media.getId()), new C2174Mc(list2, arrayList5));
        }
        return new C2174Mc(list2, arrayList5);
    }

    /* renamed from: g */
    public void m11295g() {
        switch (this.f26213m) {
            case 4:
                ((ArrayList) this.f26215o).clear();
                this.f26216p = (C1351G) this.f26214n;
                ((C1351G) this.f26214n).m2853N();
                break;
            default:
                SharedPreferences.Editor edit = ((SharedPreferences) this.f26215o).edit();
                String str = (String) this.f26214n;
                SharedPreferences.Editor remove = edit.remove(str);
                if (AbstractC5444k.m9023c(str, "anilist_token_v2")) {
                    remove.remove("anilist_token");
                }
                remove.apply();
                break;
        }
    }

    @Override // p225a2.InterfaceC5898v, p225a2.InterfaceC5883g
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C6823b mo254d() {
        return new C6823b((C12470D) this.f26215o, (String) this.f26216p, (C6494c) this.f26214n);
    }

    @Override // p225a2.InterfaceC5898v
    /* renamed from: i */
    public InterfaceC5898v mo6016i(Map map) {
        ((C6494c) this.f26214n).m11313a(map);
        return this;
    }

    /* renamed from: j */
    public InterfaceC10997t m11297j(C10994q c10994q) {
        AbstractC11002y m11276J;
        int m9268M = AbstractC5617G.m9268M(c10994q.f46721n, c10994q.f46722o);
        Executor executor = (Executor) this.f26215o;
        C6319e c6319e = (C6319e) this.f26214n;
        String str = c10994q.f46725r;
        Uri uri = c10994q.f46721n;
        if (m9268M != 0 && m9268M != 1 && m9268M != 2) {
            if (m9268M != 4) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(m9268M, "Unsupported type: "));
            }
            C1300c c1300c = new C1300c();
            c1300c.m2685f(uri);
            c1300c.m2681b(str);
            C4662M m2680a = c1300c.m2680a();
            C10992o c10992o = c10994q.f46727t;
            return new C11000w(m2680a, c6319e, executor, c10992o != null ? c10992o.f46716m : 0L, c10992o != null ? c10992o.f46717n : -1L);
        }
        SparseArray sparseArray = (SparseArray) this.f26216p;
        if (AbstractC5617G.m9302k(sparseArray, m9268M)) {
            m11276J = (AbstractC11002y) sparseArray.get(m9268M);
        } else {
            try {
                m11276J = m11276J(m9268M, c6319e);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException(AbstractC10303E.m16467u(m9268M, "Module missing for content type "), e3);
            }
        }
        C1300c c1300c2 = new C1300c();
        c1300c2.m2685f(uri);
        c1300c2.m2684e(c10994q.f46723p);
        c1300c2.m2681b(str);
        C4662M m2680a2 = c1300c2.m2680a();
        C10993p c10993p = c10994q.f46728u;
        if (c10993p != null) {
            m11276J.mo15866d(c10993p.f46718m).mo15864b(c10993p.f46719n);
        }
        return m11276J.mo15865c(executor).mo15863a(m2680a2);
    }

    /* renamed from: l */
    public String m11298l(String str) {
        int i8 = 0;
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{':'}, 0, 6);
        if (m12369r1.size() == 3 && AbstractC5444k.m9023c(m12369r1.get(0), "s")) {
            i8 = 1;
        }
        if (m12369r1.size() != i8 + 2) {
            throw new IllegalArgumentException("Invalid encrypted token");
        }
        byte[] decode = Base64.decode((String) m12369r1.get(i8), 2);
        byte[] decode2 = Base64.decode((String) m12369r1.get(1 + i8), 2);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (i8 != 0 || Build.VERSION.SDK_INT < 23) ? m11288Y() : m11258E(), new GCMParameterSpec(128, decode));
        cipher.updateAAD((byte[]) this.f26216p);
        byte[] doFinal = cipher.doFinal(decode2);
        AbstractC5444k.m9027g(doFinal, "doFinal(...)");
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        return new String(doFinal, charset);
    }

    @Override // p372q4.InterfaceC10703e
    /* renamed from: m */
    public boolean mo11299m() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f26214n;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean m11300p(C0287d c0287d, boolean z8) {
        boolean z9;
        boolean z10;
        C0292i c0292i = (C0292i) this.f26215o;
        if (c0292i.mo679a((C10833m) c0287d.f935b, (InterfaceC1041r) this.f26214n, c0287d, z8)) {
            C5707d c5707d = c0292i.f952a;
            int i8 = c5707d.f22632o;
            if (i8 > 0) {
                Object[] objArr = c5707d.f22630m;
                int i9 = 0;
                z9 = false;
                do {
                    z9 = ((C0291h) objArr[i9]).m683h(c0287d, z8) || z9;
                    i9++;
                } while (i9 < i8);
            } else {
                z9 = false;
            }
            int i10 = c5707d.f22632o;
            if (i10 > 0) {
                Object[] objArr2 = c5707d.f22630m;
                int i11 = 0;
                z10 = false;
                do {
                    z10 = ((C0291h) objArr2[i11]).m682g(c0287d) || z10;
                    i11++;
                } while (i11 < i10);
            } else {
                z10 = false;
            }
            c0292i.mo680c(c0287d);
            if (z10 || z9) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public void m11301q(Object obj) {
        ((ArrayList) this.f26215o).add(this.f26216p);
        this.f26216p = obj;
    }

    /* renamed from: r */
    public String m11302r(String str, SecretKey secretKey, boolean z8) {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKey);
        cipher.updateAAD((byte[]) this.f26216p);
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = str.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] doFinal = cipher.doFinal(bytes);
        return (z8 ? "s:" : "") + Base64.encodeToString(cipher.getIV(), 2) + ":" + Base64.encodeToString(doFinal, 2);
    }

    /* renamed from: s */
    public Object m11303s(C1497g c1497g, AbstractC3097c abstractC3097c) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(abstractC3097c));
        c7691l.m13310u();
        C0937j m19710b = ((C12470D) this.f26214n).m19710b(c1497g);
        c7691l.m13312w(new C2465i3(m19710b, 1));
        m19710b.m2009e(new C2770w(c7691l, 15, c1497g));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    @Override // p372q4.InterfaceC10703e
    public void shutdown() {
        ((ConnectivityManager) this.f26214n).unregisterNetworkCallback((C3073v0) this.f26216p);
    }

    public String toString() {
        switch (this.f26213m) {
            case 23:
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f26214n;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                String str = (String) this.f26215o;
                if (str != null) {
                    sb.append(" action=");
                    sb.append(str);
                }
                String str2 = (String) this.f26216p;
                if (str2 != null) {
                    sb.append(" mimetype=");
                    sb.append(str2);
                }
                sb.append(" }");
                String sb2 = sb.toString();
                AbstractC5444k.m9027g(sb2, "sb.toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public Object m11304u() {
        long id = Thread.currentThread().getId();
        if (id == AbstractC5125b.f20659a) {
            return this.f26216p;
        }
        C6933f c6933f = (C6933f) ((AtomicReference) this.f26214n).get();
        int m12227a = c6933f.m12227a(id);
        if (m12227a >= 0) {
            return c6933f.f27773c[m12227a];
        }
        return null;
    }

    /* renamed from: v */
    public String m11305v(String str) {
        C12476J m2010f;
        switch (this.f26213m) {
            case 5:
                C12472F c12472f = new C12472F();
                c12472f.m19719i(str);
                c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
                c12472f.m19715e("Referer", "https://animekhor.org/");
                c12472f.m19714d();
                m2010f = ((C12470D) this.f26214n).m19710b(c12472f.m19712b()).m2010f();
                try {
                    if (m2010f.m19739e()) {
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m == null) {
                            m19744m = "";
                        }
                        m2010f.close();
                        return m19744m;
                    }
                    throw new IllegalStateException(("AnimeKhor HTTP " + m2010f.f52603p + " for " + str).toString());
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            default:
                C12472F c12472f2 = new C12472F();
                c12472f2.m19719i(str);
                c12472f2.m19715e("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36");
                c12472f2.m19715e("Accept", "application/json, */*");
                c12472f2.m19714d();
                m2010f = ((C12470D) this.f26214n).m19710b(c12472f2.m19712b()).m2010f();
                try {
                    AbstractC12477K abstractC12477K2 = m2010f.f52606s;
                    String m19744m2 = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                    if (m19744m2 == null) {
                        m19744m2 = "";
                    }
                    if (m2010f.m19739e()) {
                        m2010f.close();
                        return m19744m2;
                    }
                    throw new IllegalStateException(("UniqueStream HTTP " + m2010f.f52603p).toString());
                } finally {
                }
        }
    }

    /* renamed from: w */
    public InterfaceC10545u m11306w() {
        return ((C10740b) this.f26216p).f45700m.f45698c;
    }

    /* renamed from: x */
    public Object m11307x() {
        return this.f26216p;
    }

    /* renamed from: y */
    public InterfaceC6447b m11308y() {
        return ((C10740b) this.f26216p).f45700m.f45696a;
    }

    @Override // p198X0.InterfaceC5609c
    /* renamed from: z */
    public C5608b mo9000z() {
        LocaleList localeList;
        int size;
        Locale locale;
        localeList = LocaleList.getDefault();
        synchronized (((C2792A) this.f26216p)) {
            try {
                C5608b c5608b = (C5608b) this.f26215o;
                if (c5608b != null && localeList == ((LocaleList) this.f26214n)) {
                    return c5608b;
                }
                size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i8 = 0; i8 < size; i8++) {
                    locale = localeList.get(i8);
                    arrayList.add(new C5607a(locale));
                }
                C5608b c5608b2 = new C5608b(arrayList);
                this.f26214n = localeList;
                this.f26215o = c5608b2;
                return c5608b2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C6491A(Context context, String str) {
        this.f26213m = 24;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "slotKey");
        this.f26214n = str;
        this.f26215o = context.getSharedPreferences("miruro_auth", 0);
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = str.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        this.f26216p = bytes;
    }

    public C6491A(WorkDatabase_Impl workDatabase_Impl) {
        this.f26213m = 0;
        this.f26214n = workDatabase_Impl;
        this.f26215o = new C6493b(workDatabase_Impl, 6);
        this.f26216p = new C6501j(workDatabase_Impl, 20);
    }

    public C6491A(C12470D c12470d, int i8) {
        this.f26213m = i8;
        switch (i8) {
            case 16:
                this.f26215o = c12470d;
                this.f26214n = new C6494c();
                break;
            default:
                this.f26214n = c12470d;
                Map synchronizedMap = DesugarCollections.synchronizedMap(new C2093H1(64, 2));
                AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
                this.f26215o = synchronizedMap;
                Map synchronizedMap2 = DesugarCollections.synchronizedMap(new C2093H1(128, 2));
                AbstractC5444k.m9027g(synchronizedMap2, "synchronizedMap(...)");
                this.f26216p = synchronizedMap2;
                break;
        }
    }

    public C6491A(C6208c0 c6208c0, InterfaceC6204a0 interfaceC6204a0, AbstractC2997b abstractC2997b) {
        this.f26213m = 9;
        AbstractC5444k.m9028h(c6208c0, "store");
        AbstractC5444k.m9028h(abstractC2997b, "extras");
        this.f26214n = c6208c0;
        this.f26215o = interfaceC6204a0;
        this.f26216p = abstractC2997b;
    }

    public C6491A(C12470D c12470d, C11862s c11862s) {
        this.f26213m = 8;
        this.f26214n = c12470d;
        this.f26215o = c11862s;
        Map synchronizedMap = DesugarCollections.synchronizedMap(new C2300W2(64, 0.75f, true, 1));
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
        this.f26216p = synchronizedMap;
    }

    public C6491A(C1633q c1633q) {
        this.f26213m = 7;
        this.f26214n = c1633q;
        this.f26215o = new LinkedHashMap();
    }

    public C6491A(InterfaceC1041r interfaceC1041r) {
        this.f26213m = 1;
        this.f26214n = interfaceC1041r;
        this.f26215o = new C0292i(0);
        C10840t c10840t = new C10840t();
        c10840t.f46087a = AbstractC10815F.f46021a;
        c10840t.f46088b = AbstractC10832l.f46055a;
        c10840t.f46089c = AbstractC10901a.f46492c;
        c10840t.m17436c(AbstractC10815F.m17367f(10));
        this.f26216p = c10840t;
    }

    public C6491A(Intent intent) {
        this.f26213m = 23;
        Uri data = intent.getData();
        String action = intent.getAction();
        String type = intent.getType();
        this.f26214n = data;
        this.f26215o = action;
        this.f26216p = type;
    }

    public C6491A(View view) {
        this.f26213m = 12;
        this.f26214n = view;
        this.f26215o = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0020b(22, this));
        this.f26216p = new C0307x(view);
    }

    public C6491A(C6319e c6319e, Executor executor) {
        this.f26213m = 21;
        this.f26214n = c6319e;
        this.f26215o = executor;
        this.f26216p = new SparseArray();
    }

    public C6491A(C10740b c10740b) {
        this.f26213m = 19;
        this.f26216p = c10740b;
        this.f26214n = new C0307x(20, this);
    }

    public C6491A(Runnable runnable) {
        this.f26213m = 20;
        this.f26215o = new CopyOnWriteArrayList();
        this.f26216p = new HashMap();
        this.f26214n = runnable;
    }

    public C6491A(ConnectivityManager connectivityManager, ComponentCallbacks2C11545k componentCallbacks2C11545k) {
        this.f26213m = 18;
        this.f26214n = connectivityManager;
        this.f26215o = componentCallbacks2C11545k;
        C3073v0 c3073v0 = new C3073v0(2, this);
        this.f26216p = c3073v0;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), c3073v0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6491A(C7070l c7070l, String str, InterfaceC5040a interfaceC5040a) {
        this.f26213m = 17;
        this.f26214n = c7070l;
        this.f26215o = str;
        this.f26216p = (AbstractC5445l) interfaceC5040a;
    }

    public C6491A(C6502k c6502k, C0027a c0027a, C0533e c0533e, Set set) {
        this.f26213m = 2;
        this.f26214n = c0027a;
        this.f26215o = c6502k;
        this.f26216p = c0533e;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m11280N(str, 0, str.length(), 1, true, new C0548t(str, false));
        }
    }

    public C6491A(C1351G c1351g) {
        this.f26213m = 4;
        this.f26214n = c1351g;
        this.f26215o = new ArrayList();
        this.f26216p = c1351g;
    }

    public C6491A(int i8) {
        this.f26213m = i8;
        switch (i8) {
            case 11:
                this.f26214n = new AtomicReference(AbstractC6929b.f27767b);
                this.f26215o = new Object();
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                this.f26216p = new C2792A(16);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                this.f26214n = new WeakHashMap();
                this.f26215o = new WeakHashMap();
                this.f26216p = new WeakHashMap();
                break;
            case 22:
                this.f26214n = C12153M1.f51266u;
                this.f26215o = new ConcurrentHashMap();
                this.f26216p = new ConcurrentHashMap();
                break;
            default:
                this.f26214n = new C1493c(16);
                C4641b c4641b = new C4641b();
                c4641b.f18000a = AbstractC4640a.f17998a;
                c4641b.f18001b = AbstractC4640a.f17999b;
                c4641b.f18002c = 0;
                this.f26215o = c4641b;
                this.f26216p = new C2792A(16);
                break;
        }
    }
}
