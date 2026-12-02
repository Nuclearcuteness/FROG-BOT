package p101L5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.UUID;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONObject;
import p003A2.C0047P;
import p011B2.InterfaceC0329m;
import p016B7.AbstractC0387c;
import p028D1.C0523C;
import p029D2.C0561b;
import p029D2.C0581v;
import p029D2.C0584y;
import p029D2.InterfaceC0582w;
import p029D2.InterfaceC0583x;
import p037E2.C0726h;
import p037E2.C0727i;
import p037E2.C0733o;
import p037E2.InterfaceC0722d;
import p037E2.InterfaceC0730l;
import p037E2.InterfaceC0735q;
import p045F1.C1051b;
import p046F2.AbstractC1061b;
import p050F6.C1134c;
import p055G2.C1214V;
import p055G2.InterfaceC1212T;
import p058G5.C1300c;
import p070I0.C1557L0;
import p072I2.C1742n;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1736h;
import p072I2.InterfaceC1745q;
import p100L4.EnumC2869a;
import p100L4.EnumC2888e2;
import p100L4.EnumC2893g;
import p100L4.EnumC2941u;
import p119N6.C3208b;
import p134P5.AbstractC3556s;
import p153R7.AbstractC4002a;
import p172U1.AbstractC4687g;
import p172U1.C4650E;
import p172U1.C4656H;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4670V;
import p180V0.C4871t;
import p180V0.C4873v;
import p180V0.InterfaceC4875x;
import p195W6.AbstractC5444k;
import p225a2.C5886j;
import p225a2.C5897u;
import p225a2.C5901y;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.C8354n0;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: L5.i */
/* loaded from: classes.dex */
public class C2967i implements InterfaceC0329m, InterfaceC0582w, InterfaceC0735q, InterfaceC0730l, InterfaceC1212T, InterfaceC1736h, InterfaceC1745q, InterfaceC4875x {

    /* renamed from: n */
    public static C2967i f10708n;

    /* renamed from: m */
    public final /* synthetic */ int f10709m;

    public /* synthetic */ C2967i(int i8) {
        this.f10709m = i8;
    }

    /* renamed from: A */
    public static JSONObject m5243A(C4662M c4662m) {
        C4650E c4650e;
        String str;
        C4656H c4656h = c4662m.f18121b;
        if (c4656h != null && (c4650e = c4656h.f18072c) != null) {
            if (!AbstractC4687g.f18337d.equals(c4650e.f18038a)) {
                str = AbstractC4687g.f18338e.equals(c4650e.f18038a) ? "playready" : "widevine";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("withCredentials", false);
            jSONObject.put("protectionSystem", str);
            Uri uri = c4650e.f18039b;
            if (uri != null) {
                jSONObject.put("licenseUrl", uri);
            }
            AbstractC8321U abstractC8321U = c4650e.f18040c;
            if (!abstractC8321U.isEmpty()) {
                jSONObject.put("headers", new JSONObject(abstractC8321U));
            }
            return jSONObject;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0044, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0081, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0074, code lost:
    
        if (r11 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L72;
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m5244E(C1051b c1051b, Editable editable, int i8, int i9, boolean z8) {
        int min;
        if (editable != null && i8 >= 0 && i9 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z8) {
                    int max = Math.max(i8, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z9 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z9) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z9 = true;
                                    }
                                } else if (!z9) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i9, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z10 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z10) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z10 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i8, 0);
                    min = Math.min(selectionEnd + i9, editable.length());
                }
                C0523C[] c0523cArr = (C0523C[]) editable.getSpans(selectionStart, min, C0523C.class);
                if (c0523cArr != null && c0523cArr.length > 0) {
                    for (C0523C c0523c : c0523cArr) {
                        int spanStart = editable.getSpanStart(c0523c);
                        int spanEnd = editable.getSpanEnd(c0523c);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    c1051b.beginBatchEdit();
                    editable.delete(max3, min2);
                    c1051b.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: G */
    public static void m5245G(JSONObject jSONObject, C1300c c1300c) {
        C1557L0 c1557l0 = new C1557L0(UUID.fromString(jSONObject.getString("uuid")));
        String string = jSONObject.getString("licenseUri");
        c1557l0.f5498e = string == null ? null : Uri.parse(string);
        JSONObject jSONObject2 = jSONObject.getJSONObject("requestHeaders");
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, jSONObject2.getString(next));
        }
        c1557l0.f5499f = AbstractC8321U.m13932a(hashMap);
        c1300c.f4449f = new C4650E(c1557l0).m7693a();
    }

    /* renamed from: I */
    public static final AbstractBinderC2971m m5247I(PackageInfo packageInfo, AbstractBinderC2971m... abstractBinderC2971mArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC2972n binderC2972n = new BinderC2972n(packageInfo.signatures[0].toByteArray());
            for (int i8 = 0; i8 < abstractBinderC2971mArr.length; i8++) {
                if (abstractBinderC2971mArr[i8].equals(binderC2972n)) {
                    return abstractBinderC2971mArr[i8];
                }
            }
        }
        return null;
    }

