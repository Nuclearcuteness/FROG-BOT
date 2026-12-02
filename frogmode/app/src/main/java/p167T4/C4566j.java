package p167T4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5988i;
import p247c4.AbstractC6513v;
import p295i0.InterfaceC7738q;

/* renamed from: T4.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4566j implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17713m;

    /* renamed from: n */
    public final /* synthetic */ String f17714n;

    /* renamed from: o */
    public final /* synthetic */ boolean f17715o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f17716p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f17717q;

    public /* synthetic */ C4566j(String str, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f17713m = i9;
        this.f17714n = str;
        this.f17715o = z8;
        this.f17716p = interfaceC5040a;
        this.f17717q = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17713m) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC4582z.m7614m(AbstractC5157r.m8587h0(3073), this.f17716p, (C5155q) obj, this.f17717q, this.f17714n, this.f17715o);
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC5988i.m9877u(AbstractC5157r.m8587h0(1), this.f17716p, (C5155q) obj, this.f17717q, this.f17714n, this.f17715o);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                InterfaceC7738q interfaceC7738q = this.f17717q;
                AbstractC6513v.m11407b(m8587h0, this.f17716p, (C5155q) obj, interfaceC7738q, this.f17714n, this.f17715o);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4566j(String str, boolean z8, InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, int i8) {
        this.f17713m = 2;
        this.f17714n = str;
        this.f17715o = z8;
        this.f17717q = interfaceC7738q;
        this.f17716p = interfaceC5040a;
    }
}
