package p078J;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p026D.C0513u;
import p041E6.C0911j;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p062H0.C1351G;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p244c1.C6454i;
import p244c1.EnumC6458m;
import p269f1.AbstractC7080g;
import p269f1.C7074a;
import p269f1.C7075b;
import p278g1.C7375b;
import p278g1.C7392s;
import p350o0.C10334d;

/* renamed from: J.U0 */
/* loaded from: classes3.dex */
public final class C1834U0 implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ int f6563a;

    /* renamed from: b */
    public final Object f6564b;

    /* renamed from: c */
    public final Object f6565c;

    public /* synthetic */ C1834U0(Object obj, int i8, Object obj2) {
        this.f6563a = i8;
        this.f6564b = obj;
        this.f6565c = obj2;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        switch (this.f6563a) {
            case 0:
                return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
            case 1:
                AbstractC7080g abstractC7080g = (AbstractC7080g) this.f6564b;
                ViewGroup.LayoutParams layoutParams = abstractC7080g.getLayoutParams();
                AbstractC5444k.m9025e(layoutParams);
                abstractC7080g.measure(AbstractC7080g.m12401k(abstractC7080g, 0, i8, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
                return abstractC7080g.getMeasuredHeight();
            default:
                return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
        }
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        switch (this.f6563a) {
            case 0:
                return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
            case 1:
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                AbstractC7080g abstractC7080g = (AbstractC7080g) this.f6564b;
                ViewGroup.LayoutParams layoutParams = abstractC7080g.getLayoutParams();
                AbstractC5444k.m9025e(layoutParams);
                abstractC7080g.measure(makeMeasureSpec, AbstractC7080g.m12401k(abstractC7080g, 0, i8, layoutParams.height));
                return abstractC7080g.getMeasuredWidth();
            default:
                return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
        }
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        switch (this.f6563a) {
            case 0:
                return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
            case 1:
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                AbstractC7080g abstractC7080g = (AbstractC7080g) this.f6564b;
                ViewGroup.LayoutParams layoutParams = abstractC7080g.getLayoutParams();
                AbstractC5444k.m9025e(layoutParams);
                abstractC7080g.measure(makeMeasureSpec, AbstractC7080g.m12401k(abstractC7080g, 0, i8, layoutParams.height));
                return abstractC7080g.getMeasuredWidth();
            default:
                return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
        }
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        switch (this.f6563a) {
            case 0:
                return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
            case 1:
                AbstractC7080g abstractC7080g = (AbstractC7080g) this.f6564b;
                ViewGroup.LayoutParams layoutParams = abstractC7080g.getLayoutParams();
                AbstractC5444k.m9025e(layoutParams);
                abstractC7080g.measure(AbstractC7080g.m12401k(abstractC7080g, 0, i8, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
                return abstractC7080g.getMeasuredHeight();
            default:
                return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
        }
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        switch (this.f6563a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i8 = 0; i8 < size; i8++) {
                    Object obj = list.get(i8);
                    if (!(((InterfaceC0996I) obj).mo2102h() instanceof C1838W0)) {
                        arrayList.add(obj);
                    }
                }
                List list2 = (List) ((InterfaceC5040a) this.f6565c).mo15a();
                ArrayList arrayList2 = null;
                if (list2 != null) {
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        C10334d c10334d = (C10334d) list2.get(i9);
                        C0911j c0911j = c10334d != null ? new C0911j(((InterfaceC0996I) arrayList.get(i9)).mo2100d(AbstractC3489c.m6451c(0, (int) Math.floor(c10334d.m16543d()), (int) Math.floor(c10334d.m16542c()), 5)), new C6454i(AbstractC3489c.m6465j(Math.round(c10334d.f44135a), Math.round(c10334d.f44136b)))) : null;
                        if (c0911j != null) {
                            arrayList3.add(c0911j);
                        }
                    }
                    arrayList2 = arrayList3;
                }
                ArrayList arrayList4 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    Object obj2 = list.get(i10);
                    if (((InterfaceC0996I) obj2).mo2102h() instanceof C1838W0) {
                        arrayList4.add(obj2);
                    }
                }
                return interfaceC0999L.mo1534l0(C6446a.m11061h(j8), C6446a.m11060g(j8), C1119A.f3913m, new C0513u(arrayList2, 10, AbstractC4759u.m7895p(arrayList4, (InterfaceC5040a) this.f6564b)));
            case 1:
                AbstractC7080g abstractC7080g = (AbstractC7080g) this.f6564b;
                int childCount = abstractC7080g.getChildCount();
                C1119A c1119a = C1119A.f3913m;
                if (childCount == 0) {
                    return interfaceC0999L.mo1534l0(C6446a.m11063j(j8), C6446a.m11062i(j8), c1119a, C7074a.f28436p);
                }
                if (C6446a.m11063j(j8) != 0) {
                    abstractC7080g.getChildAt(0).setMinimumWidth(C6446a.m11063j(j8));
                }
                if (C6446a.m11062i(j8) != 0) {
                    abstractC7080g.getChildAt(0).setMinimumHeight(C6446a.m11062i(j8));
                }
                int m11063j = C6446a.m11063j(j8);
                int m11061h = C6446a.m11061h(j8);
                ViewGroup.LayoutParams layoutParams = abstractC7080g.getLayoutParams();
                AbstractC5444k.m9025e(layoutParams);
                int m12401k = AbstractC7080g.m12401k(abstractC7080g, m11063j, m11061h, layoutParams.width);
                int m11062i = C6446a.m11062i(j8);
                int m11060g = C6446a.m11060g(j8);
                ViewGroup.LayoutParams layoutParams2 = abstractC7080g.getLayoutParams();
                AbstractC5444k.m9025e(layoutParams2);
                abstractC7080g.measure(m12401k, AbstractC7080g.m12401k(abstractC7080g, m11062i, m11060g, layoutParams2.height));
                return interfaceC0999L.mo1534l0(abstractC7080g.getMeasuredWidth(), abstractC7080g.getMeasuredHeight(), c1119a, new C7075b(abstractC7080g, (C1351G) this.f6565c, 1));
            default:
                ((C7392s) this.f6564b).setParentLayoutDirection((EnumC6458m) this.f6565c);
                return interfaceC0999L.mo1534l0(0, 0, C1119A.f3913m, C7375b.f30243q);
        }
    }
}
