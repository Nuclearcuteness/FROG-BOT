package p264e5;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: e5.w */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7024w implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f28325m;

    /* renamed from: n */
    public final /* synthetic */ List f28326n;

    /* renamed from: o */
    public final /* synthetic */ List f28327o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f28328p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f28329q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f28330r;

    public /* synthetic */ C7024w(List list, List list2, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, int i8, int i9) {
        this.f28325m = i9;
        this.f28326n = list;
        this.f28327o = list2;
        this.f28328p = interfaceC5042c;
        this.f28329q = interfaceC5042c2;
        this.f28330r = interfaceC5042c3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f28325m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                InterfaceC5042c interfaceC5042c = this.f28329q;
                InterfaceC5042c interfaceC5042c2 = this.f28330r;
                AbstractC7027x0.m12298i(this.f28326n, this.f28327o, this.f28328p, interfaceC5042c, interfaceC5042c2, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                InterfaceC5042c interfaceC5042c3 = this.f28329q;
                InterfaceC5042c interfaceC5042c4 = this.f28330r;
                AbstractC7027x0.m12306q(this.f28326n, this.f28327o, this.f28328p, interfaceC5042c3, interfaceC5042c4, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
