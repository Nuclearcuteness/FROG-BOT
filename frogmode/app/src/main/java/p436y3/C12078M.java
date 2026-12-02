package p436y3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: y3.M */
/* loaded from: classes3.dex */
public final class C12078M extends AbstractC12101m implements InterfaceC12076K {

    /* renamed from: f */
    public final String f50950f;

    /* renamed from: g */
    public String f50951g;

    /* renamed from: h */
    public String f50952h;

    /* renamed from: i */
    public boolean f50953i;

    /* renamed from: k */
    public int f50955k;

    /* renamed from: l */
    public C12075J f50956l;

    /* renamed from: n */
    public final /* synthetic */ ServiceConnectionC12080O f50958n;

    /* renamed from: j */
    public int f50954j = -1;

    /* renamed from: m */
    public int f50957m = -1;

    public C12078M(ServiceConnectionC12080O serviceConnectionC12080O, String str) {
        this.f50958n = serviceConnectionC12080O;
        this.f50950f = str;
    }

    @Override // p436y3.InterfaceC12076K
    /* renamed from: a */
    public final int mo19260a() {
        return this.f50957m;
    }

    @Override // p436y3.InterfaceC12076K
    /* renamed from: b */
    public final void mo19261b() {
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            int i8 = this.f50957m;
            int i9 = c12075j.f50943d;
            c12075j.f50943d = i9 + 1;
            c12075j.m19257b(4, i9, i8, null, null);
            this.f50956l = null;
            this.f50957m = 0;
        }
    }

    @Override // p436y3.InterfaceC12076K
    /* renamed from: c */
    public final void mo19262c(C12075J c12075j) {
        C12077L c12077l = new C12077L(this);
        this.f50956l = c12075j;
        int i8 = c12075j.f50944e;
        c12075j.f50944e = i8 + 1;
        int i9 = c12075j.f50943d;
        c12075j.f50943d = i9 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f50950f);
        c12075j.m19257b(11, i9, i8, null, bundle);
        c12075j.f50947h.put(i9, c12077l);
        this.f50957m = i8;
        if (this.f50953i) {
            c12075j.m19256a(i8);
            int i10 = this.f50954j;
            if (i10 >= 0) {
                c12075j.m19258c(this.f50957m, i10);
                this.f50954j = -1;
            }
            int i11 = this.f50955k;
            if (i11 != 0) {
                c12075j.m19259d(this.f50957m, i11);
                this.f50955k = 0;
            }
        }
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: d */
    public final void mo19265d() {
        ServiceConnectionC12080O serviceConnectionC12080O = this.f50958n;
        serviceConnectionC12080O.f50972w.remove(this);
        mo19261b();
        serviceConnectionC12080O.m19284m();
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: e */
    public final void mo19266e() {
        this.f50953i = true;
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            c12075j.m19256a(this.f50957m);
        }
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: f */
    public final void mo19267f(int i8) {
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            c12075j.m19258c(this.f50957m, i8);
        } else {
            this.f50954j = i8;
            this.f50955k = 0;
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
        this.f50953i = false;
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            int i9 = this.f50957m;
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
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            c12075j.m19259d(this.f50957m, i8);
        } else {
            this.f50955k += i8;
        }
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: j */
    public final String mo19271j() {
        return this.f50951g;
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: k */
    public final String mo19272k() {
        return this.f50952h;
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: m */
    public final void mo19273m(String str) {
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            int i8 = this.f50957m;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i9 = c12075j.f50943d;
            c12075j.f50943d = i9 + 1;
            c12075j.m19257b(12, i9, i8, null, bundle);
        }
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: n */
    public final void mo19274n(String str) {
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            int i8 = this.f50957m;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i9 = c12075j.f50943d;
            c12075j.f50943d = i9 + 1;
            c12075j.m19257b(13, i9, i8, null, bundle);
        }
    }

    @Override // p436y3.AbstractC12101m
    /* renamed from: o */
    public final void mo19275o(List list) {
        C12075J c12075j = this.f50956l;
        if (c12075j != null) {
            int i8 = this.f50957m;
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i9 = c12075j.f50943d;
            c12075j.f50943d = i9 + 1;
            c12075j.m19257b(14, i9, i8, null, bundle);
        }
    }
}
