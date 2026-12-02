package p018C0;

import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6463r;
import p244c1.C6462q;
import p350o0.C10333c;

/* renamed from: C0.d */
/* loaded from: classes3.dex */
public final class C0430d {

    /* renamed from: a */
    public long f1530a;

    /* renamed from: b */
    public final Object f1531b;

    /* renamed from: c */
    public final Object f1532c;

    public C0430d() {
        this.f1531b = new C0429c();
        this.f1532c = new C0429c();
    }

    /* renamed from: a */
    public void m1028a(long j8, long j9) {
        ((C0429c) this.f1531b).m1024a(C10333c.m16533f(j9), j8);
        ((C0429c) this.f1532c).m1024a(C10333c.m16534g(j9), j8);
    }

    /* renamed from: b */
    public long m1029b(long j8) {
        if (C6462q.m11160d(j8) > 0.0f && C6462q.m11161e(j8) > 0.0f) {
            return AbstractC6463r.m11197q(((C0429c) this.f1531b).m1025b(C6462q.m11160d(j8)), ((C0429c) this.f1532c).m1025b(C6462q.m11161e(j8)));
        }
        AbstractC5779a.m9577U("maximumVelocity should be a positive value. You specified=" + ((Object) C6462q.m11165i(j8)));
        throw null;
    }

    /* renamed from: c */
    public void m1030c() {
        C0429c c0429c = (C0429c) this.f1531b;
        AbstractC1145n.m2273g0(r1, null, 0, ((C0427a[]) c0429c.f1526c).length);
        c0429c.f1525b = 0;
        C0429c c0429c2 = (C0429c) this.f1532c;
        AbstractC1145n.m2273g0(r3, null, 0, ((C0427a[]) c0429c2.f1526c).length);
        c0429c2.f1525b = 0;
        this.f1530a = 0L;
    }

    public C0430d(String str, byte[] bArr, long j8) {
        AbstractC5444k.m9028h(str, "why");
        this.f1531b = str;
        this.f1532c = bArr;
        this.f1530a = j8;
    }
}
