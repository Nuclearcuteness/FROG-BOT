package p071I1;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p002A1.C0027a;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p058G5.AbstractC1302e;
import p095L.C2770w;
import p195W6.AbstractC5444k;
import p251d.C6792b;

/* renamed from: I1.l */
/* loaded from: classes3.dex */
public final class C1701l {

    /* renamed from: a */
    public final ViewGroup f6003a;

    /* renamed from: b */
    public final ArrayList f6004b;

    /* renamed from: c */
    public final ArrayList f6005c;

    /* renamed from: d */
    public boolean f6006d;

    /* renamed from: e */
    public boolean f6007e;

    /* renamed from: f */
    public boolean f6008f;

    public C1701l(ViewGroup viewGroup) {
        AbstractC5444k.m9028h(viewGroup, "container");
        this.f6003a = viewGroup;
        this.f6004b = new ArrayList();
        this.f6005c = new ArrayList();
    }

    /* renamed from: g */
    public static final C1701l m3717g(ViewGroup viewGroup, C0027a c0027a) {
        return AbstractC1302e.m2697E(viewGroup, c0027a);
    }

    /* renamed from: h */
    public static final C1701l m3718h(ViewGroup viewGroup, AbstractC1675M abstractC1675M) {
        AbstractC5444k.m9028h(viewGroup, "container");
        AbstractC5444k.m9028h(abstractC1675M, "fragmentManager");
        C0027a m3621H = abstractC1675M.m3621H();
        AbstractC5444k.m9027g(m3621H, "fragmentManager.specialEffectsControllerFactory");
        return AbstractC1302e.m2697E(viewGroup, m3621H);
    }

    /* renamed from: a */
    public final void m3719a(AbstractC1687Z abstractC1687Z) {
        AbstractC5444k.m9028h(abstractC1687Z, "operation");
        if (abstractC1687Z.f5953b) {
            throw null;
        }
    }

