package p205X7;

import p169T7.C4586c;
import p178U7.C4806a;
import p187V7.C5060l;

/* renamed from: X7.j */
/* loaded from: classes3.dex */
public final class C5687j extends AbstractC5693p {

    /* renamed from: a */
    public final String f22598a;

    /* renamed from: b */
    public final C4586c f22599b;

    public C5687j(String str, C4586c c4586c) {
        this.f22598a = C4806a.m7961d(str);
        this.f22599b = c4586c;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        return 8;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        String str = this.f22598a;
        return c5060l2.m8297t(str) && this.f22599b.mo7621b(c5060l2.mo8283h(str)).m1061E();
    }

    public final String toString() {
        return "[" + this.f22598a + "~=" + this.f22599b.toString() + "]";
    }
}
