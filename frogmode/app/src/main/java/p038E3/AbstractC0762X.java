package p038E3;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p008B.AbstractC0203L;
import p394t1.AbstractC10914J;

/* renamed from: E3.X */
/* loaded from: classes3.dex */
public abstract class AbstractC0762X {

    /* renamed from: s */
    public static final List f2659s = Collections.EMPTY_LIST;

    /* renamed from: a */
    public final View f2660a;

    /* renamed from: b */
    public WeakReference f2661b;

    /* renamed from: i */
    public int f2668i;

    /* renamed from: q */
    public RecyclerView f2676q;

    /* renamed from: r */
    public AbstractC0797z f2677r;

    /* renamed from: c */
    public int f2662c = -1;

    /* renamed from: d */
    public int f2663d = -1;

    /* renamed from: e */
    public int f2664e = -1;

    /* renamed from: f */
    public int f2665f = -1;

    /* renamed from: g */
    public AbstractC0762X f2666g = null;

    /* renamed from: h */
    public AbstractC0762X f2667h = null;

    /* renamed from: j */
    public final ArrayList f2669j = null;

    /* renamed from: k */
    public final List f2670k = null;

    /* renamed from: l */
    public int f2671l = 0;

    /* renamed from: m */
    public C0753N f2672m = null;

    /* renamed from: n */
    public boolean f2673n = false;

    /* renamed from: o */
    public int f2674o = 0;

    /* renamed from: p */
    public int f2675p = -1;

    public AbstractC0762X(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f2660a = view;
    }

    /* renamed from: a */
    public final void m1708a(int i8) {
        this.f2668i = i8 | this.f2668i;
    }

    /* renamed from: b */
    public final int m1709b() {
        int i8 = this.f2665f;
        return i8 == -1 ? this.f2662c : i8;
    }

    /* renamed from: c */
    public final List m1710c() {
        ArrayList arrayList;
        return ((this.f2668i & 1024) != 0 || (arrayList = this.f2669j) == null || arrayList.size() == 0) ? f2659s : this.f2670k;
    }

    /* renamed from: d */
    public final boolean m1711d() {
        return (this.f2668i & 1) != 0;
    }

    /* renamed from: e */
    public final boolean m1712e() {
        return (this.f2668i & 4) != 0;
    }

    /* renamed from: f */
    public final boolean m1713f() {
        if ((this.f2668i & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        return !this.f2660a.hasTransientState();
    }

    /* renamed from: g */
    public final boolean m1714g() {
        return (this.f2668i & 8) != 0;
    }

    /* renamed from: h */
    public final boolean m1715h() {
        return this.f2672m != null;
    }

    /* renamed from: i */
    public final boolean m1716i() {
        return (this.f2668i & 256) != 0;
    }

    /* renamed from: j */
    public final boolean m1717j() {
        return (this.f2668i & 2) != 0;
    }

    /* renamed from: k */
    public final void m1718k(int i8, boolean z8) {
        if (this.f2663d == -1) {
            this.f2663d = this.f2662c;
        }
        if (this.f2665f == -1) {
            this.f2665f = this.f2662c;
        }
        if (z8) {
            this.f2665f += i8;
        }
        this.f2662c += i8;
        View view = this.f2660a;
        if (view.getLayoutParams() != null) {
            ((C0748I) view.getLayoutParams()).f2619c = true;
        }
    }

    /* renamed from: l */
    public final void m1719l() {
        this.f2668i = 0;
        this.f2662c = -1;
        this.f2663d = -1;
        this.f2665f = -1;
        this.f2671l = 0;
        this.f2666g = null;
        this.f2667h = null;
        ArrayList arrayList = this.f2669j;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f2668i &= -1025;
        this.f2674o = 0;
        this.f2675p = -1;
        RecyclerView.m10729g(this);
    }

    /* renamed from: m */
    public final void m1720m(boolean z8) {
        int i8 = this.f2671l;
        int i9 = z8 ? i8 - 1 : i8 + 1;
        this.f2671l = i9;
        if (i9 < 0) {
            this.f2671l = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        }
        if (!z8 && i9 == 1) {
            this.f2668i |= 16;
        } else if (z8 && i9 == 0) {
            this.f2668i &= -17;
        }
    }

    /* renamed from: n */
    public final boolean m1721n() {
        return (this.f2668i & 128) != 0;
    }

    /* renamed from: o */
    public final boolean m1722o() {
        return (this.f2668i & 32) != 0;
    }

    public final String toString() {
        StringBuilder m518s = AbstractC0203L.m518s(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
        m518s.append(Integer.toHexString(hashCode()));
        m518s.append(" position=");
        m518s.append(this.f2662c);
        m518s.append(" id=-1, oldPos=");
        m518s.append(this.f2663d);
        m518s.append(", pLpos:");
        m518s.append(this.f2665f);
        StringBuilder sb = new StringBuilder(m518s.toString());
        if (m1715h()) {
            sb.append(" scrap ");
            sb.append(this.f2673n ? "[changeScrap]" : "[attachedScrap]");
        }
        if (m1712e()) {
            sb.append(" invalid");
        }
        if (!m1711d()) {
            sb.append(" unbound");
        }
        if ((this.f2668i & 2) != 0) {
            sb.append(" update");
        }
        if (m1714g()) {
            sb.append(" removed");
        }
        if (m1721n()) {
            sb.append(" ignored");
        }
        if (m1716i()) {
            sb.append(" tmpDetached");
        }
        if (!m1713f()) {
            sb.append(" not recyclable(" + this.f2671l + ")");
        }
        if ((this.f2668i & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 || m1712e()) {
            sb.append(" undefined adapter position");
        }
        if (this.f2660a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }
}
