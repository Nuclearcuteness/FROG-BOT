package p011B2;

import android.os.Bundle;
import android.os.Parcel;
import android.support.v4.media.session.C6062z;
import android.util.SparseBooleanArray;
import com.google.android.gms.internal.cast.AbstractC6753u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import p040E5.C0872H;
import p050F6.AbstractC1147p;
import p083J5.C1934f;
import p083J5.C1951w;
import p118N5.InterfaceC3191k;
import p125O4.C3274G;
import p129P.AbstractC3489c;
import p172U1.C4707q;
import p172U1.C4719w;
import p172U1.InterfaceC4717v;
import p195W6.AbstractC5444k;
import p270f2.C7147q0;
import p270f2.InterfaceC7089A;
import p270f2.InterfaceC7098J;
import p270f2.InterfaceC7099K;
import p270f2.InterfaceC7100L;
import p271f3.AbstractC7166j;
import p283g6.C7516d;
import p436y3.C12097i;

/* renamed from: B2.d */
/* loaded from: classes3.dex */
public final class C0320d implements InterfaceC3191k, InterfaceC7099K, InterfaceC7098J {

    /* renamed from: m */
    public final /* synthetic */ int f1021m;

    /* renamed from: n */
    public boolean f1022n;

    /* renamed from: o */
    public Object f1023o;

    public /* synthetic */ C0320d(int i8, boolean z8) {
        this.f1021m = i8;
    }

    /* renamed from: e */
    public static C0320d m807e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null) {
            for (int i8 = 0; i8 < parcelableArrayList.size(); i8++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i8);
                arrayList.add(bundle2 != null ? new C12097i(bundle2) : null);
            }
        }
        return new C0320d(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: A */
    public void mo808A(C4719w c4719w) {
        if (this.f1022n) {
            ((C6062z) this.f1023o).mo808A(c4719w);
        }
    }

    @Override // p270f2.InterfaceC7099K
    /* renamed from: D */
    public synchronized void mo809D() {
        if (this.f1022n) {
            ((C6062z) this.f1023o).mo809D();
        }
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: R */
    public void mo810R() {
        if (this.f1022n) {
            ((C6062z) this.f1023o).mo810R();
        }
    }

    @Override // p270f2.InterfaceC7099K
    /* renamed from: Y */
    public synchronized void mo811Y(C4719w c4719w, long j8) {
        if (this.f1022n) {
            ((C6062z) this.f1023o).mo811Y(c4719w, j8);
        }
    }

    /* renamed from: a */
    public void m812a(int i8) {
        AbstractC3489c.m6426F(!this.f1022n);
        ((SparseBooleanArray) this.f1023o).append(i8, true);
    }

    @Override // p118N5.InterfaceC3191k
    public void accept(Object obj, Object obj2) {
        C0872H c0872h = (C0872H) this.f1023o;
        c0872h.getClass();
        C1934f c1934f = (C1934f) ((C1951w) obj).m11621e();
        double d8 = c0872h.f3095u;
        boolean z8 = c0872h.f3096v;
        Parcel m9630k0 = c1934f.m9630k0();
        int i8 = AbstractC6753u.f27176a;
        m9630k0.writeInt(this.f1022n ? 1 : 0);
        m9630k0.writeDouble(d8);
        m9630k0.writeInt(z8 ? 1 : 0);
        c1934f.m9628Q1(m9630k0, 8);
        ((C7516d) obj2).m13036b(null);
    }

    /* renamed from: b */
    public void m813b(C4707q c4707q) {
        for (int i8 = 0; i8 < c4707q.f18446a.size(); i8++) {
            m812a(c4707q.m7799b(i8));
        }
    }

    /* renamed from: c */
    public void m814c(int... iArr) {
        for (int i8 : iArr) {
            m812a(i8);
        }
    }

    /* renamed from: d */
    public C4707q m815d() {
        AbstractC3489c.m6426F(!this.f1022n);
        this.f1022n = true;
        return new C4707q((SparseBooleanArray) this.f1023o);
    }

    /* renamed from: f */
    public synchronized List m816f(String str, C3274G c3274g, boolean z8) {
        Collection values;
        try {
            AbstractC5444k.m9028h(str, "id");
            if (this.f1022n) {
                ((LinkedHashMap) this.f1023o).clear();
                this.f1022n = false;
            }
            ((LinkedHashMap) this.f1023o).remove(str);
            ((LinkedHashMap) this.f1023o).put(str, c3274g);
            if (z8) {
                this.f1022n = true;
            }
            values = ((LinkedHashMap) this.f1023o).values();
            AbstractC5444k.m9027g(values, "<get-values>(...)");
        } catch (Throwable th) {
            throw th;
        }
        return AbstractC1147p.m2320f1(values);
    }

    public String toString() {
        int i8;
        switch (this.f1021m) {
            case 7:
                StringBuilder sb = new StringBuilder("MediaRouteProviderDescriptor{ routes=");
                List list = (List) this.f1023o;
                sb.append(Arrays.toString(list.toArray()));
                sb.append(", isValid=");
                int size = list.size();
                boolean z8 = false;
                while (true) {
                    if (i8 >= size) {
                        z8 = true;
                    } else {
                        C12097i c12097i = (C12097i) list.get(i8);
                        i8 = (c12097i != null && c12097i.m19323e()) ? i8 + 1 : 0;
                    }
                }
                return AbstractC7166j.m12520n(" }", sb, z8);
            default:
                return super.toString();
        }
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: u */
    public synchronized void mo817u() {
        if (this.f1022n) {
            ((C6062z) this.f1023o).mo817u();
        }
    }

    public /* synthetic */ C0320d(Object obj, boolean z8, int i8) {
        this.f1021m = i8;
        this.f1023o = obj;
        this.f1022n = z8;
    }

    public C0320d(int i8) {
        this.f1021m = i8;
        switch (i8) {
            case 5:
                this.f1023o = new SparseBooleanArray();
                break;
            default:
                this.f1023o = new LinkedHashMap();
                break;
        }
    }

    public C0320d(ArrayList arrayList, boolean z8) {
        this.f1021m = 7;
        if (arrayList.isEmpty()) {
            this.f1023o = Collections.EMPTY_LIST;
        } else {
            this.f1023o = Collections.unmodifiableList(new ArrayList(arrayList));
        }
        this.f1022n = z8;
    }

    public C0320d(InterfaceC4717v interfaceC4717v, InterfaceC7089A interfaceC7089A, InterfaceC7100L interfaceC7100L, C7147q0 c7147q0) {
        this.f1021m = 6;
        this.f1023o = new C6062z(interfaceC4717v, interfaceC7089A, interfaceC7100L, c7147q0);
    }
}
