package p188W;

import java.util.ArrayList;
import p001A0.C0020b;
import p041E6.C0916o;
import p384s.C10838r;
import p442z0.AbstractC12295c;

/* renamed from: W.i0 */
/* loaded from: classes.dex */
public final class C5140i0 {

    /* renamed from: a */
    public final ArrayList f20686a;

    /* renamed from: b */
    public final int f20687b;

    /* renamed from: c */
    public int f20688c;

    /* renamed from: d */
    public final ArrayList f20689d;

    /* renamed from: e */
    public final C10838r f20690e;

    /* renamed from: f */
    public final C0916o f20691f;

    public C5140i0(int i8, ArrayList arrayList) {
        this.f20686a = arrayList;
        this.f20687b = i8;
        if (!(i8 >= 0)) {
            AbstractC5157r.m8583f0("Invalid start index");
            throw null;
        }
        this.f20689d = new ArrayList();
        C10838r c10838r = new C10838r();
        int size = arrayList.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            C5103P c5103p = (C5103P) this.f20686a.get(i10);
            int i11 = c5103p.f20618c;
            int i12 = c5103p.f20619d;
            c10838r.m17427i(i11, new C5093K(i10, i9, i12));
            i9 += i12;
        }
        this.f20690e = c10838r;
        this.f20691f = AbstractC12295c.m19507B(new C0020b(20, this));
    }

    /* renamed from: a */
    public final boolean m8396a(int i8, int i9) {
        int i10;
        C10838r c10838r = this.f20690e;
        C5093K c5093k = (C5093K) c10838r.m17424f(i8);
        if (c5093k == null) {
            return false;
        }
        int i11 = c5093k.f20589b;
        int i12 = i9 - c5093k.f20590c;
        c5093k.f20590c = i9;
        if (i12 == 0) {
            return true;
        }
        Object[] objArr = c10838r.f46078c;
        long[] jArr = c10838r.f46076a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i13 = 0;
        while (true) {
            long j8 = jArr[i13];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8 - ((~(i13 - length)) >>> 31);
                for (int i15 = 0; i15 < i14; i15++) {
                    if ((255 & j8) < 128) {
                        C5093K c5093k2 = (C5093K) objArr[(i13 << 3) + i15];
                        if (c5093k2.f20589b >= i11 && !c5093k2.equals(c5093k) && (i10 = c5093k2.f20589b + i12) >= 0) {
                            c5093k2.f20589b = i10;
                        }
                    }
                    j8 >>= 8;
                }
                if (i14 != 8) {
                    return true;
                }
            }
            if (i13 == length) {
                return true;
            }
            i13++;
        }
    }
}
