package p197X;

import p062H0.C1373b0;
import p188W.C5084F0;
import p195W6.AbstractC5458y;
import p247c4.C6491A;

/* renamed from: X.C */
/* loaded from: classes.dex */
public abstract class AbstractC5578C {

    /* renamed from: a */
    public final int f22371a;

    /* renamed from: b */
    public final int f22372b;

    public AbstractC5578C(int i8, int i9) {
        this.f22371a = i8;
        this.f22372b = i9;
    }

    /* renamed from: a */
    public abstract void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0);

    /* renamed from: b */
    public String mo9193b(int i8) {
        return "IntParameter(" + i8 + ')';
    }

    /* renamed from: c */
    public String mo9194c(int i8) {
        return "ObjectParameter(" + i8 + ')';
    }

    public final String toString() {
        String m9017c = AbstractC5458y.m9035a(getClass()).m9017c();
        return m9017c == null ? "" : m9017c;
    }

    public /* synthetic */ AbstractC5578C(int i8, int i9, int i10) {
        this((i10 & 1) != 0 ? 0 : i8, (i10 & 2) != 0 ? 0 : i9);
    }
}
