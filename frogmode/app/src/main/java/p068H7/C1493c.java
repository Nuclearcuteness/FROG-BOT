package p068H7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p100L4.C2792A;
import p136P7.AbstractC3580b;
import p136P7.C3569E;
import p136P7.C3588j;
import p136P7.C3591m;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;

/* renamed from: H7.c */
/* loaded from: classes.dex */
public final class C1493c {

    /* renamed from: a */
    public final /* synthetic */ int f5231a;

    /* renamed from: b */
    public int f5232b;

    /* renamed from: c */
    public int f5233c;

    /* renamed from: d */
    public int f5234d;

    /* renamed from: e */
    public int f5235e;

    /* renamed from: f */
    public final Object f5236f;

    /* renamed from: g */
    public final Object f5237g;

    /* renamed from: h */
    public Object f5238h;

    public C1493c(int i8) {
        this.f5231a = 1;
        this.f5236f = new C2792A(16);
        if (i8 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f5233c = i8;
        this.f5237g = new HashMap(0, 0.75f);
        this.f5238h = new LinkedHashSet();
    }

    /* renamed from: a */
    public int m3198a(int i8) {
        int i9;
        int i10 = 0;
        if (i8 > 0) {
            int length = ((C1492b[]) this.f5238h).length;
            while (true) {
                length--;
                i9 = this.f5233c;
                if (length < i9 || i8 <= 0) {
                    break;
                }
                C1492b c1492b = ((C1492b[]) this.f5238h)[length];
                AbstractC5444k.m9025e(c1492b);
                int i11 = c1492b.f5230c;
                i8 -= i11;
                this.f5235e -= i11;
                this.f5234d--;
                i10++;
            }
            C1492b[] c1492bArr = (C1492b[]) this.f5238h;
            System.arraycopy(c1492bArr, i9 + 1, c1492bArr, i9 + 1 + i10, this.f5234d);
            this.f5233c += i10;
        }
        return i10;
    }

    /* renamed from: b */
    public Object m3199b(Object obj) {
        synchronized (((C2792A) this.f5236f)) {
            Object obj2 = ((HashMap) this.f5237g).get(obj);
            if (obj2 == null) {
                this.f5235e++;
                return null;
            }
            ((LinkedHashSet) this.f5238h).remove(obj);
            ((LinkedHashSet) this.f5238h).add(obj);
            this.f5234d++;
            return obj2;
        }
    }

    /* renamed from: c */
    public C3591m m3200c(int i8) {
        if (i8 >= 0) {
            C1492b[] c1492bArr = AbstractC1495e.f5247a;
            if (i8 <= c1492bArr.length - 1) {
                return c1492bArr[i8].f5228a;
            }
        }
        int length = this.f5233c + 1 + (i8 - AbstractC1495e.f5247a.length);
        if (length >= 0) {
            C1492b[] c1492bArr2 = (C1492b[]) this.f5238h;
            if (length < c1492bArr2.length) {
                C1492b c1492b = c1492bArr2[length];
                AbstractC5444k.m9025e(c1492b);
                return c1492b.f5228a;
            }
        }
        throw new IOException("Header index too large " + (i8 + 1));
    }

    /* renamed from: d */
    public void m3201d(C1492b c1492b) {
        ((ArrayList) this.f5236f).add(c1492b);
        int i8 = this.f5232b;
        int i9 = c1492b.f5230c;
        if (i9 > i8) {
            AbstractC1145n.m2273g0(r7, null, 0, ((C1492b[]) this.f5238h).length);
            this.f5233c = ((C1492b[]) this.f5238h).length - 1;
            this.f5234d = 0;
            this.f5235e = 0;
            return;
        }
        m3198a((this.f5235e + i9) - i8);
        int i10 = this.f5234d + 1;
        C1492b[] c1492bArr = (C1492b[]) this.f5238h;
        if (i10 > c1492bArr.length) {
            C1492b[] c1492bArr2 = new C1492b[c1492bArr.length * 2];
            System.arraycopy(c1492bArr, 0, c1492bArr2, c1492bArr.length, c1492bArr.length);
            this.f5233c = ((C1492b[]) this.f5238h).length - 1;
            this.f5238h = c1492bArr2;
        }
        int i11 = this.f5233c;
        this.f5233c = i11 - 1;
        ((C1492b[]) this.f5238h)[i11] = c1492b;
        this.f5234d++;
        this.f5235e += i9;
    }

    /* renamed from: e */
    public Object m3202e(Object obj, Object obj2) {
        Object put;
        if (obj == null) {
            throw null;
        }
        synchronized (((C2792A) this.f5236f)) {
            try {
                this.f5232b = m3206i() + 1;
                put = ((HashMap) this.f5237g).put(obj, obj2);
                if (put != null) {
                    this.f5232b = m3206i() - 1;
                }
                if (((LinkedHashSet) this.f5238h).contains(obj)) {
                    ((LinkedHashSet) this.f5238h).remove(obj);
                }
                ((LinkedHashSet) this.f5238h).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        m3207j(this.f5233c);
        return put;
    }

    /* renamed from: f */
    public C3591m m3203f() {
        int i8;
        C3569E c3569e = (C3569E) this.f5237g;
        byte m6571e = c3569e.m6571e();
        byte[] bArr = AbstractC0387c.f1313a;
        int i9 = m6571e & 255;
        int i10 = 0;
        boolean z8 = (m6571e & 128) == 128;
        long m3204g = m3204g(i9, 127);
        if (!z8) {
            return c3569e.m6573i(m3204g);
        }
        C3588j c3588j = new C3588j();
        int[] iArr = AbstractC1487C.f5215a;
        AbstractC5444k.m9028h(c3569e, "source");
        C1486B c1486b = AbstractC1487C.f5217c;
        C1486B c1486b2 = c1486b;
        int i11 = 0;
        for (long j8 = 0; j8 < m3204g; j8++) {
            byte m6571e2 = c3569e.m6571e();
            byte[] bArr2 = AbstractC0387c.f1313a;
            i10 = (i10 << 8) | (m6571e2 & 255);
            i11 += 8;
            while (i11 >= 8) {
                C1486B[] c1486bArr = (C1486B[]) c1486b2.f5214o;
                AbstractC5444k.m9025e(c1486bArr);
                c1486b2 = c1486bArr[(i10 >>> (i11 - 8)) & 255];
                AbstractC5444k.m9025e(c1486b2);
                if (((C1486B[]) c1486b2.f5214o) == null) {
                    c3588j.m6657Z(c1486b2.f5212m);
                    i11 -= c1486b2.f5213n;
                    c1486b2 = c1486b;
                } else {
                    i11 -= 8;
                }
            }
        }
        while (i11 > 0) {
            C1486B[] c1486bArr2 = (C1486B[]) c1486b2.f5214o;
            AbstractC5444k.m9025e(c1486bArr2);
            C1486B c1486b3 = c1486bArr2[(i10 << (8 - i11)) & 255];
            AbstractC5444k.m9025e(c1486b3);
            if (((C1486B[]) c1486b3.f5214o) != null || (i8 = c1486b3.f5213n) > i11) {
                break;
            }
            c3588j.m6657Z(c1486b3.f5212m);
            i11 -= i8;
            c1486b2 = c1486b;
        }
        return c3588j.m6641B(c3588j.f12991n);
    }

    /* renamed from: g */
    public int m3204g(int i8, int i9) {
        int i10 = i8 & i9;
        if (i10 < i9) {
            return i10;
        }
        int i11 = 0;
        while (true) {
            byte m6571e = ((C3569E) this.f5237g).m6571e();
            byte[] bArr = AbstractC0387c.f1313a;
            int i12 = m6571e & 255;
            if ((m6571e & 128) == 0) {
                return i9 + (i12 << i11);
            }
            i9 += (m6571e & Byte.MAX_VALUE) << i11;
            i11 += 7;
        }
    }

    /* renamed from: h */
    public Object m3205h(Object obj) {
        Object remove;
        synchronized (((C2792A) this.f5236f)) {
            remove = ((HashMap) this.f5237g).remove(obj);
            ((LinkedHashSet) this.f5238h).remove(obj);
            if (remove != null) {
                this.f5232b = m3206i() - 1;
            }
        }
        return remove;
    }

    /* renamed from: i */
    public int m3206i() {
        int i8;
        synchronized (((C2792A) this.f5236f)) {
            i8 = this.f5232b;
        }
        return i8;
    }

    /* renamed from: j */
    public void m3207j(int i8) {
        Object obj;
        Object obj2;
        while (true) {
            synchronized (((C2792A) this.f5236f)) {
                try {
                    if (m3206i() >= 0) {
                        if (((HashMap) this.f5237g).isEmpty() && m3206i() != 0) {
                            break;
                        }
                        if (((HashMap) this.f5237g).isEmpty() != ((LinkedHashSet) this.f5238h).isEmpty()) {
                            break;
                        }
                        if (m3206i() <= i8 || ((HashMap) this.f5237g).isEmpty()) {
                            obj = null;
                            obj2 = null;
                        } else {
                            obj = AbstractC1147p.m2298J0((LinkedHashSet) this.f5238h);
                            obj2 = ((HashMap) this.f5237g).get(obj);
                            if (obj2 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            AbstractC5433A.m9009c((HashMap) this.f5237g).remove(obj);
                            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f5238h;
                            AbstractC5433A.m9007a(linkedHashSet);
                            linkedHashSet.remove(obj);
                            int m3206i = m3206i();
                            AbstractC5444k.m9025e(obj);
                            this.f5232b = m3206i - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (obj == null && obj2 == null) {
                return;
            }
            AbstractC5444k.m9025e(obj);
            AbstractC5444k.m9025e(obj2);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public String toString() {
        String str;
        switch (this.f5231a) {
            case 1:
                synchronized (((C2792A) this.f5236f)) {
                    try {
                        int i8 = this.f5234d;
                        int i9 = this.f5235e + i8;
                        str = "LruCache[maxSize=" + this.f5233c + ",hits=" + this.f5234d + ",misses=" + this.f5235e + ",hitRate=" + (i9 != 0 ? (i8 * 100) / i9 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C1493c(C1511u c1511u) {
        this.f5231a = 0;
        this.f5232b = 4096;
        this.f5236f = new ArrayList();
        this.f5237g = AbstractC3580b.m6625c(c1511u);
        this.f5238h = new C1492b[8];
        this.f5233c = 7;
    }
}
