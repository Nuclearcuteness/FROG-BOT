package p047F3;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p081J3.InterfaceC1905d;
import p081J3.InterfaceC1906e;
import p195W6.AbstractC5444k;

/* renamed from: F3.r */
/* loaded from: classes.dex */
public final class C1079r implements InterfaceC1906e, InterfaceC1905d, AutoCloseable {

    /* renamed from: u */
    public static final TreeMap f3821u = new TreeMap();

    /* renamed from: m */
    public final int f3822m;

    /* renamed from: n */
    public volatile String f3823n;

    /* renamed from: o */
    public final long[] f3824o;

    /* renamed from: p */
    public final double[] f3825p;

    /* renamed from: q */
    public final String[] f3826q;

    /* renamed from: r */
    public final byte[][] f3827r;

    /* renamed from: s */
    public final int[] f3828s;

    /* renamed from: t */
    public int f3829t;

    public C1079r(int i8) {
        this.f3822m = i8;
        int i9 = i8 + 1;
        this.f3828s = new int[i9];
        this.f3824o = new long[i9];
        this.f3825p = new double[i9];
        this.f3826q = new String[i9];
        this.f3827r = new byte[i9][];
    }

    /* renamed from: c */
    public static final C1079r m2161c(int i8, String str) {
        AbstractC5444k.m9028h(str, "query");
        TreeMap treeMap = f3821u;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i8));
            if (ceilingEntry == null) {
                C1079r c1079r = new C1079r(i8);
                c1079r.f3823n = str;
                c1079r.f3829t = i8;
                return c1079r;
            }
            treeMap.remove(ceilingEntry.getKey());
            C1079r c1079r2 = (C1079r) ceilingEntry.getValue();
            c1079r2.getClass();
            c1079r2.f3823n = str;
            c1079r2.f3829t = i8;
            return c1079r2;
        }
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: C */
    public final void mo2162C(int i8, long j8) {
        this.f3828s[i8] = 2;
        this.f3824o[i8] = j8;
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: I */
    public final void mo2163I(int i8, byte[] bArr) {
        this.f3828s[i8] = 5;
        this.f3827r[i8] = bArr;
    }

    @Override // p081J3.InterfaceC1906e
    /* renamed from: b */
    public final String mo2164b() {
        String str = this.f3823n;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p081J3.InterfaceC1906e
    /* renamed from: e */
    public final void mo2165e(InterfaceC1905d interfaceC1905d) {
        int i8 = this.f3829t;
        if (1 > i8) {
            return;
        }
        int i9 = 1;
        while (true) {
            int i10 = this.f3828s[i9];
            if (i10 == 1) {
                interfaceC1905d.mo2169n(i9);
            } else if (i10 == 2) {
                interfaceC1905d.mo2162C(i9, this.f3824o[i9]);
            } else if (i10 == 3) {
                interfaceC1905d.mo2168k(this.f3825p[i9], i9);
            } else if (i10 == 4) {
                String str = this.f3826q[i9];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC1905d.mo2166h(i9, str);
            } else if (i10 == 5) {
                byte[] bArr = this.f3827r[i9];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC1905d.mo2163I(i9, bArr);
            }
            if (i9 == i8) {
                return;
            } else {
                i9++;
            }
        }
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: h */
    public final void mo2166h(int i8, String str) {
        AbstractC5444k.m9028h(str, "value");
        this.f3828s[i8] = 4;
        this.f3826q[i8] = str;
    }

    /* renamed from: i */
    public final void m2167i() {
        TreeMap treeMap = f3821u;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f3822m), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                AbstractC5444k.m9027g(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i8 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i8;
                }
            }
        }
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: k */
    public final void mo2168k(double d8, int i8) {
        this.f3828s[i8] = 3;
        this.f3825p[i8] = d8;
    }

    @Override // p081J3.InterfaceC1905d
    /* renamed from: n */
    public final void mo2169n(int i8) {
        this.f3828s[i8] = 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
