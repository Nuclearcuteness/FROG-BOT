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

/* renamed from: B.z */
/* loaded from: classes.dex */
public final class C0268z extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U[] f884n;

    /* renamed from: o */
    public final /* synthetic */ C0181A f885o;

    /* renamed from: p */
    public final /* synthetic */ int f886p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC0999L f887q;

    /* renamed from: r */
    public final /* synthetic */ int[] f888r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0268z(AbstractC1007U[] abstractC1007UArr, C0181A c0181a, int i8, InterfaceC0999L interfaceC0999L, int[] iArr) {
        super(1);
        this.f884n = abstractC1007UArr;
        this.f885o = c0181a;
        this.f886p = i8;
        this.f887q = interfaceC0999L;
        this.f888r = iArr;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        AbstractC1007U[] abstractC1007UArr = this.f884n;
        int length = abstractC1007UArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            AbstractC1007U abstractC1007U = abstractC1007UArr[i8];
            int i10 = i9 + 1;
            AbstractC5444k.m9025e(abstractC1007U);
            Object mo2102h = abstractC1007U.mo2102h();
            C0259u0 c0259u0 = mo2102h instanceof C0259u0 ? (C0259u0) mo2102h : null;
            EnumC6458m layoutDirection = this.f887q.getLayoutDirection();
            C0181A c0181a = this.f885o;
            c0181a.getClass();
            AbstractC4759u abstractC4759u = c0259u0 != null ? c0259u0.f866c : null;
            int i11 = this.f886p;
            AbstractC1006T.m2108d(abstractC4759u != null ? abstractC4759u.mo486s(i11 - abstractC1007U.f3638m, layoutDirection) : c0181a.f642b.mo13354a(0, i11 - abstractC1007U.f3638m, layoutDirection), this.f888r[i9], abstractC1006T, abstractC1007U);
            i8++;
            i9 = i10;
        }
        return C0900B.f3255a;
    }
}
