package p008B;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;

/* renamed from: B.U */
/* loaded from: classes3.dex */
public final class C0212U extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int[] f734n;

    /* renamed from: o */
    public final /* synthetic */ int f735o;

    /* renamed from: p */
    public final /* synthetic */ int f736p;

    /* renamed from: q */
    public final /* synthetic */ int f737q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC1007U[] f738r;

    /* renamed from: s */
    public final /* synthetic */ C0215X f739s;

    /* renamed from: t */
    public final /* synthetic */ int f740t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC0999L f741u;

    /* renamed from: v */
    public final /* synthetic */ int[] f742v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0212U(int[] iArr, int i8, int i9, int i10, AbstractC1007U[] abstractC1007UArr, C0215X c0215x, int i11, InterfaceC0999L interfaceC0999L, int[] iArr2) {
        super(1);
        this.f734n = iArr;
        this.f735o = i8;
        this.f736p = i9;
        this.f737q = i10;
        this.f738r = abstractC1007UArr;
        this.f739s = c0215x;
        this.f740t = i11;
        this.f741u = interfaceC0999L;
        this.f742v = iArr2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC4759u abstractC4759u;
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        int[] iArr = this.f734n;
        int i8 = iArr != null ? iArr[this.f735o] : 0;
        int i9 = this.f736p;
        for (int i10 = i9; i10 < this.f737q; i10++) {
            AbstractC1007U abstractC1007U = this.f738r[i10];
            AbstractC5444k.m9025e(abstractC1007U);
            Object mo2102h = abstractC1007U.mo2102h();
            C0259u0 c0259u0 = mo2102h instanceof C0259u0 ? (C0259u0) mo2102h : null;
            this.f741u.getLayoutDirection();
            C0215X c0215x = this.f739s;
            if (c0259u0 != null) {
                c0215x.getClass();
                abstractC4759u = c0259u0.f866c;
                if (abstractC4759u != null) {
                    c0215x.getClass();
                    AbstractC1006T.m2108d(this.f742v[i10 - i9], abstractC4759u.mo486s(this.f740t - abstractC1007U.mo2116Z(), EnumC6458m.f25999m) + i8, abstractC1006T, abstractC1007U);
                }
            }
            abstractC4759u = c0215x.f753d;
            c0215x.getClass();
            AbstractC1006T.m2108d(this.f742v[i10 - i9], abstractC4759u.mo486s(this.f740t - abstractC1007U.mo2116Z(), EnumC6458m.f25999m) + i8, abstractC1006T, abstractC1007U);
        }
        return C0900B.f3255a;
    }
}
