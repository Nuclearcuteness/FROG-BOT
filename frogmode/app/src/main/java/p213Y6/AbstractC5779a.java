package p213Y6;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Trace;
import android.system.Os;
import android.util.Log;
import android.view.View;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import androidx.lifecycle.InterfaceC6230w;
import com.frogmode.skeleton.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import p004A3.C0111C;
import p004A3.C0113E;
import p004A3.C0115G;
import p004A3.C0118J;
import p004A3.C0119K;
import p004A3.C0120L;
import p004A3.C0121M;
import p004A3.C0122N;
import p004A3.C0123O;
import p004A3.C0124P;
import p004A3.C0125Q;
import p004A3.C0126S;
import p004A3.C0127a;
import p004A3.C0135i;
import p004A3.C0148v;
import p004A3.C0149w;
import p004A3.C0150x;
import p004A3.C0151y;
import p008B.AbstractC0203L;
import p008B.C0218a;
import p008B.C0227e0;
import p008B.C0259u0;
import p013B4.C0359u;
import p016B7.AbstractC0387c;
import p019C1.AbstractC0437g;
import p019C1.C0433c;
import p022C4.C0462b;
import p022C4.EnumC0461a;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p043F.C0949E;
import p043F.C0962a;
import p043F.C0966e;
import p043F.C0977p;
import p044F0.InterfaceC0996I;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1126H;
import p050F6.C1127I;
import p050F6.C1144m;
import p053G0.C1183h;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.InterfaceC1396n;
import p062H0.InterfaceC1409t0;
import p070I0.AbstractC1652w0;
import p070I0.C1554K;
import p073I3.C1762h;
import p073I3.InterfaceC1761g;
import p081J3.InterfaceC1905d;
import p096L0.AbstractC2779f;
import p096L0.C2774a;
import p097L1.AbstractC2789f;
import p100L4.C2880c2;
import p100L4.EnumC2944v;
import p106M1.C2996a;
import p109M4.AbstractC3054m;
import p109M4.C3068t;
import p109M4.C3070u;
import p109M4.C3072v;
import p114N1.AbstractC3166b;
import p116N3.AbstractC3169a;
import p121O0.C3223k;
import p121O0.C3228p;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p136P7.C3588j;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p206Y.C5707d;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p247c4.C6502k;
import p259d7.AbstractC6904o;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p268f0.C7066h;
import p295i0.AbstractC7737p;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.InterfaceC7738q;
import p307j1.C8911w;
import p316k1.AbstractC8970b;
import p322k7.C9528m0;
import p329l5.C9631E6;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p359p0.C10525d0;
import p359p0.C10548x;
import p384s.AbstractC10819J;
import p384s.C10818I;
import p392t.AbstractC10901a;
import p399u.AbstractC11181e0;
import p407v.AbstractC11324A0;
import p407v.AbstractC11344K0;
import p407v.AbstractC11365d;
import p407v.C11362b0;
import p407v.C11368e0;
import p407v.C11400u0;
import p407v.C11405x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p432y.EnumC11999d0;
import p441z.AbstractC12290m;
import p441z.C12280c;
import p441z.C12286i;
import p442z0.AbstractC12295c;
import p445z3.AbstractC12377S;
import p445z3.AbstractC12403y;
import p445z3.C12360A;
import p445z3.C12361B;
import p445z3.C12363D;
import p445z3.C12366G;
import p445z3.C12378T;
import p445z3.C12391m;
import p445z3.C12392n;
import p445z3.C12393o;
import p445z3.C12394p;
import p445z3.C12401w;

/* renamed from: Y6.a */
/* loaded from: classes.dex */
public abstract class AbstractC5779a {

    /* renamed from: a */
    public static long f22891a;

    /* renamed from: b */
    public static Method f22892b;

    /* renamed from: c */
    public static Method f22893c;

    /* renamed from: d */
    public static Method f22894d;

    /* renamed from: e */
    public static C11428g f22895e;

    /* renamed from: f */
    public static C11428g f22896f;

    /* renamed from: A */
    public static final C0259u0 m9560A(InterfaceC0996I interfaceC0996I) {
        Object mo2102h = interfaceC0996I.mo2102h();
        if (mo2102h instanceof C0259u0) {
            return (C0259u0) mo2102h;
        }
        return null;
    }

    /* renamed from: B */
    public static final float m9561B(C0259u0 c0259u0) {
        if (c0259u0 != null) {
            return c0259u0.f864a;
        }
        return 0.0f;
    }

