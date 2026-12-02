package p038E3;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import p050F6.AbstractC1145n;

/* renamed from: E3.n */
/* loaded from: classes3.dex */
public final class C0785n {

    /* renamed from: a */
    public int[] f2802a;

    /* renamed from: b */
    public int f2803b;

    /* renamed from: c */
    public int f2804c;

    /* renamed from: d */
    public int f2805d;

    public C0785n() {
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f2805d = highestOneBit - 1;
        this.f2802a = new int[highestOneBit];
    }

    /* renamed from: a */
    public void m1789a(int i8) {
        int[] iArr = this.f2802a;
        int i9 = this.f2804c;
        iArr[i9] = i8;
        int i10 = this.f2805d & (i9 + 1);
        this.f2804c = i10;
        int i11 = this.f2803b;
        if (i10 == i11) {
            int length = iArr.length;
            int i12 = length - i11;
            int i13 = length << 1;
            if (i13 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i13];
            AbstractC1145n.m2265Y(0, i11, length, iArr, iArr2);
            AbstractC1145n.m2265Y(i12, 0, this.f2803b, this.f2802a, iArr2);
            this.f2802a = iArr2;
            this.f2803b = 0;
            this.f2804c = length;
            this.f2805d = i13 - 1;
        }
    }

    /* renamed from: b */
    public void m1790b(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i10 = this.f2805d;
        int i11 = i10 * 2;
        int[] iArr = this.f2802a;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f2802a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i11 >= iArr.length) {
            int[] iArr3 = new int[i10 * 4];
            this.f2802a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f2802a;
        iArr4[i11] = i8;
        iArr4[i11 + 1] = i9;
        this.f2805d++;
    }

    /* renamed from: c */
    public void m1791c(RecyclerView recyclerView, boolean z8) {
        this.f2805d = 0;
        int[] iArr = this.f2802a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC0747H abstractC0747H = recyclerView.f25355y;
        if (recyclerView.f25353x == null || abstractC0747H == null || !abstractC0747H.f2610h) {
            return;
        }
        if (z8) {
            if (!recyclerView.f25339q.m447r()) {
                abstractC0747H.mo1661h(recyclerView.f25353x.mo1827a(), this);
            }
        } else if (!recyclerView.m10736H()) {
            abstractC0747H.mo1659g(this.f2803b, this.f2804c, recyclerView.f25338p0, this);
        }
        int i8 = this.f2805d;
        if (i8 > abstractC0747H.f2611i) {
            abstractC0747H.f2611i = i8;
            abstractC0747H.f2612j = z8;
            recyclerView.f25335o.m1704m();
        }
    }
}
