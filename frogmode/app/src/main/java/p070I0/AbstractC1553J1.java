package p070I0;

import android.view.View;
import android.view.ViewGroup;
import com.frogmode.skeleton.R;
import java.util.Collection;
import p004A3.C0109A;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2723j;
import p129P.AbstractC3488b;
import p188W.AbstractC5161t;
import p188W.C5165v;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p261e0.C6928a;
import p277g0.AbstractC7361n;
import p293h7.AbstractC7635F;
import p313j7.C8947e;

/* renamed from: I0.J1 */
/* loaded from: classes.dex */
public abstract class AbstractC1553J1 {

    /* renamed from: a */
    public static final ViewGroup.LayoutParams f5453a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1547H1 m3291a(AbstractC1585a abstractC1585a, AbstractC5161t abstractC5161t, C6928a c6928a) {
        C1660z c1660z;
        C1547H1 c1547h1;
        if (AbstractC1540F0.f5395a.compareAndSet(false, true)) {
            C8947e m6384a = AbstractC3488b.m6384a(1, 6, null);
            AbstractC7635F.m13243x(AbstractC7635F.m13221b((InterfaceC2723j) C1607h0.f5637y.getValue()), null, null, new C1537E0(m6384a, null), 3);
            C0109A c0109a = new C0109A(12, m6384a);
            synchronized (AbstractC7361n.f30185b) {
                AbstractC7361n.f30191h = AbstractC1147p.m2318d1((Collection) AbstractC7361n.f30191h, c0109a);
            }
            AbstractC7361n.m12711a();
        }
        if (abstractC1585a.getChildCount() > 0) {
            View childAt = abstractC1585a.getChildAt(0);
            if (childAt instanceof C1660z) {
                c1660z = (C1660z) childAt;
                if (c1660z == null) {
                    c1660z = new C1660z(abstractC1585a.getContext(), abstractC5161t.mo8465h());
                    abstractC1585a.addView(c1660z.getView(), f5453a);
                }
                C5165v c5165v = new C5165v(abstractC5161t, new C6491A(c1660z.getRoot()));
                Object tag = c1660z.getView().getTag(R.id.wrapped_composition_tag);
                c1547h1 = tag instanceof C1547H1 ? (C1547H1) tag : null;
                if (c1547h1 == null) {
                    c1547h1 = new C1547H1(c1660z, c5165v);
                    c1660z.getView().setTag(R.id.wrapped_composition_tag, c1547h1);
                }
                c1547h1.m3287d(c6928a);
                if (!AbstractC5444k.m9023c(c1660z.getCoroutineContext(), abstractC5161t.mo8465h())) {
                    c1660z.setCoroutineContext(abstractC5161t.mo8465h());
                }
                return c1547h1;
            }
        } else {
            abstractC1585a.removeAllViews();
        }
        c1660z = null;
        if (c1660z == null) {
        }
        C5165v c5165v2 = new C5165v(abstractC5161t, new C6491A(c1660z.getRoot()));
        Object tag2 = c1660z.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof C1547H1) {
        }
        if (c1547h1 == null) {
        }
        c1547h1.m3287d(c6928a);
        if (!AbstractC5444k.m9023c(c1660z.getCoroutineContext(), abstractC5161t.mo8465h())) {
        }
        return c1547h1;
    }
}
