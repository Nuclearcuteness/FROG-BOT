package p055G2;

import p199X1.AbstractC5617G;
import p288h2.C7541b;
import p297i2.InterfaceC7760j;
import p403u3.C11272S;

/* renamed from: G2.N */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1207N implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f4162m;

    /* renamed from: n */
    public final /* synthetic */ String f4163n;

    /* renamed from: o */
    public final /* synthetic */ long f4164o;

    /* renamed from: p */
    public final /* synthetic */ long f4165p;

    /* renamed from: q */
    public final /* synthetic */ Object f4166q;

    public /* synthetic */ RunnableC1207N(Object obj, String str, long j8, long j9, int i8) {
        this.f4162m = i8;
        this.f4166q = obj;
        this.f4163n = str;
        this.f4164o = j8;
        this.f4165p = j9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f4166q;
        switch (this.f4162m) {
            case 0:
                C11272S c11272s = (C11272S) obj;
                c11272s.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s.f47927o).mo2489T(this.f4164o, this.f4165p, this.f4163n);
                break;
            default:
                C7541b c7541b = (C7541b) obj;
                c7541b.getClass();
                String str2 = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8982e0(this.f4164o, this.f4165p, this.f4163n);
                break;
        }
    }
}
