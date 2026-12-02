package p038E3;

import android.os.Bundle;
import android.os.Trace;
import android.support.v4.media.session.C6062z;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p008B.AbstractC0203L;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p360p1.AbstractC10559i;
import p394t1.AbstractC10914J;
import p394t1.C10930a;
import p394t1.C10932b;
import p403u3.C11258D;
import p403u3.C11263I;
import p403u3.C11281a0;

/* renamed from: E3.N */
/* loaded from: classes3.dex */
public final class C0753N {

    /* renamed from: a */
    public final List f2628a;

    /* renamed from: b */
    public int f2629b;

    /* renamed from: c */
    public int f2630c;

    /* renamed from: d */
    public final Object f2631d;

    /* renamed from: e */
    public Object f2632e;

    /* renamed from: f */
    public final Object f2633f;

    /* renamed from: g */
    public Object f2634g;

    /* renamed from: h */
    public final Object f2635h;

    public C0753N() {
        this.f2631d = null;
        this.f2632e = null;
        this.f2633f = null;
        this.f2628a = Collections.EMPTY_LIST;
        this.f2634g = null;
        this.f2629b = 0;
        this.f2630c = 0;
        this.f2635h = Bundle.EMPTY;
    }

    /* renamed from: a */
    public void m1692a(AbstractC0762X abstractC0762X, boolean z8) {
        RecyclerView.m10729g(abstractC0762X);
        RecyclerView recyclerView = (RecyclerView) this.f2635h;
        C0764Z c0764z = recyclerView.f25352w0;
        View view = abstractC0762X.f2660a;
        if (c0764z != null) {
            C0763Y c0763y = c0764z.f2681e;
            AbstractC10914J.m17774h(view, c0763y != null ? (C10932b) c0763y.f2679e.remove(view) : null);
        }
        if (z8) {
            ArrayList arrayList = recyclerView.f25357z;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
            AbstractC0797z abstractC0797z = recyclerView.f25353x;
            if (abstractC0797z != null) {
                abstractC0797z.mo1831e(abstractC0762X);
            }
            if (recyclerView.f25338p0 != null) {
                recyclerView.f25343s.m18510Q(abstractC0762X);
            }
        }
        abstractC0762X.f2677r = null;
        abstractC0762X.f2676q = null;
        C0752M m1694c = m1694c();
        m1694c.getClass();
        int i8 = abstractC0762X.f2664e;
        ArrayList arrayList2 = m1694c.m1691a(i8).f2621a;
        if (((C0751L) m1694c.f2625a.get(i8)).f2622b <= arrayList2.size()) {
            AbstractC10108l.m16115R(view);
        } else {
            abstractC0762X.m1719l();
            arrayList2.add(abstractC0762X);
        }
    }

