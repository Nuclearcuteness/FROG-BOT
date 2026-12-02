package p188W;

import p186V6.InterfaceC5040a;

/* renamed from: W.z */
/* loaded from: classes.dex */
public final class C5173z extends AbstractC5148m0 {

    /* renamed from: b */
    public final /* synthetic */ int f20861b = 0;

    /* renamed from: c */
    public final Object f20862c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5173z(InterfaceC5040a interfaceC5040a) {
        super(interfaceC5040a);
        C5112U c5112u = C5112U.f20651r;
        this.f20862c = c5112u;
    }

    @Override // p188W.AbstractC5148m0
    /* renamed from: a */
    public final C5150n0 mo8381a(Object obj) {
        switch (this.f20861b) {
            case 0:
                return new C5150n0(this, obj, obj == null, null, true);
            default:
                return new C5150n0(this, obj, obj == null, (InterfaceC5094K0) this.f20862c, true);
        }
    }

    @Override // p188W.AbstractC5148m0
    /* renamed from: b */
    public InterfaceC5119X0 mo8456b() {
        switch (this.f20861b) {
            case 0:
                return (C5073A) this.f20862c;
            default:
                return super.mo8456b();
        }
    }

    public C5173z() {
        super(C5123a.f20656p);
        this.f20862c = new C5073A();
    }
}
