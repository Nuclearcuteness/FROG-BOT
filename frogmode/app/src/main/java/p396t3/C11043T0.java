package p396t3;

import java.util.List;
import p172U1.C4662M;

/* renamed from: t3.T0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11043T0 implements InterfaceC11073f1, InterfaceC11076g1 {

    /* renamed from: m */
    public final /* synthetic */ int f46929m;

    /* renamed from: n */
    public final /* synthetic */ BinderC11082i1 f46930n;

    /* renamed from: o */
    public final /* synthetic */ int f46931o;

    public /* synthetic */ C11043T0(BinderC11082i1 binderC11082i1, int i8, int i9) {
        this.f46929m = i9;
        this.f46930n = binderC11082i1;
        this.f46931o = i8;
    }

    @Override // p396t3.InterfaceC11073f1
    /* renamed from: a */
    public void mo12533a(C11100o1 c11100o1, C11114t0 c11114t0) {
        switch (this.f46929m) {
            case 0:
                c11100o1.mo5734s(this.f46930n.m18243Q1(c11114t0, c11100o1, this.f46931o));
                break;
            default:
                c11100o1.mo5739u0(this.f46930n.m18243Q1(c11114t0, c11100o1, this.f46931o));
                break;
        }
    }

    @Override // p396t3.InterfaceC11076g1
    /* renamed from: b */
    public void mo18040b(C11100o1 c11100o1, C11114t0 c11114t0, List list) {
        switch (this.f46929m) {
            case 1:
                c11100o1.mo5648A(this.f46930n.m18243Q1(c11114t0, c11100o1, this.f46931o), list);
                break;
            case 2:
                BinderC11082i1 binderC11082i1 = this.f46930n;
                binderC11082i1.getClass();
                int size = list.size();
                int i8 = this.f46931o;
                if (size != 1) {
                    c11100o1.mo5725n0(binderC11082i1.m18243Q1(c11114t0, c11100o1, i8), binderC11082i1.m18243Q1(c11114t0, c11100o1, i8 + 1), list);
                    break;
                } else {
                    c11100o1.mo5667K(binderC11082i1.m18243Q1(c11114t0, c11100o1, i8), (C4662M) list.get(0));
                    break;
                }
            default:
                c11100o1.mo5648A(this.f46930n.m18243Q1(c11114t0, c11100o1, this.f46931o), list);
                break;
        }
    }
}
