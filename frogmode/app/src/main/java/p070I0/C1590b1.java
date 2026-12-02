package p070I0;

import java.util.ArrayList;
import p062H0.InterfaceC1397n0;
import p121O0.C3221i;

/* renamed from: I0.b1 */
/* loaded from: classes3.dex */
public final class C1590b1 implements InterfaceC1397n0 {

    /* renamed from: m */
    public final int f5605m;

    /* renamed from: n */
    public final ArrayList f5606n;

    /* renamed from: o */
    public Float f5607o = null;

    /* renamed from: p */
    public Float f5608p = null;

    /* renamed from: q */
    public C3221i f5609q = null;

    /* renamed from: r */
    public C3221i f5610r = null;

    public C1590b1(int i8, ArrayList arrayList) {
        this.f5605m = i8;
        this.f5606n = arrayList;
    }

    /* renamed from: a */
    public final int m3524a() {
        return this.f5605m;
    }

    /* renamed from: b */
    public final void m3525b(C3221i c3221i) {
        this.f5609q = c3221i;
    }

    /* renamed from: c */
    public final void m3526c(C3221i c3221i) {
        this.f5610r = c3221i;
    }

    @Override // p062H0.InterfaceC1397n0
    /* renamed from: z */
    public final boolean mo2886z() {
        return this.f5606n.contains(this);
    }
}
