package p043F;

import java.util.List;
import java.util.Map;
import p044F0.InterfaceC0998K;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p432y.EnumC11999d0;
import p441z.C12292o;

/* renamed from: F.C */
/* loaded from: classes.dex */
public final class C0947C implements InterfaceC0998K {

    /* renamed from: a */
    public final Object f3398a;

    /* renamed from: b */
    public final int f3399b;

    /* renamed from: c */
    public final int f3400c;

    /* renamed from: d */
    public final int f3401d;

    /* renamed from: e */
    public final EnumC11999d0 f3402e;

    /* renamed from: f */
    public final int f3403f;

    /* renamed from: g */
    public final int f3404g;

    /* renamed from: h */
    public final boolean f3405h;

    /* renamed from: i */
    public final int f3406i;

    /* renamed from: j */
    public final C0973l f3407j;

    /* renamed from: k */
    public final C0973l f3408k;

    /* renamed from: l */
    public float f3409l;

    /* renamed from: m */
    public int f3410m;

    /* renamed from: n */
    public boolean f3411n;

    /* renamed from: o */
    public final C12292o f3412o;

    /* renamed from: p */
    public final boolean f3413p;

    /* renamed from: q */
    public final List f3414q;

    /* renamed from: r */
    public final List f3415r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC0998K f3416s;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C0947C(int i8, int i9, int i10, EnumC11999d0 enumC11999d0, int i11, int i12, int i13, C12292o c12292o, InterfaceC0998K interfaceC0998K) {
        this(r1, i8, i9, i10, enumC11999d0, i11, i12, false, i13, null, null, 0.0f, 0, false, c12292o, interfaceC0998K, false, r1, r1);
        C1157z c1157z = C1157z.f3959m;
    }

    /* renamed from: a */
    public final long m2043a() {
        InterfaceC0998K interfaceC0998K = this.f3416s;
        return AbstractC3487a.m6332g(interfaceC0998K.mo970k(), interfaceC0998K.mo969d());
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: d */
    public final int mo969d() {
        return this.f3416s.mo969d();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: k */
    public final int mo970k() {
        return this.f3416s.mo970k();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: l */
    public final Map mo971l() {
        return this.f3416s.mo971l();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: m */
    public final void mo972m() {
        this.f3416s.mo972m();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: n */
    public final InterfaceC5042c mo973n() {
        return this.f3416s.mo973n();
    }

    public C0947C(List list, int i8, int i9, int i10, EnumC11999d0 enumC11999d0, int i11, int i12, boolean z8, int i13, C0973l c0973l, C0973l c0973l2, float f8, int i14, boolean z9, C12292o c12292o, InterfaceC0998K interfaceC0998K, boolean z10, List list2, List list3) {
        this.f3398a = list;
        this.f3399b = i8;
        this.f3400c = i9;
        this.f3401d = i10;
        this.f3402e = enumC11999d0;
        this.f3403f = i11;
        this.f3404g = i12;
        this.f3405h = z8;
        this.f3406i = i13;
        this.f3407j = c0973l;
        this.f3408k = c0973l2;
        this.f3409l = f8;
        this.f3410m = i14;
        this.f3411n = z9;
        this.f3412o = c12292o;
        this.f3413p = z10;
        this.f3414q = list2;
        this.f3415r = list3;
        this.f3416s = interfaceC0998K;
    }
}
