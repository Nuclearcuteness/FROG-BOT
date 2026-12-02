package p035E;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1030i0;
import p186V6.InterfaceC5042c;
import p244c1.EnumC6458m;

/* renamed from: E.U */
/* loaded from: classes.dex */
public final class C0663U implements InterfaceC0999L {

    /* renamed from: m */
    public final C0656M f2350m;

    /* renamed from: n */
    public final InterfaceC1030i0 f2351n;

    /* renamed from: o */
    public final InterfaceC0658O f2352o;

    /* renamed from: p */
    public final HashMap f2353p = new HashMap();

    public C0663U(C0656M c0656m, InterfaceC1030i0 interfaceC1030i0) {
        this.f2350m = c0656m;
        this.f2351n = interfaceC1030i0;
        this.f2352o = (InterfaceC0658O) c0656m.f2331b.mo15a();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return this.f2351n.mo609F(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final float mo610H(long j8) {
        return this.f2351n.mo610H(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final int mo611N(float f8) {
        return this.f2351n.mo611N(f8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final long mo612T(long j8) {
        return this.f2351n.mo612T(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final float mo613V(long j8) {
        return this.f2351n.mo613V(j8);
    }

    /* renamed from: a */
    public final List m1533a(int i8, long j8) {
        HashMap hashMap = this.f2353p;
        List list = (List) hashMap.get(Integer.valueOf(i8));
        if (list != null) {
            return list;
        }
        InterfaceC0658O interfaceC0658O = this.f2352o;
        Object mo992c = interfaceC0658O.mo992c(i8);
        List mo2131j0 = this.f2351n.mo2131j0(mo992c, this.f2350m.m1529a(mo992c, i8, interfaceC0658O.mo993d(i8)));
        int size = mo2131j0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(((InterfaceC0996I) mo2131j0.get(i9)).mo2100d(j8));
        }
        hashMap.put(Integer.valueOf(i8), arrayList);
        return arrayList;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f2351n.mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return this.f2351n.mo616c0(f8);
    }

    @Override // p044F0.InterfaceC1038o
    public final EnumC6458m getLayoutDirection() {
        return this.f2351n.getLayoutDirection();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return this.f2351n.mo622i0(i8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return this.f2351n.mo624k0(f8);
    }

    @Override // p044F0.InterfaceC0999L
    /* renamed from: l0 */
    public final InterfaceC0998K mo1534l0(int i8, int i9, Map map, InterfaceC5042c interfaceC5042c) {
        return this.f2351n.mo1534l0(i8, i9, map, interfaceC5042c);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f2351n.mo625p();
    }

    @Override // p044F0.InterfaceC1038o
    /* renamed from: t */
    public final boolean mo1535t() {
        return this.f2351n.mo1535t();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final long mo626v(long j8) {
        return this.f2351n.mo626v(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return this.f2351n.mo627y(f8);
    }
}
