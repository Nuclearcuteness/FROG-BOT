package p162T;

import p008B.AbstractC0240l;
import p008B.C0224d;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0228f;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6446a;

/* renamed from: T.s */
/* loaded from: classes.dex */
public final class C4419s extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f17049n;

    /* renamed from: o */
    public final /* synthetic */ int f17050o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC1007U f17051p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC0226e f17052q;

    /* renamed from: r */
    public final /* synthetic */ long f17053r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC1007U f17054s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC0999L f17055t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC0228f f17056u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4419s(AbstractC1007U abstractC1007U, int i8, AbstractC1007U abstractC1007U2, InterfaceC0226e interfaceC0226e, long j8, AbstractC1007U abstractC1007U3, InterfaceC0999L interfaceC0999L, InterfaceC0228f interfaceC0228f, int i9) {
        super(1);
        this.f17049n = abstractC1007U;
        this.f17050o = i8;
        this.f17051p = abstractC1007U2;
        this.f17052q = interfaceC0226e;
        this.f17053r = j8;
        this.f17054s = abstractC1007U3;
        this.f17055t = interfaceC0999L;
        this.f17056u = interfaceC0228f;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int max;
        int m11061h;
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        AbstractC1007U abstractC1007U = this.f17049n;
        int i8 = abstractC1007U.f3639n;
        int i9 = this.f17050o;
        int i10 = 0;
        AbstractC1006T.m2110f(0, (i9 - i8) / 2, abstractC1006T, abstractC1007U);
        C0224d c0224d = AbstractC0240l.f810e;
        InterfaceC0226e interfaceC0226e = this.f17052q;
        boolean m9023c = AbstractC5444k.m9023c(interfaceC0226e, c0224d);
        AbstractC1007U abstractC1007U2 = this.f17051p;
        AbstractC1007U abstractC1007U3 = this.f17054s;
        long j8 = this.f17053r;
        if (m9023c) {
            int m11061h2 = C6446a.m11061h(j8);
            int i11 = abstractC1007U2.f3638m;
            max = (m11061h2 - i11) / 2;
            int i12 = abstractC1007U.f3638m;
            if (max < i12) {
                m11061h = i12 - max;
            } else if (i11 + max > C6446a.m11061h(j8) - abstractC1007U3.f3638m) {
                m11061h = (C6446a.m11061h(j8) - abstractC1007U3.f3638m) - (abstractC1007U2.f3638m + max);
            }
            max += m11061h;
        } else if (AbstractC5444k.m9023c(interfaceC0226e, AbstractC0240l.f807b)) {
            max = (C6446a.m11061h(j8) - abstractC1007U2.f3638m) - abstractC1007U3.f3638m;
        } else {
            max = Math.max(this.f17055t.mo611N(AbstractC4434v.f17123b), abstractC1007U.f3638m);
        }
        InterfaceC0228f interfaceC0228f = this.f17056u;
        if (AbstractC5444k.m9023c(interfaceC0228f, c0224d)) {
            i10 = (i9 - abstractC1007U2.f3639n) / 2;
        } else if (AbstractC5444k.m9023c(interfaceC0228f, AbstractC0240l.f809d)) {
            i10 = i9 - abstractC1007U2.f3639n;
        }
        AbstractC1006T.m2110f(max, i10, abstractC1006T, abstractC1007U2);
        AbstractC1006T.m2110f(C6446a.m11061h(j8) - abstractC1007U3.f3638m, (i9 - abstractC1007U3.f3639n) / 2, abstractC1006T, abstractC1007U3);
        return C0900B.f3255a;
    }
}
