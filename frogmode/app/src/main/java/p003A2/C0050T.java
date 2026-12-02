package p003A2;

import java.util.List;
import p011B2.AbstractC0322f;
import p011B2.InterfaceC0329m;
import p029D2.InterfaceC0583x;
import p172U1.C4708q0;
import p172U1.C4711s;

/* renamed from: A2.T */
/* loaded from: classes3.dex */
public final class C0050T implements InterfaceC0583x {

    /* renamed from: a */
    public final InterfaceC0583x f108a;

    /* renamed from: b */
    public final C4708q0 f109b;

    public C0050T(InterfaceC0583x interfaceC0583x, C4708q0 c4708q0) {
        this.f108a = interfaceC0583x;
        this.f109b = c4708q0;
    }

    /* renamed from: a */
    public final boolean m134a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0050T) {
            return this.f108a.equals(((C0050T) obj).f108a);
        }
        return false;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: b */
    public final void mo135b() {
        this.f108a.mo135b();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: c */
    public final void mo136c(boolean z8) {
        this.f108a.mo136c(z8);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: d */
    public final boolean mo137d(int i8, long j8) {
        return this.f108a.mo137d(i8, j8);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: e */
    public final C4711s mo138e(int i8) {
        return this.f109b.f18452d[this.f108a.mo140g(i8)];
    }

    public final boolean equals(Object obj) {
        if (m134a(obj) && (obj instanceof C0050T)) {
            return this.f109b.equals(((C0050T) obj).f109b);
        }
        return false;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: f */
    public final void mo139f() {
        this.f108a.mo139f();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: g */
    public final int mo140g(int i8) {
        return this.f108a.mo140g(i8);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: h */
    public final int mo141h(long j8, List list) {
        return this.f108a.mo141h(j8, list);
    }

    public final int hashCode() {
        return this.f109b.hashCode() + (this.f108a.hashCode() * 31);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: i */
    public final int mo142i(C4711s c4711s) {
        return this.f108a.mo155v(this.f109b.m7802b(c4711s));
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: j */
    public final void mo143j(long j8, long j9, long j10, List list, InterfaceC0329m[] interfaceC0329mArr) {
        this.f108a.mo143j(j8, j9, j10, list, interfaceC0329mArr);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: k */
    public final int mo144k() {
        return this.f108a.mo144k();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: l */
    public final C4708q0 mo145l() {
        return this.f109b;
    }

    @Override // p029D2.InterfaceC0583x
    public final int length() {
        return this.f108a.length();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: m */
    public final C4711s mo146m() {
        return this.f109b.f18452d[this.f108a.mo144k()];
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: n */
    public final int mo147n() {
        return this.f108a.mo147n();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: o */
    public final int mo148o() {
        return this.f108a.mo148o();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: p */
    public final boolean mo149p(int i8, long j8) {
        return this.f108a.mo149p(i8, j8);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: q */
    public final void mo150q(float f8) {
        this.f108a.mo150q(f8);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: r */
    public final Object mo151r() {
        return this.f108a.mo151r();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: s */
    public final void mo152s() {
        this.f108a.mo152s();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: t */
    public final boolean mo153t(long j8, AbstractC0322f abstractC0322f, List list) {
        return this.f108a.mo153t(j8, abstractC0322f, list);
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: u */
    public final void mo154u() {
        this.f108a.mo154u();
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: v */
    public final int mo155v(int i8) {
        return this.f108a.mo155v(i8);
    }
}
