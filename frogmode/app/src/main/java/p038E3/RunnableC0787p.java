package p038E3;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import p012B3.C0331a;
import p360p1.AbstractC10559i;

/* renamed from: E3.p */
/* loaded from: classes3.dex */
public final class RunnableC0787p implements Runnable {

    /* renamed from: q */
    public static final ThreadLocal f2811q = new ThreadLocal();

    /* renamed from: r */
    public static final C0331a f2812r = new C0331a(3);

    /* renamed from: m */
    public ArrayList f2813m;

    /* renamed from: n */
    public long f2814n;

    /* renamed from: o */
    public long f2815o;

    /* renamed from: p */
    public ArrayList f2816p;

    /* renamed from: c */
    public static AbstractC0762X m1792c(RecyclerView recyclerView, int i8, long j8) {
        int m10077K = recyclerView.f25341r.m10077K();
        for (int i9 = 0; i9 < m10077K; i9++) {
            AbstractC0762X m10724F = RecyclerView.m10724F(recyclerView.f25341r.m10076J(i9));
            if (m10724F.f2662c == i8 && !m10724F.m1712e()) {
                return null;
            }
        }
        C0753N c0753n = recyclerView.f25335o;
        try {
            recyclerView.m10740L();
            AbstractC0762X m1702k = c0753n.m1702k(i8, j8);
            if (m1702k != null) {
                if (!m1702k.m1711d() || m1702k.m1712e()) {
                    c0753n.m1692a(m1702k, false);
                } else {
                    c0753n.m1699h(m1702k.f2660a);
                }
            }
            recyclerView.m10741M(false);
            return m1702k;
        } catch (Throwable th) {
            recyclerView.m10741M(false);
            throw th;
        }
    }

    /* renamed from: a */
    public final void m1793a(RecyclerView recyclerView, int i8, int i9) {
        if (recyclerView.f25294D && this.f2814n == 0) {
            this.f2814n = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0785n c0785n = recyclerView.f25336o0;
        c0785n.f2803b = i8;
        c0785n.f2804c = i9;
    }

    /* renamed from: b */
    public final void m1794b(long j8) {
        C0786o c0786o;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C0786o c0786o2;
        ArrayList arrayList = this.f2813m;
        int size = arrayList.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i9);
            if (recyclerView3.getWindowVisibility() == 0) {
                C0785n c0785n = recyclerView3.f25336o0;
                c0785n.m1791c(recyclerView3, false);
                i8 += c0785n.f2805d;
            }
        }
        ArrayList arrayList2 = this.f2816p;
        arrayList2.ensureCapacity(i8);
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i11);
            if (recyclerView4.getWindowVisibility() == 0) {
                C0785n c0785n2 = recyclerView4.f25336o0;
                int abs = Math.abs(c0785n2.f2804c) + Math.abs(c0785n2.f2803b);
                for (int i12 = 0; i12 < c0785n2.f2805d * 2; i12 += 2) {
                    if (i10 >= arrayList2.size()) {
                        c0786o2 = new C0786o();
                        arrayList2.add(c0786o2);
                    } else {
                        c0786o2 = (C0786o) arrayList2.get(i10);
                    }
                    int[] iArr = c0785n2.f2802a;
                    int i13 = iArr[i12 + 1];
                    c0786o2.f2806a = i13 <= abs;
                    c0786o2.f2807b = abs;
                    c0786o2.f2808c = i13;
                    c0786o2.f2809d = recyclerView4;
                    c0786o2.f2810e = iArr[i12];
                    i10++;
                }
            }
        }
        Collections.sort(arrayList2, f2812r);
        for (int i14 = 0; i14 < arrayList2.size() && (recyclerView = (c0786o = (C0786o) arrayList2.get(i14)).f2809d) != null; i14++) {
            AbstractC0762X m1792c = m1792c(recyclerView, c0786o.f2810e, c0786o.f2806a ? Long.MAX_VALUE : j8);
            if (m1792c != null && m1792c.f2661b != null && m1792c.m1711d() && !m1792c.m1712e() && (recyclerView2 = (RecyclerView) m1792c.f2661b.get()) != null) {
                if (recyclerView2.f25308M && recyclerView2.f25341r.m10077K() != 0) {
                    AbstractC0744E abstractC0744E = recyclerView2.f25317V;
                    if (abstractC0744E != null) {
                        abstractC0744E.mo1613e();
                    }
                    AbstractC0747H abstractC0747H = recyclerView2.f25355y;
                    C0753N c0753n = recyclerView2.f25335o;
                    if (abstractC0747H != null) {
                        abstractC0747H.m1653c0(c0753n);
                        recyclerView2.f25355y.m1655d0(c0753n);
                    }
                    ((ArrayList) c0753n.f2631d).clear();
                    c0753n.m1697f();
                }
                C0785n c0785n3 = recyclerView2.f25336o0;
                c0785n3.m1791c(recyclerView2, true);
                if (c0785n3.f2805d != 0) {
                    try {
                        int i15 = AbstractC10559i.f44735a;
                        Trace.beginSection("RV Nested Prefetch");
                        C0758T c0758t = recyclerView2.f25338p0;
                        AbstractC0797z abstractC0797z = recyclerView2.f25353x;
                        c0758t.f2641c = 1;
                        c0758t.f2642d = abstractC0797z.mo1827a();
                        c0758t.f2644f = false;
                        c0758t.f2645g = false;
                        c0758t.f2646h = false;
                        for (int i16 = 0; i16 < c0785n3.f2805d * 2; i16 += 2) {
                            m1792c(recyclerView2, c0785n3.f2802a[i16], j8);
                        }
                        Trace.endSection();
                        c0786o.f2806a = false;
                        c0786o.f2807b = 0;
                        c0786o.f2808c = 0;
                        c0786o.f2809d = null;
                        c0786o.f2810e = 0;
                    } catch (Throwable th) {
                        int i17 = AbstractC10559i.f44735a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            c0786o.f2806a = false;
            c0786o.f2807b = 0;
            c0786o.f2808c = 0;
            c0786o.f2809d = null;
            c0786o.f2810e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i8 = AbstractC10559i.f44735a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f2813m;
            if (arrayList.isEmpty()) {
                this.f2814n = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j8 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i9);
                if (recyclerView.getWindowVisibility() == 0) {
                    j8 = Math.max(recyclerView.getDrawingTime(), j8);
                }
            }
            if (j8 == 0) {
                this.f2814n = 0L;
                Trace.endSection();
            } else {
                m1794b(TimeUnit.MILLISECONDS.toNanos(j8) + this.f2815o);
                this.f2814n = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f2814n = 0L;
            int i10 = AbstractC10559i.f44735a;
            Trace.endSection();
            throw th;
        }
    }
}