    /* renamed from: b */
    public final void m3720b(ArrayList arrayList, boolean z8) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            ((AbstractC1687Z) it.next()).getClass();
            throw null;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        if (listIterator.hasPrevious()) {
            ((AbstractC1687Z) listIterator.previous()).getClass();
            throw null;
        }
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Executing operations from " + ((Object) null) + " to " + ((Object) null));
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ((AbstractC1687Z) AbstractC1147p.m2307S0(arrayList)).getClass();
        if (arrayList.size() > 0) {
            ((AbstractC1687Z) arrayList.get(0)).getClass();
            throw null;
        }
        if (arrayList.size() > 0) {
            AbstractC1687Z abstractC1687Z = (AbstractC1687Z) arrayList.get(0);
            arrayList2.add(new C1695f(abstractC1687Z, z8));
            new C1700k(abstractC1687Z);
            abstractC1687Z.getClass();
            if (!z8) {
                throw null;
            }
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList3.get(i8);
            i8++;
            if (!((C1700k) obj).m8943E()) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList4.get(i9);
            i9++;
            ((C1700k) obj2).getClass();
        }
        int size3 = arrayList5.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayList5.get(i10);
            i10++;
            ((C1700k) obj3).getClass();
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        if (arrayList2.size() > 0) {
            ((C1695f) arrayList2.get(0)).getClass();
            throw null;
        }
        arrayList7.isEmpty();
        int size4 = arrayList2.size();
        int i11 = 0;
        while (i11 < size4) {
            Object obj4 = arrayList2.get(i11);
            i11++;
            C1695f c1695f = (C1695f) obj4;
            Context context = this.f6003a.getContext();
            c1695f.getClass();
            AbstractC5444k.m9027g(context, "context");
            C2770w m3713d0 = c1695f.m3713d0(context);
            if (m3713d0 != null) {
                if (((AnimatorSet) m3713d0.f9799o) != null) {
                    throw null;
                }
                arrayList6.add(c1695f);
            }
        }
        if (arrayList6.size() <= 0) {
            return;
        }
        ((C1695f) arrayList6.get(0)).getClass();
        throw null;
    }

    /* renamed from: c */
    public final void m3721c() {
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        ArrayList arrayList = this.f6005c;
        m3727k(arrayList);
        AbstractC5444k.m9028h(arrayList, "operations");
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC1687Z) obj).getClass();
            AbstractC1154w.m2361v0(arrayList2, null);
        }
        List m2332r1 = AbstractC1147p.m2332r1(AbstractC1147p.m2337w1(arrayList2));
        int size2 = m2332r1.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((AbstractC1686Y) m2332r1.get(i9)).mo3700a(this.f6003a);
        }
        int size3 = arrayList.size();
        for (int i10 = 0; i10 < size3; i10++) {
            m3719a((AbstractC1687Z) arrayList.get(i10));
        }
        List m2332r12 = AbstractC1147p.m2332r1(arrayList);
        if (m2332r12.size() <= 0) {
            return;
        }
        ((AbstractC1687Z) m2332r12.get(0)).getClass();
        throw null;
    }

    /* renamed from: d */
    public final void m3722d() {
        if (this.f6008f) {
            return;
        }
        if (!this.f6003a.isAttachedToWindow()) {
            m3723e();
            this.f6007e = false;
            return;
        }
        synchronized (this.f6004b) {
            try {
                ArrayList m2334t1 = AbstractC1147p.m2334t1(this.f6005c);
                this.f6005c.clear();
                int size = m2334t1.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = m2334t1.get(i8);
                    i8++;
                    AbstractC1687Z abstractC1687Z = (AbstractC1687Z) obj;
                    if (!this.f6004b.isEmpty()) {
                        abstractC1687Z.getClass();
                        throw null;
                    }
                    abstractC1687Z.getClass();
                }
                int size2 = m2334t1.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = m2334t1.get(i9);
                    i9++;
                    AbstractC1687Z abstractC1687Z2 = (AbstractC1687Z) obj2;
                    if (this.f6006d) {
                        if (AbstractC1675M.m3610J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + abstractC1687Z2);
                        }
                        abstractC1687Z2.m3704b();
                        throw null;
                    }
                    if (AbstractC1675M.m3610J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + abstractC1687Z2);
                    }
                    abstractC1687Z2.m3703a(this.f6003a);
                    this.f6006d = false;
                    this.f6005c.add(abstractC1687Z2);
                }
                if (!this.f6004b.isEmpty()) {
                    m3728l();
                    ArrayList m2334t12 = AbstractC1147p.m2334t1(this.f6004b);
                    if (m2334t12.isEmpty()) {
                        return;
                    }
                    this.f6004b.clear();
                    this.f6005c.addAll(m2334t12);
                    if (AbstractC1675M.m3610J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    m3720b(m2334t12, this.f6007e);
                    int i10 = 0;
                    if (m2334t12.size() > 0) {
                        ((AbstractC1687Z) m2334t12.get(0)).getClass();
                        throw null;
                    }
                    ArrayList arrayList = new ArrayList();
                    int size3 = m2334t12.size();
                    while (i10 < size3) {
                        Object obj3 = m2334t12.get(i10);
                        i10++;
                        ((AbstractC1687Z) obj3).getClass();
                        AbstractC1154w.m2361v0(arrayList, null);
                    }
                    boolean isEmpty = arrayList.isEmpty();
                    boolean z8 = !isEmpty;
                    if (m2334t12.size() > 0) {
                        ((AbstractC1687Z) m2334t12.get(0)).getClass();
                        throw null;
                    }
                    this.f6006d = !z8;
                    if (AbstractC1675M.m3610J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + z8 + " \ntransition = true");
                    }
                    if (!isEmpty) {
                        m3727k(m2334t12);
                        int size4 = m2334t12.size();
                        for (int i11 = 0; i11 < size4; i11++) {
                            m3719a((AbstractC1687Z) m2334t12.get(i11));
                        }
                    }
                    this.f6007e = false;
                    if (AbstractC1675M.m3610J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m3723e() {
        String str;
        String str2;
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.f6003a.isAttachedToWindow();
        synchronized (this.f6004b) {
            try {
                m3728l();
                m3727k(this.f6004b);
                ArrayList m2334t1 = AbstractC1147p.m2334t1(this.f6005c);
                int size = m2334t1.size();
                int i8 = 0;
                int i9 = 0;
                while (i9 < size) {
                    Object obj = m2334t1.get(i9);
                    i9++;
                    ((AbstractC1687Z) obj).getClass();
                }
                int size2 = m2334t1.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = m2334t1.get(i10);
                    i10++;
                    AbstractC1687Z abstractC1687Z = (AbstractC1687Z) obj2;
                    if (AbstractC1675M.m3610J(2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f6003a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + abstractC1687Z);
                    }
                    abstractC1687Z.m3703a(this.f6003a);
                }
                ArrayList m2334t12 = AbstractC1147p.m2334t1(this.f6004b);
                int size3 = m2334t12.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = m2334t12.get(i11);
                    i11++;
                    ((AbstractC1687Z) obj3).getClass();
                }
                int size4 = m2334t12.size();
                while (i8 < size4) {
                    Object obj4 = m2334t12.get(i8);
                    i8++;
                    AbstractC1687Z abstractC1687Z2 = (AbstractC1687Z) obj4;
                    if (AbstractC1675M.m3610J(2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f6003a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + abstractC1687Z2);
                    }
                    abstractC1687Z2.m3703a(this.f6003a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public final void m3724f() {
        if (this.f6008f) {
            if (AbstractC1675M.m3610J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f6008f = false;
            m3722d();
        }
    }

    /* renamed from: i */
    public final void m3725i() {
        synchronized (this.f6004b) {
            m3728l();
            ArrayList arrayList = this.f6004b;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            if (listIterator.hasPrevious()) {
                ((AbstractC1687Z) listIterator.previous()).getClass();
                throw null;
            }
            this.f6008f = false;
        }
    }

    /* renamed from: j */
    public final void m3726j(C6792b c6792b) {
        AbstractC5444k.m9028h(c6792b, "backEvent");
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + c6792b.f27235c);
        }
        ArrayList arrayList = this.f6005c;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC1687Z) obj).getClass();
            AbstractC1154w.m2361v0(arrayList2, null);
        }
        List m2332r1 = AbstractC1147p.m2332r1(AbstractC1147p.m2337w1(arrayList2));
        int size2 = m2332r1.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((AbstractC1686Y) m2332r1.get(i9)).mo3701b(c6792b, this.f6003a);
        }
    }

    /* renamed from: k */
    public final void m3727k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC1687Z abstractC1687Z = (AbstractC1687Z) arrayList.get(i8);
            if (!abstractC1687Z.f5952a) {
                abstractC1687Z.f5952a = true;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj = arrayList.get(i9);
            i9++;
            ((AbstractC1687Z) obj).getClass();
            AbstractC1154w.m2361v0(arrayList2, null);
        }
        List m2332r1 = AbstractC1147p.m2332r1(AbstractC1147p.m2337w1(arrayList2));
        int size3 = m2332r1.size();
        for (int i10 = 0; i10 < size3; i10++) {
            AbstractC1686Y abstractC1686Y = (AbstractC1686Y) m2332r1.get(i10);
            abstractC1686Y.getClass();
            ViewGroup viewGroup = this.f6003a;
            AbstractC5444k.m9028h(viewGroup, "container");
            if (!abstractC1686Y.f5951a) {
                abstractC1686Y.mo3702c(viewGroup);
            }
            abstractC1686Y.f5951a = true;
        }
    }

    /* renamed from: l */
    public final void m3728l() {
        ArrayList arrayList = this.f6004b;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC1687Z) obj).getClass();
        }
    }

    /* renamed from: m */
    public final void m3729m(boolean z8) {
        this.f6007e = z8;
    }
}
