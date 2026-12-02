package p003A2;

import java.io.IOException;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p288h2.C7540a;
import p288h2.InterfaceC7542c;

/* renamed from: A2.L */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0043L implements InterfaceC5627j, InterfaceC5634q {

    /* renamed from: m */
    public final /* synthetic */ C0105y f90m;

    /* renamed from: n */
    public final /* synthetic */ C0034D f91n;

    /* renamed from: o */
    public final /* synthetic */ IOException f92o;

    /* renamed from: p */
    public final /* synthetic */ boolean f93p;

    /* renamed from: q */
    public final /* synthetic */ Object f94q;

    public /* synthetic */ C0043L(Object obj, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        this.f94q = obj;
        this.f90m = c0105y;
        this.f91n = c0034d;
        this.f92o = iOException;
        this.f93p = z8;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        InterfaceC0048Q interfaceC0048Q = (InterfaceC0048Q) obj;
        C0047P c0047p = (C0047P) this.f94q;
        interfaceC0048Q.mo131g(c0047p.f105n, (C0039H) c0047p.f106o, this.f90m, this.f91n, this.f92o, this.f93p);
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        ((InterfaceC7542c) obj).mo6054r((C7540a) this.f94q, this.f90m, this.f91n, this.f92o, this.f93p);
    }
}
