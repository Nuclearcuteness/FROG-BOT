package p125O4;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.C1119A;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5884h;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: O4.f3 */
/* loaded from: classes3.dex */
public final class C3382f3 implements InterfaceC5884h {

    /* renamed from: s */
    public static final AtomicInteger f12210s = new AtomicInteger(0);

    /* renamed from: m */
    public final C3460w1 f12211m;

    /* renamed from: n */
    public final InterfaceC5040a f12212n;

    /* renamed from: o */
    public byte[] f12213o;

    /* renamed from: p */
    public int f12214p;

    /* renamed from: q */
    public Uri f12215q;

    /* renamed from: r */
    public boolean f12216r;

    public C3382f3(C3460w1 c3460w1, InterfaceC5040a interfaceC5040a) {
        this.f12211m = c3460w1;
        this.f12212n = interfaceC5040a;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        Uri uri = this.f12215q;
        return uri == null ? this.f12211m.mo342D() : uri;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "buffer");
        byte[] bArr2 = this.f12213o;
        if (bArr2 == null) {
            return this.f12211m.mo343N(bArr, i8, i9);
        }
        int i10 = this.f12214p;
        if (i10 >= bArr2.length) {
            return -1;
        }
        int min = Math.min(i9, bArr2.length - i10);
        int i11 = this.f12214p;
        AbstractC1145n.m2264X(i8, i11, i11 + min, bArr2, bArr);
        this.f12214p += min;
        return min;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f12213o = null;
        this.f12214p = 0;
        this.f12215q = null;
        if (this.f12216r) {
            this.f12216r = false;
            this.f12211m.close();
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        if (this.f12213o != null) {
            return C1119A.f3913m;
        }
        Map mo344r = this.f12211m.mo344r();
        AbstractC5444k.m9027g(mo344r, "getResponseHeaders(...)");
        return mo344r;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        AbstractC5444k.m9028h(interfaceC5874I, "transferListener");
        this.f12211m.mo345s(interfaceC5874I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        byte[] m7903z;
        C3460w1 c3460w1 = this.f12211m;
        AbstractC5444k.m9028h(c5889m, "dataSpec");
        this.f12213o = null;
        this.f12214p = 0;
        this.f12215q = null;
        this.f12216r = false;
        try {
            c3460w1.close();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        String str = (String) this.f12212n.mo15a();
        if (str != null) {
            if (!AbstractC7056w.m12391I0(str, "uniquestream:", false)) {
                str = null;
            }
            if (str != null) {
                String m12363l1 = AbstractC7049p.m12363l1(str, "uniquestream:");
                if (m12363l1.length() == 32) {
                    try {
                        m7903z = new byte[16];
                        for (int i8 = 0; i8 < 16; i8++) {
                            int i9 = i8 * 2;
                            String substring = m12363l1.substring(i9, i9 + 2);
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            AbstractC3487a.m6356w(16);
                            m7903z[i8] = (byte) Integer.parseInt(substring, 16);
                        }
                    } catch (Throwable th2) {
                        m7903z = AbstractC4759u.m7903z(th2);
                    }
                    r1 = m7903z instanceof C0913l ? null : m7903z;
                }
            }
        }
        Uri uri = c5889m.f23179a;
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        if (r1 == null || c5889m.f23184f != 0 || !AbstractC7056w.m12383A0(path, "key.bin", true)) {
            long mo346w = c3460w1.mo346w(c5889m);
            this.f12216r = true;
            return mo346w;
        }
        if (f12210s.getAndIncrement() < 3) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            String host = uri.getHost();
            if (host == null) {
                host = "unknown";
            }
            c3057n0.m5415e("UniqueStream key synthesized host=".concat(host));
        }
        this.f12215q = uri;
        this.f12213o = r1;
        return r1.length;
    }
}
