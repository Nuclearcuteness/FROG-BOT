package p162T;

import java.util.ArrayList;
import p008B.InterfaceC0192F0;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC1030i0;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: T.l2 */
/* loaded from: classes.dex */
public final class C4387l2 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: A */
    public final /* synthetic */ Integer f16887A;

    /* renamed from: n */
    public final /* synthetic */ ArrayList f16888n;

    /* renamed from: o */
    public final /* synthetic */ ArrayList f16889o;

    /* renamed from: p */
    public final /* synthetic */ ArrayList f16890p;

    /* renamed from: q */
    public final /* synthetic */ ArrayList f16891q;

    /* renamed from: r */
    public final /* synthetic */ C4214A0 f16892r;

    /* renamed from: s */
    public final /* synthetic */ int f16893s;

    /* renamed from: t */
    public final /* synthetic */ int f16894t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC0192F0 f16895u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC1030i0 f16896v;

    /* renamed from: w */
    public final /* synthetic */ int f16897w;

    /* renamed from: x */
    public final /* synthetic */ int f16898x;

    /* renamed from: y */
    public final /* synthetic */ Integer f16899y;

    /* renamed from: z */
    public final /* synthetic */ ArrayList f16900z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4387l2(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, C4214A0 c4214a0, int i8, int i9, InterfaceC0192F0 interfaceC0192F0, InterfaceC1030i0 interfaceC1030i0, int i10, int i11, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.f16888n = arrayList;
        this.f16889o = arrayList2;
        this.f16890p = arrayList3;
        this.f16891q = arrayList4;
        this.f16892r = c4214a0;
        this.f16893s = i8;
        this.f16894t = i9;
        this.f16895u = interfaceC0192F0;
        this.f16896v = interfaceC1030i0;
        this.f16897w = i10;
        this.f16898x = i11;
        this.f16899y = num;
        this.f16900z = arrayList5;
        this.f16887A = num2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        ArrayList arrayList = this.f16888n;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            AbstractC1006T.m2108d(0, 0, abstractC1006T, (AbstractC1007U) arrayList.get(i9));
        }
        ArrayList arrayList2 = this.f16889o;
        int size2 = arrayList2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            AbstractC1006T.m2108d(0, 0, abstractC1006T, (AbstractC1007U) arrayList2.get(i10));
        }
        ArrayList arrayList3 = this.f16890p;
        int size3 = arrayList3.size();
        int i11 = 0;
        while (true) {
            i8 = this.f16897w;
            if (i11 >= size3) {
                break;
            }
            AbstractC1007U abstractC1007U = (AbstractC1007U) arrayList3.get(i11);
            int i12 = (this.f16893s - this.f16894t) / 2;
            InterfaceC1030i0 interfaceC1030i0 = this.f16896v;
            AbstractC1006T.m2108d(this.f16895u.mo480c(interfaceC1030i0, interfaceC1030i0.getLayoutDirection()) + i12, i8 - this.f16898x, abstractC1006T, abstractC1007U);
            i11++;
        }
        ArrayList arrayList4 = this.f16891q;
        int size4 = arrayList4.size();
        for (int i13 = 0; i13 < size4; i13++) {
            AbstractC1007U abstractC1007U2 = (AbstractC1007U) arrayList4.get(i13);
            Integer num = this.f16899y;
            AbstractC1006T.m2108d(0, i8 - (num != null ? num.intValue() : 0), abstractC1006T, abstractC1007U2);
        }
        C4214A0 c4214a0 = this.f16892r;
        if (c4214a0 != null) {
            ArrayList arrayList5 = this.f16900z;
            int size5 = arrayList5.size();
            for (int i14 = 0; i14 < size5; i14++) {
                AbstractC1007U abstractC1007U3 = (AbstractC1007U) arrayList5.get(i14);
                Integer num2 = this.f16887A;
                AbstractC5444k.m9025e(num2);
                AbstractC1006T.m2108d(c4214a0.f15796a, i8 - num2.intValue(), abstractC1006T, abstractC1007U3);
            }
        }
        return C0900B.f3255a;
    }
}
