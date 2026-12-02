package p271f3;

import androidx.compose.p231ui.focus.C6094b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.C0070g0;
import p009B0.C0307x;
import p072I2.InterfaceC1724I;
import p172U1.C4709r;
import p172U1.C4711s;
import p188W.C5155q;
import p247c4.C6491A;
import p277g0.C7365r;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7668Z;
import p293h7.AbstractC7700p0;
import p293h7.C7663U;
import p293h7.C7716x0;
import p293h7.InterfaceC7680f0;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p304j$.util.Objects;
import p313j7.C8947e;
import p313j7.C8955m;
import p320k5.C9227a;
import p340m7.AbstractC10206d;
import p340m7.AbstractC10223u;
import p340m7.C10213k;
import p340m7.C10214l;
import p340m7.C10216n;
import p340m7.C10225w;
import p342n0.InterfaceC10248g;
import p350o0.C10334d;
import p357o7.AbstractRunnableC10367i;
import p359p0.C10533i;
import p359p0.C10535k;
import p359p0.InterfaceC10545u;
import p369q1.C10679d;

/* renamed from: f3.j */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC7166j {
    /* renamed from: A */
    public static /* synthetic */ boolean m12500A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C7716x0 c7716x0, AbstractC7700p0 abstractC7700p0) {
        C7663U c7663u = AbstractC7635F.f31457j;
        while (!atomicReferenceFieldUpdater.compareAndSet(c7716x0, abstractC7700p0, c7663u)) {
            if (atomicReferenceFieldUpdater.get(c7716x0) != abstractC7700p0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: B */
    public static /* synthetic */ boolean m12501B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C8947e c8947e, AbstractC10223u abstractC10223u, C8955m c8955m) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c8947e, abstractC10223u, c8955m)) {
            if (atomicReferenceFieldUpdater.get(c8947e) != abstractC10223u) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: C */
    public static /* synthetic */ boolean m12502C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C8947e c8947e, AbstractC10223u abstractC10223u, AbstractC10223u abstractC10223u2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c8947e, abstractC10223u, abstractC10223u2)) {
            if (atomicReferenceFieldUpdater.get(c8947e) != abstractC10223u) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: D */
    public static /* synthetic */ boolean m12503D(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, AbstractRunnableC10367i abstractRunnableC10367i) {
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, abstractRunnableC10367i, null)) {
            if (atomicReferenceFieldUpdater.get(obj) != abstractRunnableC10367i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: E */
    public static /* synthetic */ boolean m12504E(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC10206d abstractC10206d, Object obj, AbstractC10206d abstractC10206d2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC10206d, obj, abstractC10206d2)) {
            if (atomicReferenceFieldUpdater.get(abstractC10206d) != obj) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F */
    public static /* synthetic */ boolean m12505F(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C10213k c10213k, C10213k c10213k2, C10213k c10213k3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c10213k, c10213k2, c10213k3)) {
            if (atomicReferenceFieldUpdater.get(c10213k) != c10213k2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: G */
    public static /* synthetic */ int m12506G() {
        return (int) 9223372034707292160L;
    }

    /* renamed from: a */
    public static void m12507a(InterfaceC10545u interfaceC10545u, C10334d c10334d) {
        interfaceC10545u.mo17007i(c10334d.f44135a, c10334d.f44136b, c10334d.f44137c, c10334d.f44138d, 1);
    }

    /* renamed from: b */
    public static void m12508b(InterfaceC10545u interfaceC10545u, C10334d c10334d, C10533i c10533i) {
        interfaceC10545u.mo17013o(c10334d.f44135a, c10334d.f44136b, c10334d.f44137c, c10334d.f44138d, c10533i);
    }

    /* renamed from: c */
    public static C7158b m12509c(InterfaceC7169m interfaceC7169m, byte[] bArr, int i8) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8315N c8315n = new C8315N(4);
        interfaceC7169m.mo216l(bArr, 0, i8, C7168l.f28845c, new C0070g0(8, c8315n));
        return new C7158b(c8315n.m13918i());
    }

    /* renamed from: d */
    public static void m12510d(InterfaceC10248g interfaceC10248g) {
        ((C6094b) interfaceC10248g).m10259a(8, false, true);
    }

    /* renamed from: e */
    public static void m12511e(C0307x c0307x, C10535k c10535k) {
        ((C6491A) c0307x.f990n).m11306w().mo17001c(c10535k);
    }

    /* renamed from: i */
    public static int m12515i(int i8, int i9, int i10, int i11) {
        return i8 | i9 | i10 | 128 | i11;
    }

    /* renamed from: j */
    public static boolean m12516j(int i8, boolean z8) {
        int i9 = i8 & 7;
        if (i9 != 4) {
            return z8 && i9 == 3;
        }
        return true;
    }

    /* renamed from: k */
    public static /* synthetic */ int m12517k() {
        return (int) 0;
    }

    /* renamed from: l */
    public static /* synthetic */ int m12518l(long j8) {
        return (int) (j8 ^ (j8 >>> 32));
    }

    /* renamed from: n */
    public static String m12520n(String str, StringBuilder sb, boolean z8) {
        sb.append(z8);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: o */
    public static /* synthetic */ List m12521o(C10679d c10679d) {
        Object[] objArr = {c10679d};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: p */
    public static /* synthetic */ List m12522p(C10679d c10679d, C10679d c10679d2) {
        Object[] objArr = {c10679d, c10679d2};
        ArrayList arrayList = new ArrayList(2);
        for (int i8 = 0; i8 < 2; i8++) {
            Object obj = objArr[i8];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: q */
    public static void m12523q(C4709r c4709r, InterfaceC1724I interfaceC1724I) {
        interfaceC1724I.mo298f(new C4711s(c4709r));
    }

    /* renamed from: r */
    public static /* synthetic */ void m12524r(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C7716x0 c7716x0, C7663U c7663u, InterfaceC7680f0 interfaceC7680f0) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c7716x0, c7663u, interfaceC7680f0) && atomicReferenceFieldUpdater.get(c7716x0) == c7663u) {
        }
    }

    /* renamed from: s */
    public static /* synthetic */ void m12525s(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C10214l c10214l, C10216n c10216n, C10216n c10216n2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c10214l, c10216n, c10216n2) && atomicReferenceFieldUpdater.get(c10214l) == c10216n) {
        }
    }

    /* renamed from: t */
    public static /* synthetic */ void m12526t(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C10216n c10216n, C10216n c10216n2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c10216n, null, c10216n2) && atomicReferenceFieldUpdater.get(c10216n) == null) {
        }
    }

    /* renamed from: u */
    public static boolean m12527u(C5155q c5155q, boolean z8, C9227a c9227a, int i8) {
        c5155q.m8536q(z8);
        String m15385b = c9227a.m15385b();
        c5155q.m8506Y(i8);
        return c5155q.m8520g(m15385b);
    }

    /* renamed from: v */
    public static /* synthetic */ boolean m12528v(C7365r c7365r) {
        return c7365r != null;
    }

    /* renamed from: w */
    public static /* synthetic */ boolean m12529w(AtomicReferenceArray atomicReferenceArray, int i8, AbstractRunnableC10367i abstractRunnableC10367i) {
        while (!atomicReferenceArray.compareAndSet(i8, abstractRunnableC10367i, null)) {
            if (atomicReferenceArray.get(i8) != abstractRunnableC10367i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: x */
    public static /* synthetic */ boolean m12530x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC7668Z abstractC7668Z) {
        C10225w c10225w = AbstractC7635F.f31450c;
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC7668Z, null, c10225w)) {
            if (atomicReferenceFieldUpdater.get(abstractC7668Z) != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: y */
    public static /* synthetic */ boolean m12531y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC7668Z abstractC7668Z, Object obj, C10216n c10216n) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC7668Z, obj, c10216n)) {
            if (atomicReferenceFieldUpdater.get(abstractC7668Z) != obj) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m12532z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C7716x0 c7716x0, C7663U c7663u, AbstractC7700p0 abstractC7700p0) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c7716x0, c7663u, abstractC7700p0)) {
            if (atomicReferenceFieldUpdater.get(c7716x0) != c7663u) {
                return false;
            }
        }
        return true;
    }
}
