package p399u;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;

/* renamed from: u.h */
/* loaded from: classes.dex */
public final class C11185h extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U[] f47575n;

    /* renamed from: o */
    public final /* synthetic */ C11186i f47576o;

    /* renamed from: p */
    public final /* synthetic */ int f47577p;

    /* renamed from: q */
    public final /* synthetic */ int f47578q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11185h(AbstractC1007U[] abstractC1007UArr, C11186i c11186i, int i8, int i9) {
        super(1);
        this.f47575n = abstractC1007UArr;
        this.f47576o = c11186i;
        this.f47577p = i8;
        this.f47578q = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        for (AbstractC1007U abstractC1007U : this.f47575n) {
            if (abstractC1007U != null) {
                long mo13355a = this.f47576o.f47579a.f47588b.mo13355a(AbstractC3487a.m6332g(abstractC1007U.f3638m, abstractC1007U.f3639n), AbstractC3487a.m6332g(this.f47577p, this.f47578q), EnumC6458m.f25999m);
                AbstractC1006T.m2108d((int) (mo13355a >> 32), (int) (mo13355a & 4294967295L), abstractC1006T, abstractC1007U);
            }
        }
        return C0900B.f3255a;
    }
}
