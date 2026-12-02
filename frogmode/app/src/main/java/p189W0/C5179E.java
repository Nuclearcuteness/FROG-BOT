package p189W0;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.RunnableC6729o;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.chromium.net.InterfaceC10377d;
import p003A2.C0031B0;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0090q0;
import p003A2.InterfaceC0092r0;
import p008B.AbstractC0203L;
import p018C0.C0428b;
import p042E7.C0937j;
import p072I2.C1723H;
import p072I2.C1740l;
import p072I2.C1748t;
import p125O4.C3295L0;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p172U1.C4689h;
import p172U1.C4708q0;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p199X1.C5642y;
import p226a3.C5905c;
import p226a3.C5906d;
import p226a3.C5907e;
import p236b2.C6318d;
import p236b2.InterfaceC6316b;
import p266e7.AbstractC7056w;
import p279g2.C7437g0;
import p279g2.C7439h0;
import p279g2.C7441i0;
import p279g2.C7449m0;
import p279g2.InterfaceC7461s0;
import p279g2.InterfaceC7465u0;
import p279g2.InterfaceC7467v0;
import p281g4.C7491h;
import p288h2.C7541b;
import p288h2.C7557r;
import p290h4.C7583n;
import p293h7.C7691l;
import p297i2.C7746B;
import p297i2.RunnableC7756f;
import p304j$.util.concurrent.ConcurrentHashMap;
import p308j2.InterfaceC8919h;
import p317k2.C8981j;
import p322k7.AbstractC9502Z;
import p339m6.C10173M;
import p344n2.C10274d;
import p344n2.C10281k;
import p344n2.C10287q;
import p349o.C10310f;
import p349o.C10319o;
import p349o.MenuC10317m;
import p349o.ViewOnKeyListenerC10311g;
import p358p.InterfaceC10390F0;
import p389s4.InterfaceC10887i;
import p449z7.C12476J;
import p449z7.C12494o;
import p449z7.C12505z;
import p449z7.InterfaceC12489j;
import p449z7.InterfaceC12495p;

/* renamed from: W0.E */
/* loaded from: classes3.dex */
public final class C5179E implements InterfaceC12489j, InterfaceC7467v0, InterfaceC0036E, InterfaceC10887i, InterfaceC8919h, InterfaceC12495p, InterfaceC0090q0, InterfaceC10390F0, InterfaceC10377d {

    /* renamed from: m */
    public final /* synthetic */ int f20877m;

    /* renamed from: n */
    public Object f20878n;

    public /* synthetic */ C5179E(int i8, Object obj) {
        this.f20877m = i8;
        this.f20878n = obj;
    }

    @Override // p279g2.InterfaceC7467v0
    /* renamed from: A */
    public InterfaceC7465u0[] mo8654A() {
        InterfaceC7461s0[] interfaceC7461s0Arr = (InterfaceC7461s0[]) this.f20878n;
        InterfaceC7465u0[] interfaceC7465u0Arr = new InterfaceC7465u0[interfaceC7461s0Arr.length];
        for (int i8 = 0; i8 < interfaceC7461s0Arr.length; i8++) {
            interfaceC7465u0Arr[i8] = interfaceC7461s0Arr[i8].mo5913E();
        }
        return interfaceC7465u0Arr;
    }