    /* renamed from: b */
    public int m1693b(int i8) {
        RecyclerView recyclerView = (RecyclerView) this.f2635h;
        if (i8 >= 0 && i8 < recyclerView.f25338p0.m1706b()) {
            return !recyclerView.f25338p0.f2644f ? i8 : recyclerView.f25339q.m438i(i8, 0);
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("invalid position ", i8, ". State item count is ");
        m16470x.append(recyclerView.f25338p0.m1706b());
        m16470x.append(recyclerView.m10773w());
        throw new IndexOutOfBoundsException(m16470x.toString());
    }

    /* renamed from: c */
    public C0752M m1694c() {
        if (((C0752M) this.f2634g) == null) {
            C0752M c0752m = new C0752M();
            c0752m.f2625a = new SparseArray();
            c0752m.f2626b = 0;
            c0752m.f2627c = Collections.newSetFromMap(new IdentityHashMap());
            this.f2634g = c0752m;
            m1695d();
        }
        return (C0752M) this.f2634g;
    }

    /* renamed from: d */
    public void m1695d() {
        RecyclerView recyclerView;
        AbstractC0797z abstractC0797z;
        C0752M c0752m = (C0752M) this.f2634g;
        if (c0752m == null || (abstractC0797z = (recyclerView = (RecyclerView) this.f2635h).f25353x) == null || !recyclerView.f25294D) {
            return;
        }
        c0752m.f2627c.add(abstractC0797z);
    }

    /* renamed from: e */
    public void m1696e(AbstractC0797z abstractC0797z, boolean z8) {
        C0752M c0752m = (C0752M) this.f2634g;
        if (c0752m == null) {
            return;
        }
        Set set = c0752m.f2627c;
        set.remove(abstractC0797z);
        if (set.size() != 0 || z8) {
            return;
        }
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = c0752m.f2625a;
            if (i8 >= sparseArray.size()) {
                return;
            }
            ArrayList arrayList = ((C0751L) sparseArray.get(sparseArray.keyAt(i8))).f2621a;
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                AbstractC10108l.m16115R(((AbstractC0762X) arrayList.get(i9)).f2660a);
            }
            i8++;
        }
    }

    /* renamed from: f */
    public void m1697f() {
        ArrayList arrayList = (ArrayList) this.f2633f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m1698g(size);
        }
        arrayList.clear();
        if (RecyclerView.f25284L0) {
            C0785n c0785n = ((RecyclerView) this.f2635h).f25336o0;
            int[] iArr = c0785n.f2802a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            c0785n.f2805d = 0;
        }
    }

    /* renamed from: g */
    public void m1698g(int i8) {
        ArrayList arrayList = (ArrayList) this.f2633f;
        m1692a((AbstractC0762X) arrayList.get(i8), true);
        arrayList.remove(i8);
    }

    /* renamed from: h */
    public void m1699h(View view) {
        AbstractC0762X m10724F = RecyclerView.m10724F(view);
        boolean m1716i = m10724F.m1716i();
        RecyclerView recyclerView = (RecyclerView) this.f2635h;
        if (m1716i) {
            recyclerView.removeDetachedView(view, false);
        }
        if (m10724F.m1715h()) {
            m10724F.f2672m.m1703l(m10724F);
        } else if (m10724F.m1722o()) {
            m10724F.f2668i &= -33;
        }
        m1700i(m10724F);
        if (recyclerView.f25317V == null || m10724F.m1713f()) {
            return;
        }
        recyclerView.f25317V.mo1612d(m10724F);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0094, code lost:
    
        r6 = r6 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1700i(AbstractC0762X abstractC0762X) {
        boolean z8;
        boolean z9;
        boolean m1715h = abstractC0762X.m1715h();
        RecyclerView recyclerView = (RecyclerView) this.f2635h;
        boolean z10 = true;
        View view = abstractC0762X.f2660a;
        if (m1715h || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(abstractC0762X.m1715h());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.m10773w());
            throw new IllegalArgumentException(sb.toString());
        }
        if (abstractC0762X.m1716i()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC0762X + recyclerView.m10773w());
        }
        if (abstractC0762X.m1721n()) {
            throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.m10773w());
        }
        if ((abstractC0762X.f2668i & 16) == 0) {
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            if (view.hasTransientState()) {
                z8 = true;
                if (abstractC0762X.m1713f()) {
                    if (this.f2630c <= 0 || (abstractC0762X.f2668i & 526) != 0) {
                        z9 = false;
                    } else {
                        ArrayList arrayList = (ArrayList) this.f2633f;
                        int size = arrayList.size();
                        if (size >= this.f2630c && size > 0) {
                            m1698g(0);
                            size--;
                        }
                        if (RecyclerView.f25284L0 && size > 0) {
                            C0785n c0785n = recyclerView.f25336o0;
                            int i8 = abstractC0762X.f2662c;
                            if (c0785n.f2802a != null) {
                                int i9 = c0785n.f2805d * 2;
                                for (int i10 = 0; i10 < i9; i10 += 2) {
                                    if (c0785n.f2802a[i10] == i8) {
                                        break;
                                    }
                                }
                            }
                            int i11 = size - 1;
                            loop1: while (i11 >= 0) {
                                int i12 = ((AbstractC0762X) arrayList.get(i11)).f2662c;
                                C0785n c0785n2 = recyclerView.f25336o0;
                                if (c0785n2.f2802a == null) {
                                    break;
                                }
                                int i13 = c0785n2.f2805d * 2;
                                for (int i14 = 0; i14 < i13; i14 += 2) {
                                    if (c0785n2.f2802a[i14] == i12) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i11 + 1;
                        }
                        arrayList.add(size, abstractC0762X);
                        z9 = true;
                    }
                    if (!z9) {
                        m1692a(abstractC0762X, true);
                        r2 = z9;
                        recyclerView.f25343s.m18510Q(abstractC0762X);
                        if (r2 || z10 || !z8) {
                            return;
                        }
                        AbstractC10108l.m16115R(view);
                        abstractC0762X.f2677r = null;
                        abstractC0762X.f2676q = null;
                        return;
                    }
                    r2 = z9;
                }
                z10 = false;
                recyclerView.f25343s.m18510Q(abstractC0762X);
                if (r2) {
                    return;
                } else {
                    return;
                }
            }
        }
        z8 = false;
        if (abstractC0762X.m1713f()) {
        }
        z10 = false;
        recyclerView.f25343s.m18510Q(abstractC0762X);
        if (r2) {
        }
    }

    /* renamed from: j */
    public void m1701j(View view) {
        AbstractC0744E abstractC0744E;
        AbstractC0762X m10724F = RecyclerView.m10724F(view);
        boolean z8 = (m10724F.f2668i & 12) != 0;
        RecyclerView recyclerView = (RecyclerView) this.f2635h;
        if (!z8 && m10724F.m1717j() && (abstractC0744E = recyclerView.f25317V) != null) {
            C0780i c0780i = (C0780i) abstractC0744E;
            if (m10724F.m1710c().isEmpty() && c0780i.f2756g && !m10724F.m1712e()) {
                if (((ArrayList) this.f2632e) == null) {
                    this.f2632e = new ArrayList();
                }
                m10724F.f2672m = this;
                m10724F.f2673n = true;
                ((ArrayList) this.f2632e).add(m10724F);
                return;
            }
        }
        if (!m10724F.m1712e() || m10724F.m1714g()) {
            m10724F.f2672m = this;
            m10724F.f2673n = false;
            ((ArrayList) this.f2631d).add(m10724F);
        } else {
            recyclerView.f25353x.getClass();
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.m10773w());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0377, code lost:
    
        if (r11.m1712e() == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x03a2, code lost:
    
        if ((r14 + r12) >= r27) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0482 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC0762X m1702k(int i8, long j8) {
        AbstractC0762X abstractC0762X;
        boolean z8;
        long j9;
        long j10;
        long j11;
        boolean z9;
        boolean z10;
        long j12;
        AccessibilityManager accessibilityManager;
        boolean z11;
        ViewGroup.LayoutParams layoutParams;
        C0748I c0748i;
        int i9;
        RecyclerView m10723B;
        View view;
        int m1745S;
        boolean z12;
        int size;
        RecyclerView recyclerView = (RecyclerView) this.f2635h;
        C0758T c0758t = recyclerView.f25338p0;
        if (i8 < 0 || i8 >= c0758t.m1706b()) {
            StringBuilder m517r = AbstractC0203L.m517r(i8, i8, "Invalid item position ", "(", "). Item count:");
            m517r.append(c0758t.m1706b());
            m517r.append(recyclerView.m10773w());
            throw new IndexOutOfBoundsException(m517r.toString());
        }
        if (c0758t.f2644f) {
            ArrayList arrayList = (ArrayList) this.f2632e;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i10 = 0; i10 < size; i10++) {
                    abstractC0762X = (AbstractC0762X) ((ArrayList) this.f2632e).get(i10);
                    if (!abstractC0762X.m1722o() && abstractC0762X.m1709b() == i8) {
                        abstractC0762X.m1708a(32);
                        break;
                    }
                }
                recyclerView.f25353x.getClass();
            }
            abstractC0762X = null;
            if (abstractC0762X != null) {
                z8 = true;
                if (abstractC0762X == null) {
                    ArrayList arrayList2 = (ArrayList) this.f2631d;
                    int size2 = arrayList2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        AbstractC0762X abstractC0762X2 = (AbstractC0762X) arrayList2.get(i11);
                        if (!abstractC0762X2.m1722o() && abstractC0762X2.m1709b() == i8 && !abstractC0762X2.m1712e() && (c0758t.f2644f || !abstractC0762X2.m1714g())) {
                            abstractC0762X2.m1708a(32);
                            abstractC0762X = abstractC0762X2;
                            break;
                        }
                    }
                    ArrayList arrayList3 = (ArrayList) recyclerView.f25341r.f24123p;
                    int size3 = arrayList3.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size3) {
                            view = null;
                            break;
                        }
                        view = (View) arrayList3.get(i12);
                        AbstractC0762X m10724F = RecyclerView.m10724F(view);
                        if (m10724F.m1709b() == i8 && !m10724F.m1712e() && !m10724F.m1714g()) {
                            break;
                        }
                        i12++;
                    }
                    if (view != null) {
                        AbstractC0762X m10724F2 = RecyclerView.m10724F(view);
                        C6062z c6062z = recyclerView.f25341r;
                        int indexOfChild = ((C0796y) c6062z.f24121n).f2857a.indexOfChild(view);
                        if (indexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                        }
                        C0767b c0767b = (C0767b) c6062z.f24122o;
                        if (!c0767b.m1748V(indexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                        c0767b.m1744R(indexOfChild);
                        c6062z.m10094d0(view);
                        C6062z c6062z2 = recyclerView.f25341r;
                        int indexOfChild2 = ((C0796y) c6062z2.f24121n).f2857a.indexOfChild(view);
                        if (indexOfChild2 != -1) {
                            C0767b c0767b2 = (C0767b) c6062z2.f24122o;
                            if (!c0767b2.m1748V(indexOfChild2)) {
                                m1745S = indexOfChild2 - c0767b2.m1745S(indexOfChild2);
                                if (m1745S != -1) {
                                    throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + m10724F2 + recyclerView.m10773w());
                                }
                                recyclerView.f25341r.m10111z(m1745S);
                                m1701j(view);
                                m10724F2.m1708a(8224);
                                abstractC0762X = m10724F2;
                            }
                        }
                        m1745S = -1;
                        if (m1745S != -1) {
                        }
                    } else {
                        ArrayList arrayList4 = (ArrayList) this.f2633f;
                        int size4 = arrayList4.size();
                        for (int i13 = 0; i13 < size4; i13++) {
                            AbstractC0762X abstractC0762X3 = (AbstractC0762X) arrayList4.get(i13);
                            if (!abstractC0762X3.m1712e() && abstractC0762X3.m1709b() == i8) {
                                View view2 = abstractC0762X3.f2660a;
                                if (view2.getParent() == null || view2.getParent() == abstractC0762X3.f2676q) {
                                    arrayList4.remove(i13);
                                    abstractC0762X = abstractC0762X3;
                                    break;
                                }
                            }
                        }
                        abstractC0762X = null;
                    }
                    if (abstractC0762X != null) {
                        if (abstractC0762X.m1714g()) {
                            z12 = c0758t.f2644f;
                        } else {
                            int i14 = abstractC0762X.f2662c;
                            if (i14 < 0 || i14 >= recyclerView.f25353x.mo1827a()) {
                                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC0762X + recyclerView.m10773w());
                            }
                            if (c0758t.f2644f || recyclerView.f25353x.mo1828b(abstractC0762X.f2662c) == abstractC0762X.f2664e) {
                                recyclerView.f25353x.getClass();
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        }
                        if (z12) {
                            z8 = true;
                        } else {
                            abstractC0762X.m1708a(4);
                            if (abstractC0762X.m1715h()) {
                                recyclerView.removeDetachedView(abstractC0762X.f2660a, false);
                                abstractC0762X.f2672m.m1703l(abstractC0762X);
                            } else if (abstractC0762X.m1722o()) {
                                abstractC0762X.f2668i &= -33;
                            }
                            m1700i(abstractC0762X);
                            abstractC0762X = null;
                        }
                    }
                }
                if (abstractC0762X != null) {
                    int m438i = recyclerView.f25339q.m438i(i8, 0);
                    if (m438i >= 0) {
                        j10 = 3;
                        if (m438i < recyclerView.f25353x.mo1827a()) {
                            int mo1828b = recyclerView.f25353x.mo1828b(m438i);
                            recyclerView.f25353x.getClass();
                            if (abstractC0762X == null) {
                                C0751L c0751l = (C0751L) m1694c().f2625a.get(mo1828b);
                                if (c0751l != null) {
                                    ArrayList arrayList5 = c0751l.f2621a;
                                    if (!arrayList5.isEmpty()) {
                                        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                                            AbstractC0762X abstractC0762X4 = (AbstractC0762X) arrayList5.get(size5);
                                            j11 = 4;
                                            View view3 = abstractC0762X4.f2660a;
                                            if (!((view3.getParent() == null || view3.getParent() == abstractC0762X4.f2676q) ? false : true)) {
                                                abstractC0762X = (AbstractC0762X) arrayList5.remove(size5);
                                                break;
                                            }
                                        }
                                    }
                                }
                                j11 = 4;
                                abstractC0762X = null;
                                if (abstractC0762X != null) {
                                    abstractC0762X.m1719l();
                                    int[] iArr = RecyclerView.f25281I0;
                                }
                            } else {
                                j11 = 4;
                            }
                            if (abstractC0762X == null) {
                                long nanoTime = recyclerView.getNanoTime();
                                if (j8 != Long.MAX_VALUE) {
                                    long j13 = ((C0752M) this.f2634g).m1691a(mo1828b).f2623c;
                                    if (!(j13 == 0 || j13 + nanoTime < j8)) {
                                        return null;
                                    }
                                }
                                AbstractC0797z abstractC0797z = recyclerView.f25353x;
                                abstractC0797z.getClass();
                                try {
                                    int i15 = AbstractC10559i.f44735a;
                                    Trace.beginSection("RV CreateView");
                                    abstractC0762X = abstractC0797z.mo1830d(recyclerView, mo1828b);
                                    View view4 = abstractC0762X.f2660a;
                                    if (view4.getParent() != null) {
                                        throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                                    }
                                    abstractC0762X.f2664e = mo1828b;
                                    Trace.endSection();
                                    if (RecyclerView.f25284L0 && (m10723B = RecyclerView.m10723B(view4)) != null) {
                                        abstractC0762X.f2661b = new WeakReference(m10723B);
                                    }
                                    j9 = 0;
                                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                                    C0751L m1691a = ((C0752M) this.f2634g).m1691a(mo1828b);
                                    long j14 = m1691a.f2623c;
                                    if (j14 != 0) {
                                        nanoTime2 = (nanoTime2 / j11) + ((j14 / j11) * 3);
                                    }
                                    m1691a.f2623c = nanoTime2;
                                } finally {
                                    int i16 = AbstractC10559i.f44735a;
                                    Trace.endSection();
                                }
                            } else {
                                j9 = 0;
                            }
                        }
                    }
                    StringBuilder m517r2 = AbstractC0203L.m517r(i8, m438i, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                    m517r2.append(c0758t.m1706b());
                    m517r2.append(recyclerView.m10773w());
                    throw new IndexOutOfBoundsException(m517r2.toString());
                }
                j9 = 0;
                j10 = 3;
                j11 = 4;
                if (z8 && !c0758t.f2644f) {
                    i9 = abstractC0762X.f2668i;
                    if ((i9 & 8192) == 0) {
                        abstractC0762X.f2668i = i9 & (-8193);
                        if (c0758t.f2647i) {
                            AbstractC0744E.m1609b(abstractC0762X);
                            AbstractC0744E abstractC0744E = recyclerView.f25317V;
                            abstractC0762X.m1710c();
                            abstractC0744E.getClass();
                            C0743D c0743d = new C0743D();
                            c0743d.m1608e(abstractC0762X);
                            recyclerView.m10745Q(abstractC0762X, c0743d);
                        }
                    }
                }
                z9 = c0758t.f2644f;
                View view5 = abstractC0762X.f2660a;
                if (z9 || !abstractC0762X.m1711d()) {
                    if (abstractC0762X.m1711d()) {
                        if (!((abstractC0762X.f2668i & 2) != 0)) {
                        }
                    }
                    int m438i2 = recyclerView.f25339q.m438i(i8, 0);
                    abstractC0762X.f2677r = null;
                    abstractC0762X.f2676q = recyclerView;
                    int i17 = abstractC0762X.f2664e;
                    long nanoTime3 = recyclerView.getNanoTime();
                    if (j8 != Long.MAX_VALUE) {
                        long j15 = ((C0752M) this.f2634g).m1691a(i17).f2624d;
                        if (j15 != j9) {
                        }
                    }
                    AbstractC0797z abstractC0797z2 = recyclerView.f25353x;
                    abstractC0797z2.getClass();
                    z10 = abstractC0762X.f2677r != null;
                    if (z10) {
                        abstractC0762X.f2662c = m438i2;
                        abstractC0762X.f2668i = (abstractC0762X.f2668i & (-520)) | 1;
                        int i18 = AbstractC10559i.f44735a;
                        Trace.beginSection("RV OnBindView");
                    }
                    abstractC0762X.f2677r = abstractC0797z2;
                    abstractC0762X.m1710c();
                    abstractC0797z2.mo1829c(abstractC0762X, m438i2);
                    if (z10) {
                        ArrayList arrayList6 = abstractC0762X.f2669j;
                        if (arrayList6 != null) {
                            arrayList6.clear();
                        }
                        abstractC0762X.f2668i &= -1025;
                        ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
                        if (layoutParams2 instanceof C0748I) {
                            ((C0748I) layoutParams2).f2619c = true;
                        }
                    }
                    long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                    C0751L m1691a2 = ((C0752M) this.f2634g).m1691a(abstractC0762X.f2664e);
                    j12 = m1691a2.f2624d;
                    if (j12 != j9) {
                        nanoTime4 = (nanoTime4 / j11) + ((j12 / j11) * j10);
                    }
                    m1691a2.f2624d = nanoTime4;
                    accessibilityManager = recyclerView.f25307L;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                        if (view5.getImportantForAccessibility() == 0) {
                            view5.setImportantForAccessibility(1);
                        }
                        C0764Z c0764z = recyclerView.f25352w0;
                        if (c0764z != null) {
                            C0763Y c0763y = c0764z.f2681e;
                            if (c0763y != null) {
                                c0763y.getClass();
                                View.AccessibilityDelegate m17768b = AbstractC10914J.m17768b(view5);
                                C10932b c10932b = m17768b != null ? m17768b instanceof C10930a ? ((C10930a) m17768b).f46538a : new C10932b(m17768b) : null;
                                if (c10932b != null && c10932b != c0763y) {
                                    c0763y.f2679e.put(view5, c10932b);
                                }
                            }
                            AbstractC10914J.m17774h(view5, c0763y);
                        }
                    }
                    if (c0758t.f2644f) {
                        abstractC0762X.f2665f = i8;
                    }
                    z11 = true;
                    layoutParams = view5.getLayoutParams();
                    if (layoutParams == null) {
                        c0748i = (C0748I) recyclerView.generateDefaultLayoutParams();
                        view5.setLayoutParams(c0748i);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        c0748i = (C0748I) layoutParams;
                    } else {
                        c0748i = (C0748I) recyclerView.generateLayoutParams(layoutParams);
                        view5.setLayoutParams(c0748i);
                    }
                    c0748i.f2617a = abstractC0762X;
                    c0748i.f2620d = !z8 && z11;
                    return abstractC0762X;
                }
                abstractC0762X.f2665f = i8;
                z11 = false;
                layoutParams = view5.getLayoutParams();
                if (layoutParams == null) {
                }
                c0748i.f2617a = abstractC0762X;
                c0748i.f2620d = !z8 && z11;
                return abstractC0762X;
            }
        } else {
            abstractC0762X = null;
        }
        z8 = false;
        if (abstractC0762X == null) {
        }
        if (abstractC0762X != null) {
        }
        if (z8) {
            i9 = abstractC0762X.f2668i;
            if ((i9 & 8192) == 0) {
            }
        }
        z9 = c0758t.f2644f;
        View view52 = abstractC0762X.f2660a;
        if (z9) {
        }
        if (abstractC0762X.m1711d()) {
        }
        int m438i22 = recyclerView.f25339q.m438i(i8, 0);
        abstractC0762X.f2677r = null;
        abstractC0762X.f2676q = recyclerView;
        int i172 = abstractC0762X.f2664e;
        long nanoTime32 = recyclerView.getNanoTime();
        if (j8 != Long.MAX_VALUE) {
        }
        AbstractC0797z abstractC0797z22 = recyclerView.f25353x;
        abstractC0797z22.getClass();
        if (abstractC0762X.f2677r != null) {
        }
        if (z10) {
        }
        abstractC0762X.f2677r = abstractC0797z22;
        abstractC0762X.m1710c();
        abstractC0797z22.mo1829c(abstractC0762X, m438i22);
        if (z10) {
        }
        long nanoTime42 = recyclerView.getNanoTime() - nanoTime32;
        C0751L m1691a22 = ((C0752M) this.f2634g).m1691a(abstractC0762X.f2664e);
        j12 = m1691a22.f2624d;
        if (j12 != j9) {
        }
        m1691a22.f2624d = nanoTime42;
        accessibilityManager = recyclerView.f25307L;
        if (accessibilityManager == null && accessibilityManager.isEnabled()) {
        }
        if (c0758t.f2644f) {
        }
        z11 = true;
        layoutParams = view52.getLayoutParams();
        if (layoutParams == null) {
        }
        c0748i.f2617a = abstractC0762X;
        c0748i.f2620d = !z8 && z11;
        return abstractC0762X;
    }

    /* renamed from: l */
    public void m1703l(AbstractC0762X abstractC0762X) {
        if (abstractC0762X.f2673n) {
            ((ArrayList) this.f2632e).remove(abstractC0762X);
        } else {
            ((ArrayList) this.f2631d).remove(abstractC0762X);
        }
        abstractC0762X.f2672m = null;
        abstractC0762X.f2673n = false;
        abstractC0762X.f2668i &= -33;
    }

    /* renamed from: m */
    public void m1704m() {
        AbstractC0747H abstractC0747H = ((RecyclerView) this.f2635h).f25355y;
        this.f2630c = this.f2629b + (abstractC0747H != null ? abstractC0747H.f2611i : 0);
        ArrayList arrayList = (ArrayList) this.f2633f;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f2630c; size--) {
            m1698g(size);
        }
    }

    public C0753N(C11258D c11258d, C11281a0 c11281a0, C11263I c11263i, List list, CharSequence charSequence, int i8, int i9, Bundle bundle) {
        this.f2631d = c11258d;
        this.f2632e = c11281a0;
        this.f2633f = c11263i;
        list.getClass();
        this.f2628a = list;
        this.f2634g = charSequence;
        this.f2629b = i8;
        this.f2630c = i9;
        this.f2635h = bundle == null ? Bundle.EMPTY : bundle;
    }

    public C0753N(C0753N c0753n) {
        this.f2631d = (C11258D) c0753n.f2631d;
        this.f2632e = (C11281a0) c0753n.f2632e;
        this.f2633f = (C11263I) c0753n.f2633f;
        this.f2628a = c0753n.f2628a;
        this.f2634g = (CharSequence) c0753n.f2634g;
        this.f2629b = c0753n.f2629b;
        this.f2630c = c0753n.f2630c;
        this.f2635h = (Bundle) c0753n.f2635h;
    }

    public C0753N(RecyclerView recyclerView) {
        this.f2635h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f2631d = arrayList;
        this.f2632e = null;
        this.f2633f = new ArrayList();
        this.f2628a = Collections.unmodifiableList(arrayList);
        this.f2629b = 2;
        this.f2630c = 2;
    }
}