    /* renamed from: C */
    public static void m9562C(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* renamed from: D */
    public static boolean m9563D() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC3169a.m5549c();
        }
        try {
            if (f22892b == null) {
                f22891a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f22892b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f22892b.invoke(null, Long.valueOf(f22891a))).booleanValue();
        } catch (Exception e3) {
            m9562C("isTagEnabled", e3);
            return false;
        }
    }

    /* renamed from: E */
    public static final boolean m9564E(Context context) {
        Configuration configuration = context.getApplicationContext().getResources().getConfiguration();
        return m9575S(configuration.uiMode & 15, configuration.screenWidthDp, C0462b.m1163a(m9568K(context), ((Boolean) ((C9528m0) C2880c2.f10097D1.f40064m).getValue()).booleanValue()), (EnumC2944v) ((C9528m0) C2880c2.f10087B1.f40064m).getValue()) != null;
    }

    /* renamed from: F */
    public static C3068t m9565F(BufferedReader bufferedReader, int i8) {
        Object m7903z;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return null;
            }
            if (!AbstractC7049p.m12354c1(readLine)) {
                try {
                    AbstractC11857n abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(AbstractC3054m.f11005a.m19040d(readLine)).get("timestampUtc");
                    m7903z = abstractC11857n != null ? AbstractC11858o.m19054k(abstractC11857n).mo19035a() : null;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                String str = (String) (m7903z instanceof C0913l ? null : m7903z);
                if (str != null) {
                    return new C3068t(str, i8, readLine);
                }
            }
        }
    }

    /* renamed from: I */
    public static C0962a m9566I(C0966e c0966e, EnumC11999d0 enumC11999d0, C5155q c5155q, int i8) {
        boolean z8 = (((i8 & 14) ^ 6) > 4 && c5155q.m8520g(c0966e)) || (i8 & 6) == 4;
        Object m8497O = c5155q.m8497O();
        if (z8 || m8497O == C5145l.f20694a) {
            m8497O = new C0962a(c0966e, enumC11999d0);
            c5155q.m8525i0(m8497O);
        }
        return (C0962a) m8497O;
    }

    /* renamed from: J */
    public static final boolean m9567J(String str) {
        AbstractC5444k.m9028h(str, "method");
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0462b m9568K(Context context) {
        Object m7903z;
        Context applicationContext;
        PackageManager packageManager;
        UiModeManager uiModeManager;
        boolean z8;
        boolean z9;
        AbstractC5444k.m9028h(context, "context");
        try {
            applicationContext = context.getApplicationContext();
            packageManager = applicationContext.getPackageManager();
            Object systemService = applicationContext.getSystemService("uimode");
            uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
            z8 = false;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!packageManager.hasSystemFeature("android.software.leanback") && !packageManager.hasSystemFeature("android.software.leanback_only")) {
            z9 = false;
            boolean hasSystemFeature = packageManager.hasSystemFeature("android.hardware.type.television");
            if (uiModeManager == null && uiModeManager.getCurrentModeType() == 4) {
                z8 = true;
            }
            m7903z = new C0462b(z9, hasSystemFeature, z8, applicationContext.getResources().getConfiguration().touchscreen == 1, 8);
            if (C0914m.m1988a(m7903z) != null) {
                m7903z = new C0462b(false, false, false, false, 31);
            }
            return (C0462b) m7903z;
        }
        z9 = true;
        boolean hasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.type.television");
        if (uiModeManager == null) {
        }
        m7903z = new C0462b(z9, hasSystemFeature2, z8, applicationContext.getResources().getConfiguration().touchscreen == 1, 8);
        if (C0914m.m1988a(m7903z) != null) {
        }
        return (C0462b) m7903z;
    }

    /* renamed from: L */
    public static int m9569L(double d8) {
        if (Double.isNaN(d8)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d8 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d8 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d8);
    }

    /* renamed from: M */
    public static int m9570M(float f8) {
        if (Float.isNaN(f8)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f8);
    }

    /* renamed from: N */
    public static long m9571N(double d8) {
        if (Double.isNaN(d8)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d8);
    }

    /* renamed from: O */
    public static final void m9572O(View view, InterfaceC1761g interfaceC1761g) {
        AbstractC5444k.m9028h(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, interfaceC1761g);
    }

    /* renamed from: Q */
    public static ArrayList m9573Q(File file, File file2) {
        ArrayList arrayList;
        synchronized (C3072v.f11058e) {
            file.mkdirs();
            file2.mkdirs();
            FileChannel channel = new RandomAccessFile(AbstractC4000l.m7149z0(file, "events.lock"), "rw").getChannel();
            try {
                FileLock lock = channel.lock();
                try {
                    File[] listFiles = file.listFiles();
                    if (listFiles == null) {
                        listFiles = new File[0];
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (File file3 : listFiles) {
                        if (file3.isFile()) {
                            String name = file3.getName();
                            AbstractC5444k.m9027g(name, "getName(...)");
                            if (AbstractC7056w.m12391I0(name, "events-", false) && AbstractC4000l.m7146w0(file3).equals("jsonl")) {
                                arrayList2.add(file3);
                            }
                        }
                    }
                    List<File> m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C3070u(2));
                    arrayList = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                    for (File file4 : m2324j1) {
                        AbstractC5444k.m9025e(file4);
                        String name2 = file4.getName();
                        AbstractC5444k.m9027g(name2, "getName(...)");
                        File m7149z0 = AbstractC4000l.m7149z0(file2, name2);
                        AbstractC4000l.m7144u0(file4, m7149z0);
                        arrayList.add(m7149z0);
                    }
                    AbstractC3487a.m6359z(lock, null);
                    channel.close();
                } finally {
                }
            } finally {
            }
        }
        return arrayList;
    }

    /* renamed from: R */
    public static final boolean m9574R(Context context) {
        AbstractC5444k.m9028h(context, "context");
        return Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    /* renamed from: S */
    public static final EnumC0461a m9575S(int i8, int i9, C0462b c0462b, EnumC2944v enumC2944v) {
        AbstractC5444k.m9028h(c0462b, "signals");
        AbstractC5444k.m9028h(enumC2944v, "preference");
        if (enumC2944v == EnumC2944v.f10635r) {
            return null;
        }
        if (enumC2944v == EnumC2944v.f10634q) {
            return EnumC0461a.f1611m;
        }
        if (i8 == 4) {
            return EnumC0461a.f1612n;
        }
        if (c0462b.f1620c) {
            return EnumC0461a.f1612n;
        }
        if (c0462b.f1618a) {
            return EnumC0461a.f1613o;
        }
        if (c0462b.f1619b) {
            return EnumC0461a.f1614p;
        }
        if (c0462b.f1621d) {
            return EnumC0461a.f1615q;
        }
        if (c0462b.f1622e || i9 < 600) {
            return null;
        }
        return EnumC0461a.f1616r;
    }

    /* renamed from: T */
    public static final void m9576T(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: U */
    public static final void m9577U(String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: V */
    public static final void m9578V(String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: W */
    public static final C0911j m9579W(Object obj, Object obj2) {
        return new C0911j(obj, obj2);
    }

    /* renamed from: X */
    public static final String m9580X(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        int i8 = 0;
        int i9 = -1;
        if (!AbstractC7049p.m12340O0(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                AbstractC5444k.m9027g(ascii, "toASCII(host)");
                Locale locale = Locale.US;
                AbstractC5444k.m9027g(locale, "US");
                String lowerCase = ascii.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char charAt = lowerCase.charAt(i10);
                    if (AbstractC5444k.m9029i(charAt, 31) <= 0 || AbstractC5444k.m9029i(charAt, 127) >= 0 || AbstractC7049p.m12351Z0(" #%/:?@[\\]", charAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress m9596o = (AbstractC7056w.m12391I0(str, "[", false) && AbstractC7056w.m12383A0(str, "]", false)) ? m9596o(1, str.length() - 1, str) : m9596o(0, str.length(), str);
        if (m9596o == null) {
            return null;
        }
        byte[] address = m9596o.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return m9596o.getHostAddress();
            }
            throw new AssertionError(AbstractC0203L.m508i('\'', "Invalid IPv6 address: '", str));
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < address.length) {
            int i13 = i11;
            while (i13 < 16 && address[i13] == 0 && address[i13 + 1] == 0) {
                i13 += 2;
            }
            int i14 = i13 - i11;
            if (i14 > i12 && i14 >= 4) {
                i9 = i11;
                i12 = i14;
            }
            i11 = i13 + 2;
        }
        C3588j c3588j = new C3588j();
        while (i8 < address.length) {
            if (i8 == i9) {
                c3588j.m6657Z(58);
                i8 += i12;
                if (i8 == 16) {
                    c3588j.m6657Z(58);
                }
            } else {
                if (i8 > 0) {
                    c3588j.m6657Z(58);
                }
                byte b8 = address[i8];
                byte[] bArr = AbstractC0387c.f1313a;
                c3588j.m6660b0(((b8 & 255) << 8) | (address[i8 + 1] & 255));
                i8 += 2;
            }
        }
        return c3588j.mo6583v();
    }

    /* renamed from: Y */
    public static String m9581Y(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    /* renamed from: Z */
    public static final void m9582Z(int i8, int i9) {
        if (i8 <= 0 || i9 <= 0) {
            throw new IllegalArgumentException(AbstractC0203L.m510k(i8, i9, "both minLines ", " and maxLines ", " must be greater than zero").toString());
        }
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "minLines ", " must be less than or equal to maxLines ").toString());
        }
    }

    /* renamed from: a */
    public static final void m9583a(C12391m c12391m, C7066h c7066h, C6928a c6928a, C5155q c5155q, int i8) {
        int i9 = 0;
        c5155q.m8509a0(-1579360880);
        if ((((c5155q.m8524i(c12391m) ? 4 : 2) | i8 | (c5155q.m8524i(c7066h) ? 32 : 16)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC3166b.f11339a.mo8381a(c12391m), AbstractC2789f.f9844a.mo8381a(c12391m), AndroidCompositionLocals_androidKt.f24551e.mo8381a(c12391m)}, AbstractC6929b.m12224b(-52928304, new C0149w(c7066h, i9, c6928a), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0150x(c12391m, c7066h, c6928a, i8, 0);
        }
    }

    /* renamed from: b */
    public static final void m9584b(C12363D c12363d, InterfaceC7738q interfaceC7738q, C7730i c7730i, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, InterfaceC5042c interfaceC5042c5, C5155q c5155q, int i8) {
        int i9;
        InterfaceC7738q interfaceC7738q2;
        InterfaceC5042c interfaceC5042c6;
        InterfaceC5042c interfaceC5042c7;
        InterfaceC5042c interfaceC5042c8;
        InterfaceC5042c interfaceC5042c9;
        C7730i c7730i2;
        C7730i c7730i3;
        c5155q.m8509a0(1840250294);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c12363d) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g("home") ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i9 |= c5155q.m8520g(interfaceC7738q2) ? 256 : 128;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        int i10 = i9 | 27648;
        if ((196608 & i8) == 0) {
            interfaceC5042c6 = interfaceC5042c;
            i10 |= c5155q.m8524i(interfaceC5042c6) ? 131072 : 65536;
        } else {
            interfaceC5042c6 = interfaceC5042c;
        }
        if ((1572864 & i8) == 0) {
            interfaceC5042c7 = interfaceC5042c2;
            i10 |= c5155q.m8524i(interfaceC5042c7) ? 1048576 : 524288;
        } else {
            interfaceC5042c7 = interfaceC5042c2;
        }
        if ((12582912 & i8) == 0) {
            interfaceC5042c8 = interfaceC5042c3;
            i10 |= c5155q.m8524i(interfaceC5042c8) ? 8388608 : 4194304;
        } else {
            interfaceC5042c8 = interfaceC5042c3;
        }
        if ((100663296 & i8) == 0) {
            interfaceC5042c9 = interfaceC5042c4;
            i10 |= c5155q.m8524i(interfaceC5042c9) ? 67108864 : 33554432;
        } else {
            interfaceC5042c9 = interfaceC5042c4;
        }
        int i11 = i10 | 805306368;
        char c6 = c5155q.m8524i(interfaceC5042c5) ? (char) 4 : (char) 2;
        if ((306783379 & i11) == 306783378 && (c6 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7730i3 = c7730i;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                c7730i2 = C7723b.f31599m;
            } else {
                c5155q.m8500S();
                c7730i2 = c7730i;
            }
            c5155q.m8537r();
            boolean z8 = ((i11 & 112) == 32) | ((i11 & 57344) == 16384) | ((c6 & 14) == 4);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                C12361B c12361b = new C12361B(c12363d.f52219v);
                interfaceC5042c5.mo350c(c12361b);
                m8497O = c12361b.m19577g();
                c5155q.m8525i0(m8497O);
            }
            int i12 = i11 & 8078;
            int i13 = i11 >> 3;
            int i14 = (i13 & 234881024) | i12 | (i13 & 57344) | (458752 & i13) | (3670016 & i13) | (29360128 & i13);
            c7730i3 = c7730i2;
            m9585c(c12363d, (C12360A) m8497O, interfaceC7738q2, c7730i3, interfaceC5042c6, interfaceC5042c7, interfaceC5042c8, interfaceC5042c9, c5155q, i14);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0124P(c12363d, interfaceC7738q, c7730i3, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC5042c5, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x03bb A[LOOP:14: B:418:0x03b5->B:420:0x03bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0344  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9585c(C12363D c12363d, C12360A c12360a, InterfaceC7738q interfaceC7738q, C7730i c7730i, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, C5155q c5155q, int i8) {
        int i9;
        InterfaceC6230w interfaceC6230w;
        C5155q c5155q2;
        Object c0111c;
        C0135i c0135i;
        InterfaceC5122Z interfaceC5122Z;
        C5128c0 c5128c0;
        InterfaceC5122Z interfaceC5122Z2;
        C12378T c12378t;
        C0148v c0148v;
        C12391m c12391m;
        C0135i c0135i2;
        Map map;
        InterfaceC5042c interfaceC5042c5;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5113U0 interfaceC5113U0;
        C11400u0 c11400u0;
        Object c0119k;
        Map map2;
        int i10;
        InterfaceC5113U0 interfaceC5113U02;
        InterfaceC5122Z interfaceC5122Z4;
        C0135i c0135i3;
        Activity activity;
        Intent intent;
        int[] intArray;
        Bundle bundle;
        C12360A m19591l;
        C12401w m19575n;
        C1144m c1144m;
        AbstractC12403y abstractC12403y;
        C1144m c1144m2;
        C12360A c12360a2;
        Iterator it;
        Bundle m19648a;
        ArrayList arrayList;
        int length;
        int i11;
        String str;
        AbstractC12403y m19574m;
        C12360A c12360a3;
        boolean z8;
        Bundle bundle2;
        int i12;
        AbstractC12403y m19574m2;
        C12360A c12360a4;
        ArrayList<String> stringArrayList;
        c5155q.m8509a0(-1964664536);
        int i13 = (i8 & 6) == 0 ? (c5155q.m8524i(c12363d) ? 4 : 2) | i8 : i8;
        if ((i8 & 48) == 0) {
            i13 |= c5155q.m8524i(c12360a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i13 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i13 |= c5155q.m8520g(c7730i) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c2) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c3) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c4) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i13 |= c5155q.m8524i(null) ? 67108864 : 33554432;
        }
        int i14 = i13;
        if ((38347923 & i14) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
            }
            c5155q.m8537r();
            InterfaceC6230w interfaceC6230w2 = (InterfaceC6230w) c5155q.m8530l(AbstractC2789f.f9844a);
            InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
            if (m5542a == null) {
                throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
            }
            C6208c0 mo3696g = m5542a.mo3696g();
            c12363d.getClass();
            AbstractC5444k.m9028h(mo3696g, "viewModelStore");
            boolean m9023c = AbstractC5444k.m9023c(c12363d.f52213p, AbstractC8970b.m15038w(mo3696g));
            C1144m c1144m3 = c12363d.f52204g;
            if (!m9023c) {
                if (!c1144m3.isEmpty()) {
                    throw new IllegalStateException("ViewModelStore should be set before setGraph call");
                }
                c12363d.f52213p = AbstractC8970b.m15038w(mo3696g);
            }
            AbstractC5444k.m9028h(c12360a, "graph");
            if (!c1144m3.isEmpty() && c12363d.m19589j() == EnumC6223p.f24876m) {
                throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
            }
            boolean m9023c2 = AbstractC5444k.m9023c(c12363d.f52200c, c12360a);
            C12378T c12378t2 = c12363d.f52219v;
            if (m9023c2) {
                i9 = i14;
                interfaceC6230w = interfaceC6230w2;
                C10818I c10818i = c12360a.f52186v;
                int m17381f = c10818i.m17381f();
                for (int i15 = 0; i15 < m17381f; i15++) {
                    AbstractC12403y abstractC12403y2 = (AbstractC12403y) c10818i.m17382g(i15);
                    C12360A c12360a5 = c12363d.f52200c;
                    AbstractC5444k.m9025e(c12360a5);
                    int m17379d = c12360a5.f52186v.m17379d(i15);
                    C12360A c12360a6 = c12363d.f52200c;
                    AbstractC5444k.m9025e(c12360a6);
                    C10818I c10818i2 = c12360a6.f52186v;
                    if (c10818i2.f46026m) {
                        AbstractC10819J.m17383a(c10818i2);
                    }
                    int m17734a = AbstractC10901a.m17734a(c10818i2.f46029p, m17379d, c10818i2.f46027n);
                    if (m17734a >= 0) {
                        Object[] objArr = c10818i2.f46028o;
                        Object obj = objArr[m17734a];
                        objArr[m17734a] = abstractC12403y2;
                    }
                }
                Iterator it2 = c1144m3.iterator();
                while (it2.hasNext()) {
                    C12391m c12391m2 = (C12391m) it2.next();
                    int i16 = AbstractC12403y.f52354u;
                    C1127I m2291C0 = AbstractC1147p.m2291C0(AbstractC6904o.m12199B0(AbstractC10102f.m16057e0(c12391m2.f52290n)));
                    AbstractC12403y abstractC12403y3 = c12363d.f52200c;
                    AbstractC5444k.m9025e(abstractC12403y3);
                    Iterator it3 = m2291C0.iterator();
                    while (true) {
                        ListIterator listIterator = ((C1126H) it3).f3918m;
                        if (listIterator.hasPrevious()) {
                            AbstractC12403y abstractC12403y4 = (AbstractC12403y) listIterator.previous();
                            if (!AbstractC5444k.m9023c(abstractC12403y4, c12363d.f52200c) || !AbstractC5444k.m9023c(abstractC12403y3, c12360a)) {
                                if (abstractC12403y3 instanceof C12360A) {
                                    C12360A c12360a7 = (C12360A) abstractC12403y3;
                                    abstractC12403y3 = c12360a7.m19574m(abstractC12403y4.f52360r, c12360a7, false, null);
                                    AbstractC5444k.m9025e(abstractC12403y3);
                                }
                            }
                        }
                    }
                    AbstractC5444k.m9028h(abstractC12403y3, "<set-?>");
                    c12391m2.f52290n = abstractC12403y3;
                }
            } else {
                C12360A c12360a8 = c12363d.f52200c;
                LinkedHashMap linkedHashMap = c12363d.f52220w;
                if (c12360a8 != null) {
                    ArrayList arrayList2 = new ArrayList(c12363d.f52210m.keySet());
                    int size = arrayList2.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj2 = arrayList2.get(i17);
                        int i18 = i17 + 1;
                        int i19 = size;
                        Integer num = (Integer) obj2;
                        AbstractC5444k.m9027g(num, "id");
                        int intValue = num.intValue();
                        for (Iterator it4 = linkedHashMap.values().iterator(); it4.hasNext(); it4 = it4) {
                            ((C12393o) it4.next()).f52308d = true;
                            i14 = i14;
                        }
                        int i20 = i14;
                        boolean m19600w = c12363d.m19600w(intValue, null, AbstractC10108l.m16134m0(C12394p.f52313o));
                        Iterator it5 = linkedHashMap.values().iterator();
                        while (it5.hasNext()) {
                            ((C12393o) it5.next()).f52308d = false;
                            it5 = it5;
                            m19600w = m19600w;
                        }
                        if (m19600w) {
                            c12363d.m19596r(intValue, true, false);
                        }
                        i17 = i18;
                        size = i19;
                        i14 = i20;
                    }
                    i9 = i14;
                    c12363d.m19596r(c12360a8.f52360r, true, false);
                } else {
                    i9 = i14;
                }
                c12363d.f52200c = c12360a;
                Bundle bundle3 = c12363d.f52201d;
                if (bundle3 != null && (stringArrayList = bundle3.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
                    int size2 = stringArrayList.size();
                    int i21 = 0;
                    while (i21 < size2) {
                        String str2 = stringArrayList.get(i21);
                        i21++;
                        String str3 = str2;
                        AbstractC5444k.m9027g(str3, "name");
                        c12378t2.m19620b(str3);
                        bundle3.getBundle(str3);
                        stringArrayList = stringArrayList;
                    }
                }
                Parcelable[] parcelableArr = c12363d.f52202e;
                Context context = c12363d.f52198a;
                if (parcelableArr != null) {
                    int length2 = parcelableArr.length;
                    int i22 = 0;
                    while (i22 < length2) {
                        Parcelable[] parcelableArr2 = parcelableArr;
                        Parcelable parcelable = parcelableArr2[i22];
                        int i23 = length2;
                        AbstractC5444k.m9026f(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        C12392n c12392n = (C12392n) parcelable;
                        int i24 = c12392n.f52302n;
                        AbstractC12403y m19584d = c12363d.m19584d(i24, null);
                        if (m19584d == null) {
                            int i25 = AbstractC12403y.f52354u;
                            StringBuilder m8452w = AbstractC5147m.m8452w("Restoring the Navigation back stack failed: destination ", AbstractC10102f.m16055c0(context, i24), " cannot be found from the current destination ");
                            m8452w.append(c12363d.m19587h());
                            throw new IllegalStateException(m8452w.toString());
                        }
                        C12391m m19633a = c12392n.m19633a(context, m19584d, c12363d.m19589j(), c12363d.f52213p);
                        AbstractC12377S m19620b = c12378t2.m19620b(m19584d.f52355m);
                        Object obj3 = linkedHashMap.get(m19620b);
                        if (obj3 == null) {
                            obj3 = new C12393o(c12363d, m19620b);
                            linkedHashMap.put(m19620b, obj3);
                        }
                        c1144m3.addLast(m19633a);
                        ((C12393o) obj3).m19634a(m19633a);
                        C12360A c12360a9 = m19633a.f52290n.f52356n;
                        if (c12360a9 != null) {
                            c12363d.m19592m(m19633a, c12363d.m19585f(c12360a9.f52360r));
                        }
                        i22++;
                        parcelableArr = parcelableArr2;
                        length2 = i23;
                    }
                    c12363d.m19603z();
                    c12363d.f52202e = null;
                }
                Collection values = AbstractC1125G.m2233l0(c12378t2.f52266a).values();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : values) {
                    if (!((AbstractC12377S) obj4).f52264b) {
                        arrayList3.add(obj4);
                    }
                }
                int size3 = arrayList3.size();
                int i26 = 0;
                while (i26 < size3) {
                    Object obj5 = arrayList3.get(i26);
                    i26++;
                    AbstractC12377S abstractC12377S = (AbstractC12377S) obj5;
                    Object obj6 = linkedHashMap.get(abstractC12377S);
                    if (obj6 == null) {
                        obj6 = new C12393o(c12363d, abstractC12377S);
                        linkedHashMap.put(abstractC12377S, obj6);
                    }
                    abstractC12377S.getClass();
                    abstractC12377S.f52263a = (C12393o) obj6;
                    abstractC12377S.f52264b = true;
                }
                if (c12363d.f52200c == null || !c1144m3.isEmpty()) {
                    interfaceC6230w = interfaceC6230w2;
                    c12363d.m19582b();
                } else {
                    if (c12363d.f52203f || (activity = c12363d.f52199b) == null || (intent = activity.getIntent()) == null) {
                        interfaceC6230w = interfaceC6230w2;
                    } else {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            try {
                                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                            } catch (Exception e3) {
                                Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e3);
                            }
                            ArrayList parcelableArrayList = extras == null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
                            Bundle bundle4 = new Bundle();
                            ArrayList arrayList4 = parcelableArrayList;
                            bundle = extras == null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                            if (bundle != null) {
                                bundle4.putAll(bundle);
                            }
                            if ((intArray != null || intArray.length == 0) && (m19575n = (m19591l = c12363d.m19591l(c1144m3)).m19575n(new C6491A(intent), true, m19591l)) != null) {
                                AbstractC12403y abstractC12403y5 = m19575n.f52347m;
                                abstractC12403y5.getClass();
                                c1144m = new C1144m();
                                abstractC12403y = abstractC12403y5;
                                c1144m2 = c1144m3;
                                while (true) {
                                    c12360a2 = abstractC12403y.f52356n;
                                    interfaceC6230w = interfaceC6230w2;
                                    if (c12360a2 != null || c12360a2.f52187w != abstractC12403y.f52360r) {
                                        c1144m.addFirst(abstractC12403y);
                                    }
                                    if (AbstractC5444k.m9023c(c12360a2, null) && c12360a2 != null) {
                                        abstractC12403y = c12360a2;
                                        interfaceC6230w2 = interfaceC6230w;
                                    }
                                }
                                List m2332r1 = AbstractC1147p.m2332r1(c1144m);
                                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(m2332r1, 10));
                                it = m2332r1.iterator();
                                while (it.hasNext()) {
                                    arrayList5.add(Integer.valueOf(((AbstractC12403y) it.next()).f52360r));
                                }
                                intArray = AbstractC1147p.m2331q1(arrayList5);
                                m19648a = abstractC12403y5.m19648a(m19575n.f52348n);
                                if (m19648a != null) {
                                    bundle4.putAll(m19648a);
                                }
                                arrayList = null;
                            } else {
                                interfaceC6230w = interfaceC6230w2;
                                c1144m2 = c1144m3;
                                arrayList = arrayList4;
                            }
                            if (intArray != null && intArray.length != 0) {
                                C12360A c12360a10 = c12363d.f52200c;
                                length = intArray.length;
                                i11 = 0;
                                while (true) {
                                    if (i11 < length) {
                                        str = null;
                                        break;
                                    }
                                    int i27 = intArray[i11];
                                    if (i11 == 0) {
                                        C12360A c12360a11 = c12363d.f52200c;
                                        AbstractC5444k.m9025e(c12360a11);
                                        m19574m2 = c12360a11.f52360r == i27 ? c12363d.f52200c : null;
                                        i12 = length;
                                    } else {
                                        AbstractC5444k.m9025e(c12360a10);
                                        i12 = length;
                                        m19574m2 = c12360a10.m19574m(i27, c12360a10, false, null);
                                    }
                                    if (m19574m2 == null) {
                                        int i28 = AbstractC12403y.f52354u;
                                        str = AbstractC10102f.m16055c0(context, i27);
                                        break;
                                    }
                                    if (i11 != intArray.length - 1 && (m19574m2 instanceof C12360A)) {
                                        while (true) {
                                            c12360a4 = (C12360A) m19574m2;
                                            AbstractC5444k.m9025e(c12360a4);
                                            if (!(c12360a4.m19574m(c12360a4.f52187w, c12360a4, false, null) instanceof C12360A)) {
                                                break;
                                            } else {
                                                m19574m2 = c12360a4.m19574m(c12360a4.f52187w, c12360a4, false, null);
                                            }
                                        }
                                        c12360a10 = c12360a4;
                                    }
                                    i11++;
                                    length = i12;
                                }
                                if (str == null) {
                                    Log.i("NavController", "Could not find destination " + str + " in the navigation graph, ignoring the deep link from " + intent);
                                } else {
                                    bundle4.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                    int length3 = intArray.length;
                                    Bundle[] bundleArr = new Bundle[length3];
                                    for (int i29 = 0; i29 < length3; i29++) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putAll(bundle4);
                                        if (arrayList != null && (bundle2 = (Bundle) arrayList.get(i29)) != null) {
                                            bundle5.putAll(bundle2);
                                        }
                                        bundleArr[i29] = bundle5;
                                    }
                                    int flags = intent.getFlags();
                                    int i30 = 268435456 & flags;
                                    if (i30 != 0 && (flags & 32768) == 0) {
                                        intent.addFlags(32768);
                                        C8911w m14857b = C8911w.m14857b(context);
                                        m14857b.m14858a(intent);
                                        m14857b.m14859h();
                                        activity.finish();
                                        activity.overridePendingTransition(0, 0);
                                    } else if (i30 != 0) {
                                        if (c1144m2.isEmpty()) {
                                            z8 = true;
                                        } else {
                                            C12360A c12360a12 = c12363d.f52200c;
                                            AbstractC5444k.m9025e(c12360a12);
                                            z8 = true;
                                            c12363d.m19596r(c12360a12.f52360r, true, false);
                                        }
                                        int i31 = 0;
                                        while (i31 < intArray.length) {
                                            int i32 = intArray[i31];
                                            int i33 = i31 + 1;
                                            Bundle bundle6 = bundleArr[i31];
                                            AbstractC12403y m19584d2 = c12363d.m19584d(i32, null);
                                            if (m19584d2 == null) {
                                                int i34 = AbstractC12403y.f52354u;
                                                StringBuilder m8452w2 = AbstractC5147m.m8452w("Deep Linking failed: destination ", AbstractC10102f.m16055c0(context, i32), " cannot be found from the current destination ");
                                                m8452w2.append(c12363d.m19587h());
                                                throw new IllegalStateException(m8452w2.toString());
                                            }
                                            c12363d.m19594o(m19584d2, bundle6, AbstractC10108l.m16134m0(new C9631E6(m19584d2, 28, c12363d)));
                                            i31 = i33;
                                            z8 = true;
                                        }
                                        c12363d.f52203f = z8;
                                    } else {
                                        C12360A c12360a13 = c12363d.f52200c;
                                        int length4 = intArray.length;
                                        for (int i35 = 0; i35 < length4; i35++) {
                                            int i36 = intArray[i35];
                                            Bundle bundle7 = bundleArr[i35];
                                            if (i35 == 0) {
                                                m19574m = c12363d.f52200c;
                                            } else {
                                                AbstractC5444k.m9025e(c12360a13);
                                                m19574m = c12360a13.m19574m(i36, c12360a13, false, null);
                                            }
                                            if (m19574m == null) {
                                                int i37 = AbstractC12403y.f52354u;
                                                throw new IllegalStateException("Deep Linking failed: destination " + AbstractC10102f.m16055c0(context, i36) + " cannot be found in graph " + c12360a13);
                                            }
                                            if (i35 == intArray.length - 1) {
                                                C12360A c12360a14 = c12363d.f52200c;
                                                AbstractC5444k.m9025e(c12360a14);
                                                c12363d.m19594o(m19574m, bundle7, new C12366G(false, false, c12360a14.f52360r, true, false, 0, 0));
                                            } else if (m19574m instanceof C12360A) {
                                                while (true) {
                                                    c12360a3 = (C12360A) m19574m;
                                                    AbstractC5444k.m9025e(c12360a3);
                                                    if (!(c12360a3.m19574m(c12360a3.f52187w, c12360a3, false, null) instanceof C12360A)) {
                                                        break;
                                                    } else {
                                                        m19574m = c12360a3.m19574m(c12360a3.f52187w, c12360a3, false, null);
                                                    }
                                                }
                                                c12360a13 = c12360a3;
                                            }
                                        }
                                        c12363d.f52203f = true;
                                    }
                                }
                            }
                        }
                        intArray = null;
                        if (extras == null) {
                        }
                        Bundle bundle42 = new Bundle();
                        ArrayList arrayList42 = parcelableArrayList;
                        if (extras == null) {
                        }
                        if (bundle != null) {
                        }
                        if (intArray != null) {
                        }
                        AbstractC12403y abstractC12403y52 = m19575n.f52347m;
                        abstractC12403y52.getClass();
                        c1144m = new C1144m();
                        abstractC12403y = abstractC12403y52;
                        c1144m2 = c1144m3;
                        while (true) {
                            c12360a2 = abstractC12403y.f52356n;
                            interfaceC6230w = interfaceC6230w2;
                            if (c12360a2 != null) {
                            }
                            c1144m.addFirst(abstractC12403y);
                            if (AbstractC5444k.m9023c(c12360a2, null)) {
                                break;
                            }
                            abstractC12403y = c12360a2;
                            interfaceC6230w2 = interfaceC6230w;
                        }
                        List m2332r12 = AbstractC1147p.m2332r1(c1144m);
                        ArrayList arrayList52 = new ArrayList(AbstractC1149r.m2354q0(m2332r12, 10));
                        it = m2332r12.iterator();
                        while (it.hasNext()) {
                        }
                        intArray = AbstractC1147p.m2331q1(arrayList52);
                        m19648a = abstractC12403y52.m19648a(m19575n.f52348n);
                        if (m19648a != null) {
                        }
                        arrayList = null;
                        if (intArray != null) {
                            C12360A c12360a102 = c12363d.f52200c;
                            length = intArray.length;
                            i11 = 0;
                            while (true) {
                                if (i11 < length) {
                                }
                                i11++;
                                length = i12;
                            }
                            if (str == null) {
                            }
                        }
                    }
                    AbstractC12403y abstractC12403y6 = c12363d.f52200c;
                    AbstractC5444k.m9025e(abstractC12403y6);
                    c12363d.m19594o(abstractC12403y6, null, null);
                }
            }
            AbstractC12377S m19620b2 = c12378t2.m19620b("composable");
            C0135i c0135i4 = m19620b2 instanceof C0135i ? (C0135i) m19620b2 : null;
            if (c0135i4 == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C0124P(c12363d, c12360a, interfaceC7738q, c7730i, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, i8, 0);
                    return;
                }
                return;
            }
            c5155q2 = c5155q;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c0135i4.m19616b().f52309e, c5155q2);
            Object m8497O = c5155q2.m8497O();
            Object obj7 = C5145l.f20694a;
            if (m8497O == obj7) {
                m8497O = AbstractC5157r.m8561P(0.0f);
                c5155q2.m8525i0(m8497O);
            }
            C5128c0 c5128c02 = (C5128c0) m8497O;
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == obj7) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O2;
            boolean z9 = ((List) m8606z.getValue()).size() > 1;
            boolean m8520g = c5155q2.m8520g(m8606z) | c5155q2.m8520g(c0135i4);
            Object m8497O3 = c5155q2.m8497O();
            if (m8520g || m8497O3 == obj7) {
                c0135i = c0135i4;
                c0111c = new C0111C(c0135i, m8606z, c5128c02, interfaceC5122Z5, null);
                interfaceC5122Z = m8606z;
                c5128c0 = c5128c02;
                interfaceC5122Z2 = interfaceC5122Z5;
                c5155q2.m8525i0(c0111c);
            } else {
                interfaceC5122Z = m8606z;
                c0111c = m8497O3;
                c0135i = c0135i4;
                c5128c0 = c5128c02;
                interfaceC5122Z2 = interfaceC5122Z5;
            }
            int i38 = 0;
            AbstractC3487a.m6336i(z9, (InterfaceC5044e) c0111c, c5155q2, 0);
            InterfaceC6230w interfaceC6230w3 = interfaceC6230w;
            boolean m8524i = c5155q2.m8524i(c12363d) | c5155q2.m8524i(interfaceC6230w3);
            Object m8497O4 = c5155q2.m8497O();
            if (m8524i || m8497O4 == obj7) {
                m8497O4 = new C0113E(c12363d, i38, interfaceC6230w3);
                c5155q2.m8525i0(m8497O4);
            }
            AbstractC5157r.m8576c(interfaceC6230w3, (InterfaceC5042c) m8497O4, c5155q2);
            C7066h m6321a0 = AbstractC3487a.m6321a0(c5155q2);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c12363d.f52207j, c5155q2);
            Object m8497O5 = c5155q2.m8497O();
            if (m8497O5 == obj7) {
                m8497O5 = AbstractC5157r.m8552G(new C0126S(0, m8606z2));
                c5155q2.m8525i0(m8497O5);
            }
            InterfaceC5113U0 interfaceC5113U03 = (InterfaceC5113U0) m8497O5;
            C12391m c12391m3 = (C12391m) AbstractC1147p.m2308T0((List) interfaceC5113U03.getValue());
            Object m8497O6 = c5155q2.m8497O();
            if (m8497O6 == obj7) {
                m8497O6 = new LinkedHashMap();
                c5155q2.m8525i0(m8497O6);
            }
            Map map3 = (Map) m8497O6;
            c5155q2.m8506Y(653364988);
            if (c12391m3 != null) {
                boolean m8520g2 = c5155q2.m8520g(c0135i) | ((((i9 & 3670016) ^ 1572864) > 1048576 && c5155q2.m8520g(interfaceC5042c3)) || (i9 & 1572864) == 1048576) | ((i9 & 57344) == 16384);
                Object m8497O7 = c5155q2.m8497O();
                if (m8520g2 || m8497O7 == obj7) {
                    c12391m = c12391m3;
                    c0135i2 = c0135i;
                    c12378t = c12378t2;
                    map = map3;
                    C0125Q c0125q = new C0125Q(c0135i2, interfaceC5042c3, interfaceC5042c, interfaceC5122Z2, 0);
                    c5155q2.m8525i0(c0125q);
                    m8497O7 = c0125q;
                } else {
                    c12391m = c12391m3;
                    c0135i2 = c0135i;
                    c12378t = c12378t2;
                    map = map3;
                }
                InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m8497O7;
                boolean m8520g3 = c5155q2.m8520g(c0135i2) | ((((i9 & 29360128) ^ 12582912) > 8388608 && c5155q2.m8520g(interfaceC5042c4)) || (i9 & 12582912) == 8388608) | ((i9 & 458752) == 131072);
                Object m8497O8 = c5155q2.m8497O();
                if (m8520g3 || m8497O8 == obj7) {
                    interfaceC5042c5 = interfaceC5042c6;
                    C0125Q c0125q2 = new C0125Q(c0135i2, interfaceC5042c4, interfaceC5042c2, interfaceC5122Z2, 1);
                    c5155q2.m8525i0(c0125q2);
                    m8497O8 = c0125q2;
                } else {
                    interfaceC5042c5 = interfaceC5042c6;
                }
                InterfaceC5042c interfaceC5042c7 = (InterfaceC5042c) m8497O8;
                boolean z10 = (i9 & 234881024) == 67108864;
                Object m8497O9 = c5155q2.m8497O();
                if (z10 || m8497O9 == obj7) {
                    int i39 = 1;
                    m8497O9 = new C0120L(i39, i39);
                    c5155q2.m8525i0(m8497O9);
                }
                InterfaceC5042c interfaceC5042c8 = (InterfaceC5042c) m8497O9;
                Boolean bool = Boolean.TRUE;
                boolean m8520g4 = c5155q2.m8520g(c0135i2);
                Object m8497O10 = c5155q2.m8497O();
                if (m8520g4 || m8497O10 == obj7) {
                    interfaceC5122Z3 = interfaceC5122Z2;
                    m8497O10 = new C0113E(interfaceC5113U03, 1, c0135i2);
                    c5155q2.m8525i0(m8497O10);
                } else {
                    interfaceC5122Z3 = interfaceC5122Z2;
                }
                AbstractC5157r.m8576c(bool, (InterfaceC5042c) m8497O10, c5155q2);
                Object m8497O11 = c5155q2.m8497O();
                if (m8497O11 == obj7) {
                    m8497O11 = new C11362b0(c12391m);
                    c5155q2.m8525i0(m8497O11);
                }
                C11362b0 c11362b0 = (C11362b0) m8497O11;
                C11400u0 m18539c = AbstractC11324A0.m18539c(c11362b0, "entry", c5155q2, 56);
                if (m9586d(interfaceC5122Z3)) {
                    c5155q2.m8506Y(-1218260648);
                    Float valueOf = Float.valueOf(c5128c0.m8386f());
                    boolean m8520g5 = c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8524i(c11362b0);
                    Object m8497O12 = c5155q2.m8497O();
                    if (m8520g5 || m8497O12 == obj7) {
                        interfaceC5113U0 = interfaceC5113U03;
                        m8497O12 = new C0115G(c11362b0, interfaceC5122Z, c5128c0, null);
                        c5155q2.m8525i0(m8497O12);
                    } else {
                        interfaceC5113U0 = interfaceC5113U03;
                    }
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O12, c5155q2, valueOf);
                    c5155q2.m8536q(false);
                    c0148v = null;
                } else {
                    interfaceC5113U0 = interfaceC5113U03;
                    c5155q2.m8506Y(-1218005611);
                    boolean m8524i2 = c5155q2.m8524i(c11362b0) | c5155q2.m8524i(c12391m) | c5155q2.m8520g(m18539c);
                    Object m8497O13 = c5155q2.m8497O();
                    if (m8524i2 || m8497O13 == obj7) {
                        c0148v = null;
                        m8497O13 = new C0118J(c11362b0, c12391m, m18539c, null);
                        c5155q2.m8525i0(m8497O13);
                    } else {
                        c0148v = null;
                    }
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O13, c5155q2, c12391m);
                    c5155q2.m8536q(false);
                }
                boolean m8524i3 = c5155q2.m8524i(map) | c5155q2.m8520g(c0135i2) | c5155q2.m8520g(interfaceC5042c5) | c5155q2.m8520g(interfaceC5042c7) | c5155q2.m8520g(interfaceC5042c8);
                Object m8497O14 = c5155q2.m8497O();
                if (m8524i3 || m8497O14 == obj7) {
                    c11400u0 = m18539c;
                    C0135i c0135i5 = c0135i2;
                    InterfaceC5042c interfaceC5042c9 = interfaceC5042c5;
                    map2 = map;
                    InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z3;
                    InterfaceC5113U0 interfaceC5113U04 = interfaceC5113U0;
                    i10 = i9;
                    c0119k = new C0119K(map2, c0135i5, interfaceC5042c9, interfaceC5042c7, interfaceC5042c8, interfaceC5113U04, interfaceC5122Z6, 0);
                    interfaceC5113U02 = interfaceC5113U04;
                    interfaceC5122Z4 = interfaceC5122Z6;
                    c0135i3 = c0135i5;
                    c5155q2.m8525i0(c0119k);
                } else {
                    c0135i3 = c0135i2;
                    c11400u0 = m18539c;
                    c0119k = m8497O14;
                    map2 = map;
                    interfaceC5122Z4 = interfaceC5122Z3;
                    interfaceC5113U02 = interfaceC5113U0;
                    i10 = i9;
                }
                int i40 = ((i10 >> 3) & 112) | 221184 | (i10 & 7168);
                Map map4 = map2;
                AbstractC10102f.m16040G(c11400u0, interfaceC7738q, (InterfaceC5042c) c0119k, c7730i, C0120L.f466o, AbstractC6929b.m12224b(820763100, new C0121M(m6321a0, interfaceC5122Z4, interfaceC5113U02), c5155q2), c5155q2, i40);
                Object mo5284c = c11400u0.f48374a.mo5284c();
                Object value = c11400u0.f48377d.getValue();
                boolean m8520g6 = c5155q2.m8520g(c11400u0) | c5155q2.m8524i(c12363d) | c5155q2.m8520g(c0135i3) | c5155q2.m8524i(map4);
                Object m8497O15 = c5155q2.m8497O();
                if (m8520g6 || m8497O15 == obj7) {
                    C0122N c0122n = new C0122N(c11400u0, c12363d, map4, interfaceC5113U02, c0135i3, null);
                    c5155q2.m8525i0(c0122n);
                    m8497O15 = c0122n;
                }
                AbstractC5157r.m8586h(mo5284c, value, (InterfaceC5044e) m8497O15, c5155q2);
            } else {
                c12378t = c12378t2;
                c0148v = null;
            }
            c5155q2.m8536q(false);
            AbstractC12377S m19620b3 = c12378t.m19620b("dialog");
            if (m19620b3 instanceof C0148v) {
                c0148v = (C0148v) m19620b3;
            }
            if (c0148v == null) {
                C5154p0 m8541v2 = c5155q2.m8541v();
                if (m8541v2 != null) {
                    m8541v2.f20721d = new C0124P(c12363d, c12360a, interfaceC7738q, c7730i, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, i8, 1);
                    return;
                }
                return;
            }
            AbstractC4759u.m7888i(c0148v, c5155q2, 0);
        }
        C5154p0 m8541v3 = c5155q2.m8541v();
        if (m8541v3 != null) {
            m8541v3.f20721d = new C0123O(c12363d, c12360a, interfaceC7738q, c7730i, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, i8);
        }
    }

    /* renamed from: d */
    public static final boolean m9586d(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: e */
    public static final C3228p m9587e(C1351G c1351g, boolean z8) {
        AbstractC7737p abstractC7737p = (AbstractC7737p) c1351g.f4651J.f4811f;
        InterfaceC1396n interfaceC1396n = null;
        if ((abstractC7737p.f31628p & 8) != 0) {
            loop0: while (true) {
                if (abstractC7737p == null) {
                    break;
                }
                if ((abstractC7737p.f31627o & 8) != 0) {
                    AbstractC7737p abstractC7737p2 = abstractC7737p;
                    C5707d c5707d = null;
                    while (abstractC7737p2 != null) {
                        if (abstractC7737p2 instanceof InterfaceC1409t0) {
                            interfaceC1396n = abstractC7737p2;
                            break loop0;
                        }
                        if ((abstractC7737p2.f31627o & 8) != 0 && (abstractC7737p2 instanceof AbstractC1398o)) {
                            int i8 = 0;
                            for (AbstractC7737p abstractC7737p3 = ((AbstractC1398o) abstractC7737p2).f4900A; abstractC7737p3 != null; abstractC7737p3 = abstractC7737p3.f31630r) {
                                if ((abstractC7737p3.f31627o & 8) != 0) {
                                    i8++;
                                    if (i8 == 1) {
                                        abstractC7737p2 = abstractC7737p3;
                                    } else {
                                        if (c5707d == null) {
                                            c5707d = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC7737p2 != null) {
                                            c5707d.m9502b(abstractC7737p2);
                                            abstractC7737p2 = null;
                                        }
                                        c5707d.m9502b(abstractC7737p3);
                                    }
                                }
                            }
                            if (i8 == 1) {
                            }
                        }
                        abstractC7737p2 = AbstractC1382g.m3003d(c5707d);
                    }
                }
                if ((abstractC7737p.f31628p & 8) == 0) {
                    break;
                }
                abstractC7737p = abstractC7737p.f31630r;
            }
        }
        AbstractC5444k.m9025e(interfaceC1396n);
        AbstractC7737p abstractC7737p4 = ((AbstractC7737p) ((InterfaceC1409t0) interfaceC1396n)).f31625m;
        C3223k m2875o = c1351g.m2875o();
        AbstractC5444k.m9025e(m2875o);
        return new C3228p(abstractC7737p4, z8, c1351g, m2875o);
    }

    /* renamed from: f */
    public static final void m9588f(C7066h c7066h, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2;
        c5155q.m8509a0(1211832233);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c7066h) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            c5155q.m8507Z(1729797275);
            InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
            if (m5542a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            c5155q2 = c5155q;
            AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C0127a.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q2);
            c5155q2.m8536q(false);
            C0127a c0127a = (C0127a) m7883a0;
            c0127a.f504d = new WeakReference(c7066h);
            c7066h.mo1554b(c0127a.f503c, c6928a, c5155q2, ((i9 << 6) & 896) | (i9 & 112));
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0151y(c7066h, c6928a, i8, 0);
        }
    }

    /* renamed from: g */
    public static final void m9589g(File file, File file2) {
        Object m7903z;
        try {
            Os.rename(file.getAbsolutePath(), file2.getAbsolutePath());
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (C0914m.m1988a(m7903z) == null) {
            return;
        }
        if (file2.exists() && !file2.delete()) {
            throw new IllegalStateException("Could not replace cache entry");
        }
        if (!file.renameTo(file2)) {
            throw new IllegalStateException("Could not publish cache entry");
        }
    }

    /* renamed from: h */
    public static final long m9590h(C0359u c0359u) {
        return ((c0359u.f1235a.length() + c0359u.f1236b.length()) * 2) + 32;
    }

    /* renamed from: i */
    public static final C0227e0 m9591i(C0218a c0218a, C5155q c5155q) {
        return new C0227e0(c0218a, (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f));
    }

    /* renamed from: j */
    public static void m9592j(InterfaceC1905d interfaceC1905d, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i8 = 0;
        while (i8 < length) {
            Object obj = objArr[i8];
            i8++;
            if (obj == null) {
                interfaceC1905d.mo2169n(i8);
            } else if (obj instanceof byte[]) {
                interfaceC1905d.mo2163I(i8, (byte[]) obj);
            } else if (obj instanceof Float) {
                interfaceC1905d.mo2168k(((Number) obj).floatValue(), i8);
            } else if (obj instanceof Double) {
                interfaceC1905d.mo2168k(((Number) obj).doubleValue(), i8);
            } else if (obj instanceof Long) {
                interfaceC1905d.mo2162C(i8, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                interfaceC1905d.mo2162C(i8, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                interfaceC1905d.mo2162C(i8, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                interfaceC1905d.mo2162C(i8, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                interfaceC1905d.mo2166h(i8, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i8 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                interfaceC1905d.mo2162C(i8, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    /* renamed from: k */
    public static void m9593k(int i8, int i9, int i10) {
        if (i8 < 0 || i9 > i10) {
            StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "startIndex: ", ", endIndex: ", ", size: ");
            m517r.append(i10);
            throw new IndexOutOfBoundsException(m517r.toString());
        }
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "startIndex: ", " > endIndex: "));
        }
    }

    /* renamed from: l */
    public static void m9594l(int i8, int i9, int i10) {
        if (i8 < 0 || i9 > i10) {
            StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "fromIndex: ", ", toIndex: ", ", size: ");
            m517r.append(i10);
            throw new IndexOutOfBoundsException(m517r.toString());
        }
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "fromIndex: ", " > toIndex: "));
        }
    }

    /* renamed from: n */
    public static final C0433c m9595n(AbstractC0437g... abstractC0437gArr) {
        C0433c c0433c = new C0433c(false);
        AbstractC0437g[] abstractC0437gArr2 = (AbstractC0437g[]) Arrays.copyOf(abstractC0437gArr, abstractC0437gArr.length);
        AbstractC5444k.m9028h(abstractC0437gArr2, "pairs");
        c0433c.m1032b();
        if (abstractC0437gArr2.length <= 0) {
            return c0433c;
        }
        AbstractC0437g abstractC0437g = abstractC0437gArr2[0];
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a2  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress m9596o(int i8, int i9, String str) {
        int i10;
        byte[] bArr = new byte[16];
        int i11 = 0;
        int i12 = -1;
        int i13 = -1;
        int i14 = i8;
        while (true) {
            if (i14 >= i9) {
                break;
            }
            if (i11 == 16) {
                return null;
            }
            int i15 = i14 + 2;
            if (i15 <= i9 && AbstractC7056w.m12390H0(i14, str, "::", false)) {
                if (i12 != -1) {
                    return null;
                }
                i11 += 2;
                i12 = i11;
                if (i15 == i9) {
                    break;
                }
                i13 = i15;
                i14 = i13;
                int i16 = 0;
                while (i14 < i9) {
                }
                i10 = i14 - i13;
                return i10 == 0 ? null : null;
            }
            if (i11 != 0) {
                if (AbstractC7056w.m12390H0(i14, str, ":", false)) {
                    i14++;
                } else {
                    if (!AbstractC7056w.m12390H0(i14, str, ".", false)) {
                        return null;
                    }
                    int i17 = i11 - 2;
                    int i18 = i17;
                    while (i13 < i9) {
                        if (i18 == 16) {
                            return null;
                        }
                        if (i18 != i17) {
                            if (str.charAt(i13) != '.') {
                                return null;
                            }
                            i13++;
                        }
                        int i19 = i13;
                        int i20 = 0;
                        while (i19 < i9) {
                            char charAt = str.charAt(i19);
                            if (AbstractC5444k.m9029i(charAt, 48) < 0 || AbstractC5444k.m9029i(charAt, 57) > 0) {
                                break;
                            }
                            if ((i20 == 0 && i13 != i19) || ((i20 * 10) + charAt) - 48 > 255) {
                                return null;
                            }
                            i19++;
                        }
                        if (i19 - i13 == 0) {
                            return null;
                        }
                        bArr[i18] = (byte) i20;
                        i18++;
                        i13 = i19;
                    }
                    if (i18 != i11 + 2) {
                        return null;
                    }
                    i11 += 2;
                }
            }
            i13 = i14;
            i14 = i13;
            int i162 = 0;
            while (i14 < i9) {
                int m949s = AbstractC0387c.m949s(str.charAt(i14));
                if (m949s == -1) {
                    break;
                }
                i162 = (i162 << 4) + m949s;
                i14++;
            }
            i10 = i14 - i13;
            if (i10 == 0 && i10 <= 4) {
                int i21 = i11 + 1;
                bArr[i11] = (byte) (255 & (i162 >>> 8));
                i11 += 2;
                bArr[i21] = (byte) (i162 & 255);
            }
        }
        if (i11 != 16) {
            if (i12 == -1) {
                return null;
            }
            int i22 = i11 - i12;
            System.arraycopy(bArr, i12, bArr, 16 - i22, i22);
            Arrays.fill(bArr, i12, (16 - i11) + i12, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    /* renamed from: p */
    public static final long m9597p(long j8, boolean z8, int i8, float f8) {
        int m11061h = ((z8 || i8 == 2) && C6446a.m11057d(j8)) ? C6446a.m11061h(j8) : Integer.MAX_VALUE;
        if (C6446a.m11063j(j8) != m11061h) {
            m11061h = AbstractC3487a.m6301E(AbstractC12295c.m19532i(f8), C6446a.m11063j(j8), m11061h);
        }
        int m11060g = C6446a.m11060g(j8);
        int min = Math.min(0, 262142);
        int min2 = m11061h == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m11061h, 262142);
        int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
        return AbstractC3489c.m6449b(min, min2, Math.min(m6475o, 0), m11060g != Integer.MAX_VALUE ? Math.min(m6475o, m11060g) : Integer.MAX_VALUE);
    }

    /* renamed from: q */
    public static C12286i m9598q(C0966e c0966e, C5155q c5155q, int i8) {
        int i9 = 0;
        C0949E c0949e = new C0949E();
        C11405x m18411a = AbstractC11181e0.m18411a(c5155q);
        Object obj = AbstractC11344K0.f48129a;
        boolean z8 = true;
        C11368e0 m18586q = AbstractC11365d.m18586q(0.0f, 400.0f, 1, Float.valueOf(1));
        Object obj2 = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        EnumC6458m enumC6458m = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
        boolean m8520g = ((((i8 & 14) ^ 6) > 4 && c5155q.m8520g(c0966e)) || (i8 & 6) == 4) | c5155q.m8520g(m18411a) | c5155q.m8520g(m18586q);
        if ((((i8 & 112) ^ 48) <= 32 || !c5155q.m8520g(c0949e)) && (i8 & 48) != 32) {
            z8 = false;
        }
        boolean m8520g2 = m8520g | z8 | c5155q.m8520g(obj2) | c5155q.m8520g(enumC6458m);
        Object m8497O = c5155q.m8497O();
        if (m8520g2 || m8497O == C5145l.f20694a) {
            C12280c c12280c = new C12280c(c0966e, new C0977p(c0966e, enumC6458m, i9), c0949e);
            float f8 = AbstractC12290m.f51917a;
            m8497O = new C12286i(c12280c, m18411a, m18586q);
            c5155q.m8525i0(m8497O);
        }
        return (C12286i) m8497O;
    }

    /* renamed from: r */
    public static void m9599r(ArrayList arrayList, InterfaceC5042c interfaceC5042c) {
        List<File> m2324j1 = AbstractC1147p.m2324j1(arrayList, new C3070u(1));
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
        for (File file : m2324j1) {
            Charset charset = StandardCharsets.UTF_8;
            AbstractC5444k.m9027g(charset, "UTF_8");
            arrayList2.add(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192));
        }
        PriorityQueue priorityQueue = new PriorityQueue(Math.max(1, arrayList.size()), new C1554K(21, new C3070u(0)));
        int i8 = 0;
        try {
            int size = arrayList2.size();
            int i9 = 0;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                int i11 = i9 + 1;
                if (i9 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                C3068t m9565F = m9565F((BufferedReader) obj, i9);
                if (m9565F != null) {
                    priorityQueue.add(m9565F);
                }
                i9 = i11;
            }
            while (!priorityQueue.isEmpty()) {
                C3068t c3068t = (C3068t) priorityQueue.remove();
                interfaceC5042c.mo350c(c3068t.m5422a());
                C3068t m9565F2 = m9565F((BufferedReader) arrayList2.get(c3068t.m5423b()), c3068t.m5423b());
                if (m9565F2 != null) {
                    priorityQueue.add(m9565F2);
                }
            }
            int size2 = arrayList2.size();
            while (i8 < size2) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                try {
                    ((BufferedReader) obj2).close();
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
            }
        } catch (Throwable th2) {
            int size3 = arrayList2.size();
            while (i8 < size3) {
                Object obj3 = arrayList2.get(i8);
                i8++;
                try {
                    ((BufferedReader) obj3).close();
                } catch (Throwable th3) {
                    AbstractC4759u.m7903z(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: s */
    public static final InterfaceC1761g m9600s(View view) {
        AbstractC5444k.m9028h(view, "<this>");
        return (InterfaceC1761g) AbstractC6904o.m12206s0(AbstractC6904o.m12211x0(AbstractC6904o.m12207t0(view, C1762h.f6288o), C1762h.f6289p));
    }

    /* renamed from: u */
    public static final C11428g m9601u() {
        C11428g c11428g = f22895e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(20.0f, 11.0f);
        c5144k0.m8409m(7.83f);
        c5144k0.m8412p(5.59f, -5.59f);
        c5144k0.m8411o(12.0f, 4.0f);
        c5144k0.m8412p(-8.0f, 8.0f);
        c5144k0.m8412p(8.0f, 8.0f);
        c5144k0.m8412p(1.41f, -1.41f);
        c5144k0.m8411o(7.83f, 13.0f);
        c5144k0.m8409m(20.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22895e = m18651b;
        return m18651b;
    }

    /* renamed from: v */
    public static C2774a m9602v(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2774a.m5065b(AbstractC2779f.m5075a(view));
        }
        return null;
    }

    /* renamed from: w */
    public static final int m9603w(Cursor cursor, String str) {
        AbstractC5444k.m9028h(cursor, "c");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        AbstractC5444k.m9027g(columnNames, "columnNames");
        String concat = ".".concat(str);
        String m508i = AbstractC0203L.m508i('`', ".", str);
        int length = columnNames.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            String str2 = columnNames[i8];
            int i10 = i9 + 1;
            if (str2.length() >= str.length() + 2 && (AbstractC7056w.m12383A0(str2, concat, false) || (str2.charAt(0) == '`' && AbstractC7056w.m12383A0(str2, m508i, false)))) {
                return i9;
            }
            i8++;
            i9 = i10;
        }
        return -1;
    }

    /* renamed from: x */
    public static final int m9604x(Cursor cursor, String str) {
        String str2;
        AbstractC5444k.m9028h(cursor, "c");
        int m9603w = m9603w(cursor, str);
        if (m9603w >= 0) {
            return m9603w;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            AbstractC5444k.m9027g(columnNames, "c.columnNames");
            str2 = AbstractC1145n.m2281o0(columnNames, null, null, 63);
        } catch (Exception e3) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e3);
            str2 = "unknown";
        }
        throw new IllegalArgumentException(AbstractC5147m.m8444o("column '", str, "' does not exist. Available columns: ", str2));
    }

    /* renamed from: y */
    public static final InterfaceC1409t0 m9605y(C1351G c1351g) {
        AbstractC7737p abstractC7737p = (AbstractC7737p) c1351g.f4651J.f4811f;
        Object obj = null;
        if ((abstractC7737p.f31628p & 8) != 0) {
            loop0: while (true) {
                if (abstractC7737p == null) {
                    break;
                }
                if ((abstractC7737p.f31627o & 8) != 0) {
                    AbstractC7737p abstractC7737p2 = abstractC7737p;
                    C5707d c5707d = null;
                    while (abstractC7737p2 != null) {
                        if (abstractC7737p2 instanceof InterfaceC1409t0) {
                            if (((InterfaceC1409t0) abstractC7737p2).mo1547a0()) {
                                obj = abstractC7737p2;
                                break loop0;
                            }
                        } else if ((abstractC7737p2.f31627o & 8) != 0 && (abstractC7737p2 instanceof AbstractC1398o)) {
                            int i8 = 0;
                            for (AbstractC7737p abstractC7737p3 = ((AbstractC1398o) abstractC7737p2).f4900A; abstractC7737p3 != null; abstractC7737p3 = abstractC7737p3.f31630r) {
                                if ((abstractC7737p3.f31627o & 8) != 0) {
                                    i8++;
                                    if (i8 == 1) {
                                        abstractC7737p2 = abstractC7737p3;
                                    } else {
                                        if (c5707d == null) {
                                            c5707d = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC7737p2 != null) {
                                            c5707d.m9502b(abstractC7737p2);
                                            abstractC7737p2 = null;
                                        }
                                        c5707d.m9502b(abstractC7737p3);
                                    }
                                }
                            }
                            if (i8 == 1) {
                            }
                        }
                        abstractC7737p2 = AbstractC1382g.m3003d(c5707d);
                    }
                }
                if ((abstractC7737p.f31628p & 8) == 0) {
                    break;
                }
                abstractC7737p = abstractC7737p.f31630r;
            }
        }
        return (InterfaceC1409t0) obj;
    }

    /* renamed from: z */
    public static final int m9606z(int i8, int i9, int i10) {
        if (i10 > 0) {
            if (i8 < i9) {
                int i11 = i9 % i10;
                if (i11 < 0) {
                    i11 += i10;
                }
                int i12 = i8 % i10;
                if (i12 < 0) {
                    i12 += i10;
                }
                int i13 = (i11 - i12) % i10;
                if (i13 < 0) {
                    i13 += i10;
                }
                return i9 - i13;
            }
        } else {
            if (i10 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i8 > i9) {
                int i14 = -i10;
                int i15 = i8 % i14;
                if (i15 < 0) {
                    i15 += i14;
                }
                int i16 = i9 % i14;
                if (i16 < 0) {
                    i16 += i14;
                }
                int i17 = (i15 - i16) % i14;
                if (i17 < 0) {
                    i17 += i14;
                }
                return i17 + i9;
            }
        }
        return i9;
    }

    /* renamed from: G */
    public abstract void mo1330G(Throwable th);

    /* renamed from: H */
    public abstract void mo1331H(C6502k c6502k);

    /* renamed from: P */
    public abstract void mo2388P(C1183h c1183h, Object obj);

    /* renamed from: m */
    public abstract boolean mo2389m(C1183h c1183h);

    /* renamed from: t */
    public abstract Object mo2390t(C1183h c1183h);
}
