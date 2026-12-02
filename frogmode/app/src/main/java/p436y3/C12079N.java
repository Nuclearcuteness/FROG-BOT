package p436y3;

import android.os.Bundle;

/* renamed from: y3.N */
/* loaded from: classes3.dex */
public final class C12079N extends AbstractC12102n implements InterfaceC12076K {

    /* renamed from: a */
    public final String f50959a;

    /* renamed from: b */
    public final String f50960b;

    /* renamed from: c */
    public boolean f50961c;

    /* renamed from: d */
    public int f50962d = -1;

    /* renamed from: e */
    public int f50963e;

    /* renamed from: f */
    public C12075J f50964f;

    /* renamed from: g */
    public int f50965g;

    /* renamed from: h */
    public final /* synthetic */ ServiceConnectionC12080O f50966h;

    public C12079N(ServiceConnectionC12080O serviceConnectionC12080O, String str, String str2) {
        this.f50966h = serviceConnectionC12080O;
        this.f50959a = str;
        this.f50960b = str2;
    }

    @Override // p436y3.InterfaceC12076K
    /* renamed from: a */
    public final int mo19260a() {
        return this.f50965g;
    }

    @Override // p436y3.InterfaceC12076K
    /* renamed from: b */
    public final void mo19261b() {
        C12075J c12075j = this.f50964f;
        if (c12075j != null) {
            int i8 = this.f50965g;
            int i9 = c12075j.f50943d;
            c12075j.f50943d = i9 + 1;
            c12075j.m19257b(4, i9, i8, null, null);
            this.f50964f = null;
            this.f50965g = 0;
        }
    }

    @Override // p436y3.InterfaceC12076K
    /* renamed from: c */
    public final void mo19262c(C12075J c12075j) {
        this.f50964f = c12075j;
        int i8 = c12075j.f50944e;
        c12075j.f50944e = i8 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.f50959a);
        bundle.putString("routeGroupId", this.f50960b);
        int i9 = c12075j.f50943d;
        c12075j.f50943d = i9 + 1;
        c12075j.m19257b(3, i9, i8, null, bundle);
        this.f50965g = i8;
        if (this.f50961c) {
            c12075j.m19256a(i8);
            int i10 = this.f50962d;
            if (i10 >= 0) {
                c12075j.m19258c(this.f50965g, i10);
                this.f50962d = -1;
            }
            int i11 = this.f50963e;
            if (i11 != 0) {
                c12075j.m19259d(this.f50965g, i11);
                this.f50963e = 0;
            }
        }
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: d */
    public final void mo19265d() {
        ServiceConnectionC12080O serviceConnectionC12080O = this.f50966h;
        serviceConnectionC12080O.f50972w.remove(this);
        mo19261b();
        serviceConnectionC12080O.m19284m();
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: e */
    public final void mo19266e() {
        this.f50961c = true;
        C12075J c12075j = this.f50964f;
        if (c12075j != null) {
            c12075j.m19256a(this.f50965g);
        }
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: f */
    public final void mo19267f(int i8) {
        C12075J c12075j = this.f50964f;
        if (c12075j != null) {
            c12075j.m19258c(this.f50965g, i8);
        } else {
            this.f50962d = i8;
            this.f50963e = 0;
        }
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: g */
    public final void mo19268g() {
        mo19269h(0);
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: h */
    public final void mo19269h(int i8) {
        this.f50961c = false;
        C12075J c12075j = this.f50964f;
        if (c12075j != null) {
            int i9 = this.f50965g;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i8);
            int i10 = c12075j.f50943d;
            c12075j.f50943d = i10 + 1;
            c12075j.m19257b(6, i10, i9, null, bundle);
        }
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: i */
    public final void mo19270i(int i8) {
        C12075J c12075j = this.f50964f;
        if (c12075j != null) {
            c12075j.m19259d(this.f50965g, i8);
        } else {
            this.f50963e += i8;
        }
    }
}
