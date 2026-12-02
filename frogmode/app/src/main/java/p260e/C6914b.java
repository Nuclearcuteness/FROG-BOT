package p260e;

import p035E.C0654K;
import p125O4.C3424o0;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p251d.C6801k;
import p276g.C7337h;

/* renamed from: e.b */
/* loaded from: classes.dex */
public final class C6914b extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C6913a f27728n;

    /* renamed from: o */
    public final /* synthetic */ C6801k f27729o;

    /* renamed from: p */
    public final /* synthetic */ String f27730p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC3487a f27731q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f27732r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6914b(C6913a c6913a, C6801k c6801k, String str, AbstractC3487a abstractC3487a, InterfaceC5122Z interfaceC5122Z) {
        super(1);
        this.f27728n = c6913a;
        this.f27729o = c6801k;
        this.f27730p = str;
        this.f27731q = abstractC3487a;
        this.f27732r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3424o0 c3424o0 = new C3424o0(3, this.f27732r);
        C7337h m12126c = this.f27729o.m12126c(this.f27730p, this.f27731q, c3424o0);
        C6913a c6913a = this.f27728n;
        c6913a.f27727a = m12126c;
        return new C0654K(4, c6913a);
    }
}
