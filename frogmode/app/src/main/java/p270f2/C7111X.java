package p270f2;

import p003A2.RunnableC0045N;
import p055G2.RunnableC1218c;
import p172U1.C4726z0;
import p172U1.InterfaceC4647C0;

/* renamed from: f2.X */
/* loaded from: classes3.dex */
public final class C7111X implements InterfaceC4647C0 {

    /* renamed from: m */
    public final /* synthetic */ int f28592m;

    /* renamed from: n */
    public final /* synthetic */ C7113Z f28593n;

    public /* synthetic */ C7111X(C7113Z c7113z, int i8) {
        this.f28592m = i8;
        this.f28593n = c7113z;
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: a */
    public void mo1234a(C4726z0 c4726z0) {
        C7113Z c7113z = this.f28593n;
        c7113z.getClass();
        c7113z.f28601f.execute(new RunnableC0045N(c7113z, 29, c4726z0));
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: b */
    public void mo1235b(int i8, int i9) {
        this.f28593n.f28601f.execute(new RunnableC7108U(this, i8, i9, 0));
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: d */
    public void mo1236d(long j8, boolean z8) {
        if (j8 == 0) {
            this.f28593n.f28616u = true;
        }
        C7113Z c7113z = this.f28593n;
        c7113z.f28615t = j8;
        c7113z.f28601f.execute(new RunnableC7109V(this, j8, z8, 0));
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: f */
    public void mo1237f(float f8) {
        this.f28593n.f28601f.execute(new RunnableC7110W(this, f8, 0));
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: l */
    public void mo1242l() {
        this.f28593n.m12452q();
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: v */
    public final void mo1252v() {
        switch (this.f28592m) {
            case 0:
                this.f28593n.f28601f.execute(new RunnableC1218c(19, this));
                break;
            default:
                C7113Z c7113z = this.f28593n;
                c7113z.f28613r = true;
                if (!c7113z.f28605j.isEmpty()) {
                    c7113z.m12452q();
                    break;
                } else {
                    C7156z c7156z = c7113z.f28610o;
                    c7156z.getClass();
                    c7156z.m12498i();
                    break;
                }
        }
    }
}