    @Override // org.chromium.net.InterfaceC10377d
    /* renamed from: B */
    public FileChannel mo8655B() {
        return new FileInputStream((File) this.f20878n).getChannel();
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: C */
    public long mo1733C() {
        return 0L;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: E */
    public long mo1734E(long j8) {
        return 1L;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: G */
    public long mo1736G(long j8, long j9) {
        return 1L;
    }

    @Override // p279g2.InterfaceC7467v0
    /* renamed from: a */
    public void mo8656a() {
        for (InterfaceC7461s0 interfaceC7461s0 : (InterfaceC7461s0[]) this.f20878n) {
            interfaceC7461s0.mo5914a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
    
        if (r6.charAt(r7.length()) == '/') goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0097, code lost:
    
        if (r12.f52741j != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009b A[SYNTHETIC] */
    @Override // p449z7.InterfaceC12495p
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List mo8657b(C12505z c12505z) {
        boolean m11689B;
        AbstractC5444k.m9028h(c12505z, "url");
        long currentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f20878n;
        Set<Map.Entry> entrySet = concurrentHashMap.entrySet();
        AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            AbstractC5444k.m9025e(entry);
            Object key = entry.getKey();
            AbstractC5444k.m9027g(key, "component1(...)");
            String str = (String) key;
            Object value = entry.getValue();
            AbstractC5444k.m9027g(value, "component2(...)");
            C12494o c12494o = (C12494o) value;
            if (c12494o.f52705c <= currentTimeMillis) {
                concurrentHashMap.remove(str, c12494o);
            } else {
                String str2 = c12494o.f52706d;
                boolean z8 = c12494o.f52711i;
                String str3 = c12505z.f52735d;
                if (z8) {
                    m11689B = AbstractC5444k.m9023c(str3, str2);
                } else {
                    Pattern pattern = C12494o.f52699j;
                    m11689B = AbstractC6577C.m11689B(str3, str2);
                }
                if (m11689B) {
                    String m19787b = c12505z.m19787b();
                    String str4 = c12494o.f52707e;
                    if (!m19787b.equals(str4)) {
                        if (AbstractC7056w.m12391I0(m19787b, str4, false)) {
                            if (!AbstractC7056w.m12383A0(str4, "/", false)) {
                            }
                        }
                    }
                    if (c12494o.f52708f) {
                    }
                    if (c12494o == null) {
                        arrayList.add(c12494o);
                    }
                }
            }
            c12494o = null;
            if (c12494o == null) {
            }
        }
        return arrayList;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: c */
    public long mo1754c(long j8) {
        return 0L;
    }

    @Override // p358p.InterfaceC10390F0
    /* renamed from: d */
    public void mo8658d(MenuC10317m menuC10317m, C10319o c10319o) {
        ViewOnKeyListenerC10311g viewOnKeyListenerC10311g = (ViewOnKeyListenerC10311g) this.f20878n;
        viewOnKeyListenerC10311g.f44024r.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC10311g.f44026t;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (menuC10317m == ((C10310f) arrayList.get(i8)).f44006b) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 == -1) {
            return;
        }
        int i9 = i8 + 1;
        viewOnKeyListenerC10311g.f44024r.postAtTime(new RunnableC6729o(this, i9 < arrayList.size() ? (C10310f) arrayList.get(i9) : null, c10319o, menuC10317m, 1), menuC10317m, SystemClock.uptimeMillis() + 200);
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: e */
    public long mo1755e(long j8, long j9) {
        return 0L;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        AbstractC5444k.m9028h(c0937j, "call");
        C7691l c7691l = (C7691l) this.f20878n;
        if (c7691l.m13314z()) {
            c7691l.mo623k(AbstractC4759u.m7903z(iOException));
        }
    }

    @Override // p449z7.InterfaceC12495p
    /* renamed from: g */
    public void mo8659g(C12505z c12505z, List list) {
        AbstractC5444k.m9028h(c12505z, "url");
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C12494o c12494o = (C12494o) it.next();
            StringBuilder m518s = AbstractC0203L.m518s(c12494o.f52706d, "|");
            m518s.append(c12494o.f52707e);
            m518s.append("|");
            m518s.append(c12494o.f52703a);
            String sb = m518s.toString();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f20878n;
            if (c12494o.f52705c <= currentTimeMillis) {
                concurrentHashMap.remove(sb);
            } else {
                concurrentHashMap.put(sb, c12494o);
            }
        }
    }

    /* renamed from: h */
    public void m8660h(int i8, int i9, C1740l c1740l) {
        char c6;
        char c8;
        long j8;
        int i10;
        int i11;
        int i12;
        int i13;
        C5906d c5906d = (C5906d) this.f20878n;
        SparseArray sparseArray = c5906d.f23324c;
        int i14 = 1;
        int i15 = 0;
        if (i8 != 161 && i8 != 163) {
            if (i8 == 165) {
                if (c5906d.f23303J != 2) {
                    return;
                }
                C5905c c5905c = (C5905c) sparseArray.get(c5906d.f23309P);
                if (c5906d.f23312S != 4 || !"V_VP9".equals(c5905c.f23264c)) {
                    c1740l.m3824f(i9, false);
                    return;
                }
                C5642y c5642y = c5906d.f23340p;
                c5642y.m9405K(i9);
                c1740l.mo1759m(c5642y.f22535a, 0, i9, false);
                return;
            }
            if (i8 == 16877) {
                c5906d.m9773e(i8);
                C5905c c5905c2 = c5906d.f23348x;
                int i16 = c5905c2.f23269h;
                if (i16 != 1685485123 && i16 != 1685480259) {
                    c1740l.m3824f(i9, false);
                    return;
                }
                byte[] bArr = new byte[i9];
                c5905c2.f23250P = bArr;
                c1740l.mo1759m(bArr, 0, i9, false);
                return;
            }
            if (i8 == 16981) {
                c5906d.m9773e(i8);
                byte[] bArr2 = new byte[i9];
                c5906d.f23348x.f23271j = bArr2;
                c1740l.mo1759m(bArr2, 0, i9, false);
                return;
            }
            if (i8 == 18402) {
                byte[] bArr3 = new byte[i9];
                c1740l.mo1759m(bArr3, 0, i9, false);
                c5906d.m9773e(i8);
                c5906d.f23348x.f23272k = new C1723H(1, 0, 0, bArr3);
                return;
            }
            if (i8 == 21419) {
                C5642y c5642y2 = c5906d.f23335k;
                Arrays.fill(c5642y2.f22535a, (byte) 0);
                c1740l.mo1759m(c5642y2.f22535a, 4 - i9, i9, false);
                c5642y2.m9408N(0);
                c5906d.f23350z = (int) c5642y2.m9398D();
                return;
            }
            if (i8 == 25506) {
                c5906d.m9773e(i8);
                byte[] bArr4 = new byte[i9];
                c5906d.f23348x.f23273l = bArr4;
                c1740l.mo1759m(bArr4, 0, i9, false);
                return;
            }
            if (i8 != 30322) {
                throw C4670V.m7743a(null, "Unexpected id: " + i8);
            }
            c5906d.m9773e(i8);
            byte[] bArr5 = new byte[i9];
            c5906d.f23348x.f23285x = bArr5;
            c1740l.mo1759m(bArr5, 0, i9, false);
            return;
        }
        int i17 = c5906d.f23303J;
        C5642y c5642y3 = c5906d.f23333i;
        if (i17 == 0) {
            C5907e c5907e = c5906d.f23322b;
            c5906d.f23309P = (int) c5907e.m9782c(c1740l, false, true, 8);
            c5906d.f23310Q = c5907e.f23354c;
            c5906d.f23305L = -9223372036854775807L;
            c5906d.f23303J = 1;
            c5642y3.m9405K(0);
        }
        C5905c c5905c3 = (C5905c) sparseArray.get(c5906d.f23309P);
        if (c5905c3 == null) {
            c1740l.m3824f(i9 - c5906d.f23310Q, false);
            c5906d.f23303J = 0;
            return;
        }
        c5905c3.f23260Z.getClass();
        if (c5906d.f23303J == 1) {
            c5906d.m9775k(c1740l, 3);
            int i18 = (c5642y3.f22535a[2] & 6) >> 1;
            byte b8 = 255;
            if (i18 == 0) {
                c5906d.f23307N = 1;
                int[] iArr = c5906d.f23308O;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                c5906d.f23308O = iArr;
                iArr[0] = (i9 - c5906d.f23310Q) - 3;
            } else {
                c5906d.m9775k(c1740l, 4);
                int i19 = (c5642y3.f22535a[3] & 255) + 1;
                c5906d.f23307N = i19;
                int[] iArr2 = c5906d.f23308O;
                if (iArr2 == null) {
                    iArr2 = new int[i19];
                } else if (iArr2.length < i19) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i19)];
                }
                c5906d.f23308O = iArr2;
                if (i18 == 2) {
                    int i20 = (i9 - c5906d.f23310Q) - 4;
                    int i21 = c5906d.f23307N;
                    Arrays.fill(iArr2, 0, i21, i20 / i21);
                } else {
                    if (i18 != 1) {
                        if (i18 != 3) {
                            throw C4670V.m7743a(null, "Unexpected lacing value: " + i18);
                        }
                        int i22 = 4;
                        int i23 = 0;
                        int i24 = 0;
                        while (true) {
                            int i25 = c5906d.f23307N - i14;
                            if (i23 >= i25) {
                                c6 = 1;
                                c8 = 0;
                                c5906d.f23308O[i25] = ((i9 - c5906d.f23310Q) - i22) - i24;
                                break;
                            }
                            c5906d.f23308O[i23] = i15;
                            int i26 = i22 + 1;
                            c5906d.m9775k(c1740l, i26);
                            if (c5642y3.f22535a[i22] == 0) {
                                throw C4670V.m7743a(null, "No valid varint length mask found");
                            }
                            int i27 = 0;
                            while (true) {
                                if (i27 >= 8) {
                                    j8 = 0;
                                    i10 = i26;
                                    break;
                                }
                                int i28 = 1 << (7 - i27);
                                if ((c5642y3.f22535a[i22] & i28) != 0) {
                                    i10 = i26 + i27;
                                    c5906d.m9775k(c1740l, i10);
                                    j8 = c5642y3.f22535a[i22] & b8 & (~i28);
                                    while (i26 < i10) {
                                        j8 = (j8 << 8) | (c5642y3.f22535a[i26] & b8);
                                        i26++;
                                        b8 = 255;
                                    }
                                    if (i23 > 0) {
                                        j8 -= (1 << ((i27 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i27++;
                                    b8 = 255;
                                }
                            }
                            if (j8 < -2147483648L || j8 > 2147483647L) {
                                break;
                            }
                            int i29 = (int) j8;
                            int[] iArr3 = c5906d.f23308O;
                            if (i23 != 0) {
                                i29 += iArr3[i23 - 1];
                            }
                            iArr3[i23] = i29;
                            i24 += i29;
                            i23++;
                            i22 = i10;
                            b8 = 255;
                            i14 = 1;
                            i15 = 0;
                        }
                        throw C4670V.m7743a(null, "EBML lacing sample size out of range.");
                    }
                    int i30 = 4;
                    int i31 = 0;
                    int i32 = 0;
                    while (true) {
                        i11 = c5906d.f23307N - 1;
                        if (i31 >= i11) {
                            break;
                        }
                        c5906d.f23308O[i31] = 0;
                        while (true) {
                            i12 = i30 + 1;
                            c5906d.m9775k(c1740l, i12);
                            int i33 = c5642y3.f22535a[i30] & 255;
                            int[] iArr4 = c5906d.f23308O;
                            i13 = iArr4[i31] + i33;
                            iArr4[i31] = i13;
                            if (i33 != 255) {
                                break;
                            } else {
                                i30 = i12;
                            }
                        }
                        i32 += i13;
                        i31++;
                        i30 = i12;
                    }
                    c5906d.f23308O[i11] = ((i9 - c5906d.f23310Q) - i30) - i32;
                }
            }
            c6 = 1;
            c8 = 0;
            byte[] bArr6 = c5642y3.f22535a;
            c5906d.f23304K = c5906d.m9777n((bArr6[c6] & 255) | (bArr6[c8] << 8)) + c5906d.f23298E;
            c5906d.f23311R = (c5905c3.f23266e == 2 || (i8 == 163 && (c5642y3.f22535a[2] & 128) == 128)) ? 1 : 0;
            c5906d.f23303J = 2;
            c5906d.f23306M = 0;
        }
        if (i8 == 163) {
            while (true) {
                int i34 = c5906d.f23306M;
                if (i34 >= c5906d.f23307N) {
                    c5906d.f23303J = 0;
                    return;
                } else {
                    c5906d.m9774g(c5905c3, c5906d.f23304K + ((c5906d.f23306M * c5905c3.f23267f) / 1000), c5906d.f23311R, c5906d.m9778o(c1740l, c5905c3, c5906d.f23308O[i34], false), 0);
                    c5906d.f23306M++;
                }
            }
        } else {
            while (true) {
                int i35 = c5906d.f23306M;
                if (i35 >= c5906d.f23307N) {
                    return;
                }
                int[] iArr5 = c5906d.f23308O;
                iArr5[i35] = c5906d.m9778o(c1740l, c5905c3, iArr5[i35], true);
                c5906d.f23306M++;
            }
        }
    }

    @Override // p389s4.InterfaceC10887i
    /* renamed from: i */
    public Object mo8661i(C7491h c7491h) {
        return AbstractC9502Z.m15756j(new C3295L0(((C7583n) this.f20878n).f31313r, 2), c7491h);
    }

    @Override // p003A2.InterfaceC0036E
    /* renamed from: k */
    public void mo68k(InterfaceC0037F interfaceC0037F) {
        C7437g0 c7437g0 = ((C7441i0) this.f20878n).f30643p.f30651r.f30665d;
        C0031B0 mo74o = interfaceC0037F.mo74o();
        ((C7441i0) this.f20878n).f30643p.f30649p.getClass();
        C7449m0 c7449m0 = c7437g0.f30619a;
        synchronized (c7449m0.f30677o) {
            C10173M c10173m = c7449m0.f30679q;
            c10173m.getClass();
            c10173m.m16290n(new C7439h0(mo74o));
        }
        ((C7441i0) this.f20878n).f30643p.f30651r.f30664c.m9241a(4).m9239b();
    }

    /* renamed from: l */
    public C6318d m8662l() {
        InterfaceC6316b interfaceC6316b = (InterfaceC6316b) this.f20878n;
        interfaceC6316b.getClass();
        return new C6318d(interfaceC6316b);
    }

    /* renamed from: m */
    public Typeface m8663m() {
        return (Typeface) this.f20878n;
    }

    @Override // p358p.InterfaceC10390F0
    /* renamed from: n */
    public void mo8664n(MenuC10317m menuC10317m, C10319o c10319o) {
        ((ViewOnKeyListenerC10311g) this.f20878n).f44024r.removeCallbacksAndMessages(menuC10317m);
    }

    /* renamed from: o */
    public Object m8665o() {
        return (Serializable) this.f20878n;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        AbstractC5444k.m9028h(c0937j, "call");
        C7691l c7691l = (C7691l) this.f20878n;
        if (c7691l.m13314z()) {
            c7691l.mo623k(c12476j);
        } else {
            c12476j.close();
        }
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: q */
    public long mo1762q(long j8, long j9) {
        return 0L;
    }

    /* renamed from: r */
    public void m8666r(int i8, long j8) {
        C5906d c5906d = (C5906d) this.f20878n;
        c5906d.getClass();
        if (i8 == 20529) {
            if (j8 == 0) {
                return;
            }
            throw C4670V.m7743a(null, "ContentEncodingOrder " + j8 + " not supported");
        }
        if (i8 == 20530) {
            if (j8 == 1) {
                return;
            }
            throw C4670V.m7743a(null, "ContentEncodingScope " + j8 + " not supported");
        }
        switch (i8) {
            case 131:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23266e = (int) j8;
                return;
            case 136:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23258X = j8 == 1;
                return;
            case 155:
                c5906d.f23305L = c5906d.m9777n(j8);
                return;
            case 159:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23251Q = (int) j8;
                return;
            case 176:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23275n = (int) j8;
                return;
            case 179:
                c5906d.m9772c(i8);
                c5906d.f23299F.m1011a(c5906d.m9777n(j8));
                return;
            case 186:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23276o = (int) j8;
                return;
            case 215:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23265d = (int) j8;
                return;
            case 231:
                c5906d.f23298E = c5906d.m9777n(j8);
                return;
            case 238:
                c5906d.f23312S = (int) j8;
                return;
            case 241:
                if (c5906d.f23301H) {
                    return;
                }
                c5906d.m9772c(i8);
                c5906d.f23300G.m1011a(j8);
                c5906d.f23301H = true;
                return;
            case 251:
                c5906d.f23313T = true;
                return;
            case 16871:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23269h = (int) j8;
                return;
            case 16980:
                if (j8 == 3) {
                    return;
                }
                throw C4670V.m7743a(null, "ContentCompAlgo " + j8 + " not supported");
            case 17029:
                if (j8 < 1 || j8 > 2) {
                    throw C4670V.m7743a(null, "DocTypeReadVersion " + j8 + " not supported");
                }
                return;
            case 17143:
                if (j8 == 1) {
                    return;
                }
                throw C4670V.m7743a(null, "EBMLReadVersion " + j8 + " not supported");
            case 18401:
                if (j8 == 5) {
                    return;
                }
                throw C4670V.m7743a(null, "ContentEncAlgo " + j8 + " not supported");
            case 18408:
                if (j8 == 1) {
                    return;
                }
                throw C4670V.m7743a(null, "AESSettingsCipherMode " + j8 + " not supported");
            case 21420:
                c5906d.f23294A = j8 + c5906d.f23343s;
                return;
            case 21432:
                int i9 = (int) j8;
                c5906d.m9773e(i8);
                if (i9 == 0) {
                    c5906d.f23348x.f23286y = 0;
                    return;
                }
                if (i9 == 1) {
                    c5906d.f23348x.f23286y = 2;
                    return;
                } else if (i9 == 3) {
                    c5906d.f23348x.f23286y = 1;
                    return;
                } else {
                    if (i9 != 15) {
                        return;
                    }
                    c5906d.f23348x.f23286y = 3;
                    return;
                }
            case 21680:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23278q = (int) j8;
                return;
            case 21682:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23280s = (int) j8;
                return;
            case 21690:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23279r = (int) j8;
                return;
            case 21930:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23257W = j8 == 1;
                return;
            case 21938:
                c5906d.m9773e(i8);
                C5905c c5905c = c5906d.f23348x;
                c5905c.f23287z = true;
                c5905c.f23277p = (int) j8;
                return;
            case 21998:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23268g = (int) j8;
                return;
            case 22186:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23254T = j8;
                return;
            case 22203:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23255U = j8;
                return;
            case 25188:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23252R = (int) j8;
                return;
            case 30114:
                c5906d.f23314U = j8;
                return;
            case 30321:
                c5906d.m9773e(i8);
                int i10 = (int) j8;
                if (i10 == 0) {
                    c5906d.f23348x.f23281t = 0;
                    return;
                }
                if (i10 == 1) {
                    c5906d.f23348x.f23281t = 1;
                    return;
                } else if (i10 == 2) {
                    c5906d.f23348x.f23281t = 2;
                    return;
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    c5906d.f23348x.f23281t = 3;
                    return;
                }
            case 2352003:
                c5906d.m9773e(i8);
                c5906d.f23348x.f23267f = (int) j8;
                return;
            case 2807729:
                c5906d.f23344t = j8;
                return;
            default:
                switch (i8) {
                    case 21945:
                        c5906d.m9773e(i8);
                        int i11 = (int) j8;
                        if (i11 == 1) {
                            c5906d.f23348x.f23237C = 2;
                            return;
                        } else {
                            if (i11 != 2) {
                                return;
                            }
                            c5906d.f23348x.f23237C = 1;
                            return;
                        }
                    case 21946:
                        c5906d.m9773e(i8);
                        int m7775i = C4689h.m7775i((int) j8);
                        if (m7775i != -1) {
                            c5906d.f23348x.f23236B = m7775i;
                            return;
                        }
                        return;
                    case 21947:
                        c5906d.m9773e(i8);
                        c5906d.f23348x.f23287z = true;
                        int m7774h = C4689h.m7774h((int) j8);
                        if (m7774h != -1) {
                            c5906d.f23348x.f23235A = m7774h;
                            return;
                        }
                        return;
                    case 21948:
                        c5906d.m9773e(i8);
                        c5906d.f23348x.f23238D = (int) j8;
                        return;
                    case 21949:
                        c5906d.m9773e(i8);
                        c5906d.f23348x.f23239E = (int) j8;
                        return;
                    default:
                        return;
                }
        }
    }

    /* renamed from: s */
    public void m8667s(Exception exc) {
        AbstractC5622e.m9358e("MediaCodecAudioRenderer", "Audio sink error", exc);
        C7541b c7541b = ((C7746B) this.f20878n).f31655U0;
        Handler handler = (Handler) c7541b.f31039m;
        if (handler != null) {
            handler.post(new RunnableC7756f(c7541b, exc, 1));
        }
    }

    @Override // p279g2.InterfaceC7467v0
    public int size() {
        return ((InterfaceC7461s0[]) this.f20878n).length;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: t */
    public long mo1763t(long j8, long j9) {
        return -9223372036854775807L;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: u */
    public C8981j mo1764u(long j8) {
        return (C8981j) this.f20878n;
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        switch (this.f20877m) {
            case 8:
                ((C7441i0) this.f20878n).f30643p.f30651r.f30664c.m9241a(3).m9239b();
                break;
            default:
                C10281k c10281k = (C10281k) this.f20878n;
                c10281k.f43825C.mo161v(c10281k);
                break;
        }
    }

    /* renamed from: w */
    public void m8668w() {
        C10281k c10281k = (C10281k) this.f20878n;
        int i8 = c10281k.f43826D - 1;
        c10281k.f43826D = i8;
        if (i8 > 0) {
            return;
        }
        int i9 = 0;
        for (C10287q c10287q : c10281k.f43828F) {
            c10287q.m16413c();
            i9 += c10287q.f43894U.f58a;
        }
        C4708q0[] c4708q0Arr = new C4708q0[i9];
        int i10 = 0;
        for (C10287q c10287q2 : c10281k.f43828F) {
            c10287q2.m16413c();
            int i11 = c10287q2.f43894U.f58a;
            int i12 = 0;
            while (i12 < i11) {
                c10287q2.m16413c();
                c4708q0Arr[i10] = c10287q2.f43894U.m43a(i12);
                i12++;
                i10++;
            }
        }
        c10281k.f43827E = new C0031B0(c4708q0Arr);
        c10281k.f43825C.mo68k(c10281k);
    }

    /* renamed from: x */
    public void m8669x(InterfaceC6316b interfaceC6316b) {
        this.f20878n = interfaceC6316b;
    }

    /* renamed from: y */
    public void m8670y(int i8, long j8, long j9) {
        C5906d c5906d = (C5906d) this.f20878n;
        AbstractC3489c.m6427G(c5906d.f23329e0);
        if (i8 == 160) {
            c5906d.f23313T = false;
            c5906d.f23314U = 0L;
            return;
        }
        if (i8 != 174) {
            if (i8 == 187) {
                c5906d.f23301H = false;
                return;
            }
            if (i8 == 19899) {
                c5906d.f23350z = -1;
                c5906d.f23294A = -1L;
                return;
            }
            if (i8 == 20533) {
                c5906d.m9773e(i8);
                c5906d.f23348x.f23270i = true;
                return;
            }
            if (i8 == 21968) {
                c5906d.m9773e(i8);
                c5906d.f23348x.f23287z = true;
                return;
            }
            if (i8 == 408125543) {
                long j10 = c5906d.f23343s;
                if (j10 != -1 && j10 != j8) {
                    throw C4670V.m7743a(null, "Multiple Segment elements not supported");
                }
                c5906d.f23343s = j8;
                c5906d.f23342r = j9;
                return;
            }
            if (i8 == 475249515) {
                c5906d.f23299F = new C0428b(1, false);
                c5906d.f23300G = new C0428b(1, false);
                return;
            } else {
                if (i8 == 524531317 && !c5906d.f23349y) {
                    if (c5906d.f23326d && c5906d.f23296C != -1) {
                        c5906d.f23295B = true;
                        return;
                    } else {
                        c5906d.f23329e0.mo239K(new C1748t(c5906d.f23346v));
                        c5906d.f23349y = true;
                        return;
                    }
                }
                return;
            }
        }
        C5905c c5905c = new C5905c();
        c5905c.f23275n = -1;
        c5905c.f23276o = -1;
        c5905c.f23277p = -1;
        c5905c.f23278q = -1;
        c5905c.f23279r = -1;
        c5905c.f23280s = 0;
        c5905c.f23281t = -1;
        c5905c.f23282u = 0.0f;
        c5905c.f23283v = 0.0f;
        c5905c.f23284w = 0.0f;
        c5905c.f23285x = null;
        c5905c.f23286y = -1;
        c5905c.f23287z = false;
        c5905c.f23235A = -1;
        c5905c.f23236B = -1;
        c5905c.f23237C = -1;
        c5905c.f23238D = 1000;
        c5905c.f23239E = 200;
        c5905c.f23240F = -1.0f;
        c5905c.f23241G = -1.0f;
        c5905c.f23242H = -1.0f;
        c5905c.f23243I = -1.0f;
        c5905c.f23244J = -1.0f;
        c5905c.f23245K = -1.0f;
        c5905c.f23246L = -1.0f;
        c5905c.f23247M = -1.0f;
        c5905c.f23248N = -1.0f;
        c5905c.f23249O = -1.0f;
        c5905c.f23251Q = 1;
        c5905c.f23252R = -1;
        c5905c.f23253S = 8000;
        c5905c.f23254T = 0L;
        c5905c.f23255U = 0L;
        c5905c.f23258X = true;
        c5905c.f23259Y = "eng";
        c5906d.f23348x = c5905c;
        c5905c.f23261a = c5906d.f23347w;
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: z */
    public boolean mo1767z() {
        return true;
    }

    public /* synthetic */ C5179E(int i8, boolean z8) {
        this.f20877m = i8;
    }

    public C5179E(InterfaceC7461s0[] interfaceC7461s0Arr) {
        this.f20877m = 7;
        this.f20878n = (InterfaceC7461s0[]) Arrays.copyOf(interfaceC7461s0Arr, interfaceC7461s0Arr.length);
        for (int i8 = 0; i8 < interfaceC7461s0Arr.length; i8++) {
            ((InterfaceC7461s0[]) this.f20878n)[i8].mo5922r(i8, C7557r.f31200d, C5612B.f22435a);
        }
    }

    public C5179E(int i8) {
        this.f20877m = i8;
        switch (i8) {
            case 24:
                this.f20878n = new C10274d(5, 1.0f, false);
                break;
            case 25:
            default:
                this.f20878n = new ConcurrentHashMap();
                break;
            case 26:
                this.f20878n = new SparseArray();
                break;
        }
    }

    @Override // p308j2.InterfaceC8919h
    /* renamed from: j */
    public long mo1757j(long j8, long j9) {
        return j9;
    }
}
