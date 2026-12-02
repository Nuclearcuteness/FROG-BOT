package p162T;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p179V.AbstractC4837r;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: T.m3 */
/* loaded from: classes3.dex */
public final class C4393m3 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f16926n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC1007U f16927o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0999L f16928p;

    /* renamed from: q */
    public final /* synthetic */ int f16929q;

    /* renamed from: r */
    public final /* synthetic */ int f16930r;

    /* renamed from: s */
    public final /* synthetic */ Integer f16931s;

    /* renamed from: t */
    public final /* synthetic */ Integer f16932t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4393m3(AbstractC1007U abstractC1007U, AbstractC1007U abstractC1007U2, InterfaceC0999L interfaceC0999L, int i8, int i9, Integer num, Integer num2) {
        super(1);
        this.f16926n = abstractC1007U;
        this.f16927o = abstractC1007U2;
        this.f16928p = interfaceC0999L;
        this.f16929q = i8;
        this.f16930r = i9;
        this.f16931s = num;
        this.f16932t = num2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        AbstractC1007U abstractC1007U = this.f16927o;
        int i8 = this.f16930r;
        AbstractC1007U abstractC1007U2 = this.f16926n;
        if (abstractC1007U2 != null && abstractC1007U != null) {
            Integer num = this.f16931s;
            AbstractC5444k.m9025e(num);
            int intValue = num.intValue();
            Integer num2 = this.f16932t;
            AbstractC5444k.m9025e(num2);
            int intValue2 = num2.intValue();
            float f8 = intValue == intValue2 ? AbstractC4403o3.f16976c : AbstractC4403o3.f16977d;
            InterfaceC0999L interfaceC0999L = this.f16928p;
            int mo611N = interfaceC0999L.mo611N(AbstractC4837r.f19385a) + interfaceC0999L.mo611N(f8);
            int mo609F = (interfaceC0999L.mo609F(AbstractC4403o3.f16978e) + abstractC1007U.f3639n) - intValue;
            int i9 = abstractC1007U2.f3638m;
            int i10 = this.f16929q;
            int i11 = (i8 - intValue2) - mo611N;
            AbstractC1006T.m2110f((i10 - i9) / 2, i11, abstractC1006T, abstractC1007U2);
            AbstractC1006T.m2110f((i10 - abstractC1007U.f3638m) / 2, i11 - mo609F, abstractC1006T, abstractC1007U);
        } else if (abstractC1007U2 != null) {
            float f9 = AbstractC4403o3.f16974a;
            AbstractC1006T.m2110f(0, (i8 - abstractC1007U2.f3639n) / 2, abstractC1006T, abstractC1007U2);
        } else if (abstractC1007U != null) {
            float f10 = AbstractC4403o3.f16974a;
            AbstractC1006T.m2110f(0, (i8 - abstractC1007U.f3639n) / 2, abstractC1006T, abstractC1007U);
        }
        return C0900B.f3255a;
    }
}