    /* renamed from: J */
    public static final boolean m5248J(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z8;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z8 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            } else {
                z8 = true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
            z8 = true;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z8 ? m5247I(packageInfo2, AbstractC2973o.f10720a) : m5247I(packageInfo2, AbstractC2973o.f10720a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static final String m5249n(byte[] bArr, byte[][] bArr2, int i8) {
        int i9;
        boolean z8;
        int i10;
        int i11;
        int i12 = -1;
        byte[] bArr3 = PublicSuffixDatabase.f44262e;
        int length = bArr.length;
        int i13 = 0;
        while (i13 < length) {
            int i14 = (i13 + length) / 2;
            while (i14 > i12 && bArr[i14] != 10) {
                i14 += i12;
            }
            int i15 = i14 + 1;
            int i16 = 1;
            while (true) {
                i9 = i15 + i16;
                if (bArr[i9] == 10) {
                    break;
                }
                i16++;
            }
            int i17 = i9 - i15;
            int i18 = i8;
            boolean z9 = false;
            int i19 = 0;
            int i20 = 0;
            while (true) {
                if (z9) {
                    i10 = 46;
                    z8 = false;
                } else {
                    byte b8 = bArr2[i18][i19];
                    byte[] bArr4 = AbstractC0387c.f1313a;
                    int i21 = b8 & 255;
                    z8 = z9;
                    i10 = i21;
                }
                byte b9 = bArr[i15 + i20];
                byte[] bArr5 = AbstractC0387c.f1313a;
                i11 = i10 - (b9 & 255);
                if (i11 != 0) {
                    break;
                }
                i20++;
                i19++;
                if (i20 == i17) {
                    break;
                }
                if (bArr2[i18].length != i19) {
                    z9 = z8;
                } else {
                    if (i18 == bArr2.length - 1) {
                        break;
                    }
                    i18++;
                    z9 = true;
                    i19 = -1;
                }
            }
            if (i11 >= 0) {
                if (i11 <= 0) {
                    int i22 = i17 - i20;
                    int length2 = bArr2[i18].length - i19;
                    int length3 = bArr2.length;
                    for (int i23 = i18 + 1; i23 < length3; i23++) {
                        length2 += bArr2[i23].length;
                    }
                    if (length2 >= i22) {
                        if (length2 <= i22) {
                            Charset charset = StandardCharsets.UTF_8;
                            AbstractC5444k.m9027g(charset, "UTF_8");
                            return new String(bArr, i15, i17, charset);
                        }
                    }
                }
                i13 = i9 + 1;
                i12 = -1;
            }
            length = i14;
            i12 = -1;
        }
        return null;
    }

    /* renamed from: o */
    public static Typeface m5250o(String str, C4871t c4871t, int i8) {
        if (i8 == 0 && AbstractC5444k.m9023c(c4871t, C4871t.f19472s) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int m7172n = AbstractC4002a.m7172n(i8, c4871t);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(m7172n) : Typeface.create(str, m7172n);
    }

    /* renamed from: q */
    public static EnumC2869a m5252q(String str) {
        Object obj;
        C3208b c3208b = EnumC2869a.f10046t;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2869a) obj).f10047m.equals(str)) {
                break;
            }
        }
        EnumC2869a enumC2869a = (EnumC2869a) obj;
        return enumC2869a == null ? EnumC2869a.f10044r : enumC2869a;
    }

    /* renamed from: r */
    public static EnumC2893g m5253r(String str) {
        Object obj;
        C3208b c3208b = EnumC2893g.f10413u;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2893g) obj).f10414m.equals(str)) {
                break;
            }
        }
        EnumC2893g enumC2893g = (EnumC2893g) obj;
        return enumC2893g == null ? EnumC2893g.f10409q : enumC2893g;
    }

    /* renamed from: t */
    public static EnumC2941u m5254t(String str) {
        Object obj;
        C3208b c3208b = EnumC2941u.f10626r;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2941u) obj).f10627m.equals(str)) {
                break;
            }
        }
        EnumC2941u enumC2941u = (EnumC2941u) obj;
        return enumC2941u == null ? EnumC2941u.f10623o : enumC2941u;
    }

    /* renamed from: v */
    public static EnumC2888e2 m5255v(String str) {
        Object obj;
        C3208b c3208b = EnumC2888e2.f10380r;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2888e2) obj).f10381m.equals(str == null ? "" : str)) {
                break;
            }
        }
        return (EnumC2888e2) obj;
    }

    /* renamed from: x */
    public static void m5256x(Context context) {
        AbstractC3556s.m6544e(context);
        synchronized (C2967i.class) {
            try {
                if (f10708n == null) {
                    AbstractC2974p.m5264a(context);
                    C2967i c2967i = new C2967i(0);
                    context.getApplicationContext();
                    f10708n = c2967i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: y */
    public static JSONObject m5257y(C4662M c4662m) {
        c4662m.f18121b.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mediaId", c4662m.f18120a);
        jSONObject.put("title", c4662m.f18123d.f18209a);
        C4656H c4656h = c4662m.f18121b;
        jSONObject.put("uri", c4656h.f18070a.toString());
        jSONObject.put("mimeType", c4656h.f18071b);
        C4650E c4650e = c4656h.f18072c;
        if (c4650e != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uuid", c4650e.f18038a);
            jSONObject2.put("licenseUri", c4650e.f18039b);
            jSONObject2.put("requestHeaders", new JSONObject(c4650e.f18040c));
            jSONObject.put("drmConfiguration", jSONObject2);
        }
        return jSONObject;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: B */
    public InterfaceC1724I mo233B(int i8, int i9) {
        switch (this.f10709m) {
            case AbstractC12295c.f51960e /* 15 */:
                throw new UnsupportedOperationException();
            default:
                return new C1742n();
        }
    }

    /* renamed from: C */
    public long mo5258C(C0047P c0047p) {
        Throwable th = (IOException) c0047p.f107p;
        if ((th instanceof C4670V) || (th instanceof FileNotFoundException) || (th instanceof C5897u) || (th instanceof C0733o)) {
            return -9223372036854775807L;
        }
        int i8 = C5886j.f23163n;
        while (th != null) {
            if ((th instanceof C5886j) && ((C5886j) th).f23164m == 2008) {
                return -9223372036854775807L;
            }
            th = th.getCause();
        }
        return Math.min((c0047p.f105n - 1) * 1000, 5000);
    }

    /* renamed from: D */
    public long m5259D() {
        switch (this.f10709m) {
            case 2:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }

    /* renamed from: F */
    public boolean mo1312F(CharSequence charSequence) {
        return false;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: K */
    public void mo239K(InterfaceC1718C interfaceC1718C) {
        switch (this.f10709m) {
            case AbstractC12295c.f51960e /* 15 */:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // p011B2.InterfaceC0329m
    /* renamed from: a */
    public long mo839a() {
        throw new NoSuchElementException();
    }

    @Override // p055G2.InterfaceC1212T
    /* renamed from: b */
    public /* synthetic */ void mo1069b(C4657H0 c4657h0) {
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public void mo175d() {
        synchronized (AbstractC1061b.f3741a) {
            Object obj = AbstractC1061b.f3742b;
            synchronized (obj) {
                if (AbstractC1061b.f3743c) {
                    return;
                }
                long m2141a = AbstractC1061b.m2141a();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    AbstractC1061b.f3744d = m2141a;
                    AbstractC1061b.f3743c = true;
                }
            }
        }
    }

    @Override // p180V0.InterfaceC4875x
    /* renamed from: e */
    public Typeface mo5120e(C4873v c4873v, C4871t c4871t, int i8) {
        String str = c4873v.f19479p;
        int i9 = c4871t.f19477m / 100;
        if (i9 >= 0 && i9 < 2) {
            str = str.concat("-thin");
        } else if (2 <= i9 && i9 < 4) {
            str = str.concat("-light");
        } else if (i9 != 4) {
            if (i9 == 5) {
                str = str.concat("-medium");
            } else if ((6 > i9 || i9 >= 8) && 8 <= i9 && i9 < 11) {
                str = str.concat("-black");
            }
        }
        Typeface typeface = null;
        if (str.length() != 0) {
            Typeface m5250o = m5250o(str, c4871t, i8);
            if (!AbstractC5444k.m9023c(m5250o, Typeface.create(Typeface.DEFAULT, AbstractC4002a.m7172n(i8, c4871t))) && !AbstractC5444k.m9023c(m5250o, m5250o(null, c4871t, i8))) {
                typeface = m5250o;
            }
        }
        return typeface == null ? m5250o(c4873v.f19479p, c4871t, i8) : typeface;
    }

    @Override // p055G2.InterfaceC1212T
    /* renamed from: f */
    public /* synthetic */ void mo1071f() {
    }

    @Override // p011B2.InterfaceC0329m
    /* renamed from: h */
    public long mo840h() {
        throw new NoSuchElementException();
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: i */
    public void mo243i() {
        switch (this.f10709m) {
            case AbstractC12295c.f51960e /* 15 */:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // p055G2.InterfaceC1212T
    /* renamed from: j */
    public /* synthetic */ void mo1075j() {
    }

    @Override // p029D2.InterfaceC0582w
    /* renamed from: l */
    public InterfaceC0583x[] mo1431l(C0581v[] c0581vArr, InterfaceC0722d interfaceC0722d) {
        InterfaceC0583x c0561b;
        C8354n0 m1383a = C0561b.m1383a(c0581vArr);
        InterfaceC0583x[] interfaceC0583xArr = new InterfaceC0583x[c0581vArr.length];
        for (int i8 = 0; i8 < c0581vArr.length; i8++) {
            C0581v c0581v = c0581vArr[i8];
            if (c0581v != null) {
                int[] iArr = c0581v.f2093b;
                if (iArr.length != 0) {
                    if (iArr.length == 1) {
                        c0561b = new C0584y(0, c0581v.f2092a, new int[]{iArr[0]});
                    } else {
                        long j8 = 25000;
                        c0561b = new C0561b(c0581v.f2092a, iArr, interfaceC0722d, 10000, j8, j8, (AbstractC8318Q) m1383a.get(i8));
                    }
                    interfaceC0583xArr[i8] = c0561b;
                }
            }
        }
        return interfaceC0583xArr;
    }

    @Override // p180V0.InterfaceC4875x
    /* renamed from: m */
    public Typeface mo5121m(int i8, C4871t c4871t) {
        return m5250o(null, c4871t, i8);
    }

    @Override // p011B2.InterfaceC0329m
    public boolean next() {
        return false;
    }

    @Override // p055G2.InterfaceC1212T
    /* renamed from: s */
    public /* synthetic */ void mo1079s() {
    }

    @Override // p055G2.InterfaceC1212T
    /* renamed from: u */
    public /* synthetic */ void mo1081u(C1214V c1214v) {
    }

    /* renamed from: w */
    public C0727i mo5260w(C0726h c0726h, C0047P c0047p) {
        IOException iOException = (IOException) c0047p.f107p;
        if (!(iOException instanceof C5901y)) {
            return null;
        }
        int i8 = ((C5901y) iOException).f23223q;
        if (i8 != 403 && i8 != 404 && i8 != 410 && i8 != 416 && i8 != 500 && i8 != 503) {
            return null;
        }
        if (c0726h.m1589a(1)) {
            return new C0727i(1, 300000L);
        }
        if (c0726h.m1589a(2)) {
            return new C0727i(2, 60000L);
        }
        return null;
    }

    /* renamed from: z */
    public int m5261z(int i8) {
        return i8 == 7 ? 6 : 3;
    }

    /* renamed from: p */
    private final void m5251p() {
    }

    @Override // p037E2.InterfaceC0735q
    /* renamed from: c */
    public void mo1596c() {
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public void mo176k() {
    }

    /* renamed from: H */
    private final void m5246H(InterfaceC1718C interfaceC1718C) {
    }

    @Override // p072I2.InterfaceC1736h
    /* renamed from: g */
    public long mo257g(long j8) {
        return j8;
    }
}
