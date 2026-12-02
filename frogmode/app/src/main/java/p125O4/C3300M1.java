package p125O4;

import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p005A4.AbstractC0165m;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1127I;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5884h;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p349o.AbstractC10303E;

/* renamed from: O4.M1 */
/* loaded from: classes3.dex */
public final class C3300M1 implements InterfaceC5884h {

    /* renamed from: m */
    public final C3382f3 f11855m;

    /* renamed from: n */
    public byte[] f11856n;

    /* renamed from: o */
    public int f11857o;

    /* renamed from: p */
    public boolean f11858p;

    /* renamed from: q */
    public Uri f11859q;

    /* renamed from: r */
    public Map f11860r = C1119A.f3913m;

    public C3300M1(C3382f3 c3382f3) {
        this.f11855m = c3382f3;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        Uri uri = this.f11859q;
        return uri == null ? this.f11855m.mo342D() : uri;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "buffer");
        byte[] bArr2 = this.f11856n;
        if (bArr2 == null) {
            return this.f11855m.mo343N(bArr, i8, i9);
        }
        int i10 = this.f11857o;
        if (i10 >= bArr2.length) {
            return -1;
        }
        int min = Math.min(i9, bArr2.length - i10);
        int i11 = this.f11857o;
        AbstractC1145n.m2264X(i8, i11, i11 + min, bArr2, bArr);
        this.f11857o += min;
        return min;
    }

    /* renamed from: a */
    public final byte[] m5857a(long j8) {
        if (j8 > 2097152) {
            throw new IOException("Playlist exceeds the 2097152 byte safety limit");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(32768);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int mo343N = this.f11855m.mo343N(bArr, 0, 16384);
                if (mo343N == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    AbstractC5444k.m9027g(byteArray, "use(...)");
                    return byteArray;
                }
                if (mo343N > 0) {
                    if (byteArrayOutputStream.size() + mo343N > 2097152) {
                        throw new IOException("Playlist exceeds the 2097152 byte safety limit");
                    }
                    byteArrayOutputStream.write(bArr, 0, mo343N);
                }
            }
        } finally {
        }
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f11856n = null;
        this.f11857o = 0;
        this.f11859q = null;
        this.f11860r = C1119A.f3913m;
        if (this.f11858p) {
            this.f11858p = false;
            this.f11855m.close();
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return !this.f11860r.isEmpty() ? this.f11860r : this.f11855m.mo344r();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        AbstractC5444k.m9028h(interfaceC5874I, "transferListener");
        this.f11855m.mo345s(interfaceC5874I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        Throwable th;
        Object obj;
        String str;
        Long m12395M0;
        String str2;
        byte[] bArr;
        int length;
        int i8;
        C3382f3 c3382f3 = this.f11855m;
        AbstractC5444k.m9028h(c5889m, "dataSpec");
        this.f11856n = null;
        this.f11857o = 0;
        this.f11859q = null;
        this.f11860r = C1119A.f3913m;
        this.f11858p = false;
        try {
            c3382f3.close();
        } catch (Throwable th2) {
            AbstractC4759u.m7903z(th2);
        }
        long mo346w = c3382f3.mo346w(c5889m);
        this.f11858p = true;
        if (c5889m.f23184f == 0) {
            Uri uri = c5889m.f23179a;
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            if (AbstractC7056w.m12383A0(path, ".m3u8", true)) {
                try {
                    byte[] m5857a = m5857a(mo346w);
                    String str3 = new String(m5857a, AbstractC7034a.f28352a);
                    String host = uri.getHost();
                    String str4 = host != null ? host : "";
                    List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2297I0(AbstractC3265D2.m5795Z(str3, str4)));
                    if (m2295G0.isEmpty()) {
                        th = null;
                    } else {
                        List m5795Z = AbstractC3265D2.m5795Z(str3, str4);
                        Integer valueOf = Integer.valueOf(m5795Z.size());
                        List list = m5795Z;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            i8 = 0;
                        } else {
                            Iterator it = list.iterator();
                            i8 = 0;
                            while (it.hasNext()) {
                                if (((String) it.next()) != null && (i8 = i8 + 1) < 0) {
                                    AbstractC1148q.m2352o0();
                                    throw null;
                                }
                            }
                        }
                        Integer valueOf2 = Integer.valueOf(i8);
                        int intValue = valueOf.intValue();
                        int intValue2 = valueOf2.intValue();
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        String str5 = AbstractC7049p.m12354c1(str4) ? "unknown" : str4;
                        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(m2295G0, 5), ",", null, null, 0, null, null, 62);
                        int size = m2295G0.size();
                        th = null;
                        StringBuilder sb = new StringBuilder("Playlist serves media elsewhere host=");
                        sb.append((Object) str5);
                        sb.append(" from=");
                        sb.append(m2306R0);
                        sb.append(" hosts=");
                        AbstractC5147m.m8424C(sb, size, " uris=", intValue, " foreignUris=");
                        AbstractC10303E.m16441E(sb, intValue2, c3057n0);
                    }
                    C7047n c7047n = AbstractC3304N1.f11881a;
                    if (AbstractC7056w.m12391I0(str3, "#EXTM3U", false)) {
                        List m12370s1 = AbstractC7049p.m12370s1(str3, new String[]{"\n"}, 0, 6);
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12370s1, 10));
                        Iterator it2 = m12370s1.iterator();
                        while (it2.hasNext()) {
                            AbstractC0165m.m382E((String) it2.next(), arrayList);
                        }
                        int size2 = arrayList.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                obj = th;
                                break;
                            }
                            obj = arrayList.get(i9);
                            i9++;
                            if (AbstractC7056w.m12391I0((String) obj, "#EXT-X-KEY:", false)) {
                                break;
                            }
                        }
                        String str6 = (String) obj;
                        if (str6 != null && AbstractC7049p.m12340O0(str6, "METHOD=AES-128", true) && !AbstractC7049p.m12340O0(str6, ",IV=", true)) {
                            HashMap hashMap = new HashMap();
                            Iterator it3 = m12370s1.iterator();
                            int i10 = 0;
                            while (true) {
                                if (it3.hasNext()) {
                                    Object next = it3.next();
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        AbstractC1148q.m2353p0();
                                        throw th;
                                    }
                                    String obj2 = AbstractC7049p.m12333E1((String) next).toString();
                                    if (obj2.length() != 0 && !AbstractC7056w.m12391I0(obj2, "#", false)) {
                                        C7045l m12323b = AbstractC3304N1.f11881a.m12323b(obj2, 0);
                                        if (m12323b == null || (str = (String) ((C1127I) m12323b.m12317a()).get(1)) == null || (m12395M0 = AbstractC7056w.m12395M0(str)) == null) {
                                            break;
                                        }
                                        hashMap.put(Integer.valueOf(i10), m12395M0);
                                    }
                                    i10 = i11;
                                } else if (!hashMap.isEmpty()) {
                                    String str7 = AbstractC7049p.m12340O0(str3, "\r\n", false) ? "\r\n" : "\n";
                                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m12370s1, 10));
                                    int i12 = 0;
                                    for (Object obj3 : m12370s1) {
                                        int i13 = i12 + 1;
                                        if (i12 < 0) {
                                            AbstractC1148q.m2353p0();
                                            throw th;
                                        }
                                        String str8 = (String) obj3;
                                        Long l8 = (Long) hashMap.get(Integer.valueOf(i12));
                                        if (l8 != null) {
                                            str8 = str6 + ",IV=" + "0x".concat(String.format("%032x", Arrays.copyOf(new Object[]{l8}, 1))) + str7 + str8;
                                        }
                                        arrayList2.add(str8);
                                        i12 = i13;
                                    }
                                    str2 = AbstractC1147p.m2306R0(arrayList2, "\n", null, null, 0, null, null, 62);
                                }
                            }
                        }
                    }
                    str2 = th;
                    if (str2 != 0) {
                        byte[] bytes = str2.getBytes(AbstractC7034a.f28352a);
                        AbstractC5444k.m9027g(bytes, "getBytes(...)");
                        bArr = bytes;
                    } else {
                        bArr = th;
                    }
                    if (bArr == 0) {
                        this.f11856n = m5857a;
                        length = m5857a.length;
                    } else {
                        this.f11859q = c3382f3.mo342D();
                        this.f11860r = c3382f3.mo344r();
                        c3382f3.close();
                        this.f11858p = false;
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        if (AbstractC7049p.m12354c1(str4)) {
                            str4 = "unknown";
                        }
                        int length2 = m5857a.length;
                        int length3 = bArr.length;
                        StringBuilder sb2 = new StringBuilder("Kwik playlist IVs made explicit host=");
                        sb2.append((Object) str4);
                        sb2.append(" bytes=");
                        sb2.append(length2);
                        sb2.append(" rewrittenBytes=");
                        AbstractC10303E.m16441E(sb2, length3, c3057n02);
                        this.f11856n = bArr;
                        length = bArr.length;
                    }
                    return length;
                } catch (Exception e3) {
                    if (!this.f11858p) {
                        throw e3;
                    }
                    this.f11858p = false;
                    try {
                        c3382f3.close();
                        throw e3;
                    } catch (Throwable th3) {
                        AbstractC4759u.m7903z(th3);
                        throw e3;
                    }
                }
            }
        }
        return mo346w;
    }
}
