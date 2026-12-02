package p062H0;

import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7736o;

/* renamed from: H0.a0 */
/* loaded from: classes.dex */
public final class C1371a0 {

    /* renamed from: a */
    public AbstractC7737p f4800a;

    /* renamed from: b */
    public int f4801b;

    /* renamed from: c */
    public C5707d f4802c;

    /* renamed from: d */
    public C5707d f4803d;

    /* renamed from: e */
    public boolean f4804e;

    /* renamed from: f */
    public final /* synthetic */ C1373b0 f4805f;

    public C1371a0(C1373b0 c1373b0, AbstractC7737p abstractC7737p, int i8, C5707d c5707d, C5707d c5707d2, boolean z8) {
        this.f4805f = c1373b0;
        this.f4800a = abstractC7737p;
        this.f4801b = i8;
        this.f4802c = c5707d;
        this.f4803d = c5707d2;
        this.f4804e = z8;
    }

    /* renamed from: a */
    public final boolean m2979a(int i8, int i9) {
        C5707d c5707d = this.f4802c;
        int i10 = this.f4801b;
        InterfaceC7736o interfaceC7736o = (InterfaceC7736o) c5707d.f22630m[i8 + i10];
        InterfaceC7736o interfaceC7736o2 = (InterfaceC7736o) this.f4803d.f22630m[i10 + i9];
        C1375c0 c1375c0 = AbstractC1377d0.f4820a;
        return AbstractC5444k.m9023c(interfaceC7736o, interfaceC7736o2) || interfaceC7736o.getClass() == interfaceC7736o2.getClass();
    }
}
