package p317k2;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p172U1.C4652F;
import p172U1.C4692i0;
import p199X1.AbstractC5617G;
import p395t2.InterfaceC10998u;

/* renamed from: k2.c */
/* loaded from: classes3.dex */
public final class C8974c implements InterfaceC10998u {

    /* renamed from: a */
    public final long f37567a;

    /* renamed from: b */
    public final long f37568b;

    /* renamed from: c */
    public final long f37569c;

    /* renamed from: d */
    public final boolean f37570d;

    /* renamed from: e */
    public final long f37571e;

    /* renamed from: f */
    public final long f37572f;

    /* renamed from: g */
    public final long f37573g;

    /* renamed from: h */
    public final long f37574h;

    /* renamed from: i */
    public final C8991t f37575i;

    /* renamed from: j */
    public final C4652F f37576j;

    /* renamed from: k */
    public final Uri f37577k;

    /* renamed from: l */
    public final C8980i f37578l;

    /* renamed from: m */
    public final List f37579m;

    public C8974c(long j8, long j9, long j10, boolean z8, long j11, long j12, long j13, long j14, C8980i c8980i, C8991t c8991t, C4652F c4652f, Uri uri, ArrayList arrayList) {
        this.f37567a = j8;
        this.f37568b = j9;
        this.f37569c = j10;
        this.f37570d = z8;
        this.f37571e = j11;
        this.f37572f = j12;
        this.f37573g = j13;
        this.f37574h = j14;
        this.f37578l = c8980i;
        this.f37575i = c8991t;
        this.f37577k = uri;
        this.f37576j = c4652f;
        this.f37579m = arrayList;
    }

    @Override // p395t2.InterfaceC10998u
    /* renamed from: a */
    public final Object mo15049a(List list) {
        long j8;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new C4692i0(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j9 = 0;
        int i8 = 0;
        while (true) {
            if (i8 >= this.f37579m.size()) {
                break;
            }
            if (((C4692i0) linkedList.peek()).f18361m != i8) {
                long m15051c = m15051c(i8);
                if (m15051c != -9223372036854775807L) {
                    j9 += m15051c;
                }
            } else {
                C8979h m15050b = m15050b(i8);
                List list2 = m15050b.f37601c;
                C4692i0 c4692i0 = (C4692i0) linkedList.poll();
                int i9 = c4692i0.f18361m;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i10 = c4692i0.f18362n;
                    C8972a c8972a = (C8972a) list2.get(i10);
                    List list3 = c8972a.f37559c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((AbstractC8984m) list3.get(c4692i0.f18363o));
                        c4692i0 = (C4692i0) linkedList.poll();
                        if (c4692i0.f18361m != i9) {
                            break;
                        }
                    } while (c4692i0.f18362n == i10);
                    j8 = j9;
                    arrayList2.add(new C8972a(c8972a.f37557a, c8972a.f37558b, arrayList3, c8972a.f37560d, c8972a.f37561e, c8972a.f37562f));
                    if (c4692i0.f18361m != i9) {
                        break;
                    }
                    j9 = j8;
                }
                linkedList.addFirst(c4692i0);
                arrayList.add(new C8979h(m15050b.f37599a, m15050b.f37600b - j8, arrayList2, m15050b.f37602d));
                j9 = j8;
            }
            i8++;
        }
        long j10 = j9;
        long j11 = this.f37568b;
        return new C8974c(this.f37567a, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, this.f37569c, this.f37570d, this.f37571e, this.f37572f, this.f37573g, this.f37574h, this.f37578l, this.f37575i, this.f37576j, this.f37577k, arrayList);
    }

    /* renamed from: b */
    public final C8979h m15050b(int i8) {
        return (C8979h) this.f37579m.get(i8);
    }

    /* renamed from: c */
    public final long m15051c(int i8) {
        List list = this.f37579m;
        if (i8 != list.size() - 1) {
            return ((C8979h) list.get(i8 + 1)).f37600b - ((C8979h) list.get(i8)).f37600b;
        }
        long j8 = this.f37568b;
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j8 - ((C8979h) list.get(i8)).f37600b;
    }

    /* renamed from: d */
    public final long m15052d(int i8) {
        return AbstractC5617G.m9277V(m15051c(i8));
    }
}
