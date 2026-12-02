package p008B;

import java.util.List;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5455v;

/* renamed from: B.u */
/* loaded from: classes.dex */
public final class C0258u extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U[] f858n;

    /* renamed from: o */
    public final /* synthetic */ List f859o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0999L f860p;

    /* renamed from: q */
    public final /* synthetic */ C5455v f861q;

    /* renamed from: r */
    public final /* synthetic */ C5455v f862r;

    /* renamed from: s */
    public final /* synthetic */ C0260v f863s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0258u(AbstractC1007U[] abstractC1007UArr, List list, InterfaceC0999L interfaceC0999L, C5455v c5455v, C5455v c5455v2, C0260v c0260v) {
        super(1);
        this.f858n = abstractC1007UArr;
        this.f859o = list;
        this.f860p = interfaceC0999L;
        this.f861q = c5455v;
        this.f862r = c5455v2;
        this.f863s = c0260v;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        AbstractC1007U[] abstractC1007UArr = this.f858n;
        int length = abstractC1007UArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i9 < length) {
            int i10 = i8;
            AbstractC1007U abstractC1007U = abstractC1007UArr[i9];
            AbstractC5444k.m9026f(abstractC1007U, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            AbstractC0254s.m584b(abstractC1006T, abstractC1007U, (InterfaceC0996I) this.f859o.get(i10), this.f860p.getLayoutDirection(), this.f861q.f22111m, this.f862r.f22111m, this.f863s.f867a);
            i9++;
            i8 = i10 + 1;
        }
        return C0900B.f3255a;
    }
}
