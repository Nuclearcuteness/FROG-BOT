package p167T4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p211Y4.AbstractC5773p;
import p295i0.InterfaceC7738q;

/* renamed from: T4.D */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4529D implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17499m;

    /* renamed from: n */
    public final /* synthetic */ String f17500n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f17501o;

    /* renamed from: p */
    public final /* synthetic */ int f17502p;

    /* renamed from: q */
    public final /* synthetic */ int f17503q;

    public /* synthetic */ C4529D(String str, InterfaceC7738q interfaceC7738q, int i8, int i9, int i10) {
        this.f17499m = i10;
        this.f17500n = str;
        this.f17501o = interfaceC7738q;
        this.f17502p = i8;
        this.f17503q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f17499m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC4537L.m7584b(AbstractC5157r.m8587h0(this.f17502p | 1), this.f17503q, c5155q, this.f17501o, this.f17500n);
                break;
            case 1:
                AbstractC4537L.m7586d(AbstractC5157r.m8587h0(this.f17502p | 1), this.f17503q, c5155q, this.f17501o, this.f17500n);
                break;
            default:
                int m8587h0 = AbstractC5157r.m8587h0(this.f17502p | 1);
                String str = this.f17500n;
                AbstractC5773p.m9553a(m8587h0, this.f17503q, c5155q, this.f17501o, str);
                break;
        }
        return C0900B.f3255a;
    }
}
