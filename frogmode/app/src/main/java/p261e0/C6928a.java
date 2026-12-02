package p261e0;

import java.io.Serializable;
import java.util.ArrayList;
import p004A3.C0151y;
import p035E.C0694m0;
import p041E6.InterfaceC0906e;
import p162T.C4364h;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p186V6.InterfaceC5047h;
import p186V6.InterfaceC5048i;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5165v;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;

/* renamed from: e0.a */
/* loaded from: classes.dex */
public final class C6928a implements InterfaceC5044e, InterfaceC5045f, InterfaceC5046g, InterfaceC5047h, InterfaceC5048i, InterfaceC0906e {

    /* renamed from: m */
    public final int f27761m;

    /* renamed from: n */
    public final boolean f27762n;

    /* renamed from: o */
    public Object f27763o;

    /* renamed from: p */
    public C5154p0 f27764p;

    /* renamed from: q */
    public ArrayList f27765q;

    public C6928a(Object obj, boolean z8, int i8) {
        this.f27761m = i8;
        this.f27762n = z8;
        this.f27763o = obj;
    }

    @Override // p186V6.InterfaceC5047h
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo8180b(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        return m12220h(obj, obj2, obj3, (C5155q) obj4, ((Number) serializable).intValue());
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ Object mo360e(Object obj, Object obj2, Object obj3) {
        return m12218f(obj, (C5155q) obj2, ((Number) obj3).intValue());
    }

    /* renamed from: f */
    public final Object m12218f(Object obj, C5155q c5155q, int i8) {
        c5155q.m8509a0(this.f27761m);
        m12221j(c5155q);
        int m12223a = c5155q.m8520g(this) ? AbstractC6929b.m12223a(2, 1) : AbstractC6929b.m12223a(1, 1);
        Object obj2 = this.f27763o;
        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        AbstractC5433A.m9010d(3, obj2);
        Object mo360e = ((InterfaceC5045f) obj2).mo360e(obj, c5155q, Integer.valueOf(m12223a | i8));
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0151y(this, obj, i8);
        }
        return mo360e;
    }

    /* renamed from: g */
    public final Object m12219g(Object obj, Object obj2, C5155q c5155q, int i8) {
        c5155q.m8509a0(this.f27761m);
        m12221j(c5155q);
        int m12223a = c5155q.m8520g(this) ? AbstractC6929b.m12223a(2, 2) : AbstractC6929b.m12223a(1, 2);
        Object obj3 = this.f27763o;
        AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        AbstractC5433A.m9010d(4, obj3);
        Object mo358l = ((InterfaceC5046g) obj3).mo358l(obj, obj2, c5155q, Integer.valueOf(m12223a | i8));
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0694m0(this, obj, obj2, i8);
        }
        return mo358l;
    }

    /* renamed from: h */
    public final Object m12220h(Object obj, Object obj2, Object obj3, C5155q c5155q, int i8) {
        c5155q.m8509a0(this.f27761m);
        m12221j(c5155q);
        int m12223a = c5155q.m8520g(this) ? AbstractC6929b.m12223a(2, 3) : AbstractC6929b.m12223a(1, 3);
        Object obj4 = this.f27763o;
        AbstractC5444k.m9026f(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        AbstractC5433A.m9010d(5, obj4);
        Object mo8180b = ((InterfaceC5047h) obj4).mo8180b(obj, obj2, obj3, c5155q, Integer.valueOf(m12223a | i8));
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4364h(this, obj, obj2, obj3, i8);
        }
        return mo8180b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        int intValue = ((Number) obj2).intValue();
        c5155q.m8509a0(this.f27761m);
        m12221j(c5155q);
        int m12223a = intValue | (c5155q.m8520g(this) ? AbstractC6929b.m12223a(2, 0) : AbstractC6929b.m12223a(1, 0));
        Object obj3 = this.f27763o;
        AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        AbstractC5433A.m9010d(2, obj3);
        Object mo3i = ((InterfaceC5044e) obj3).mo3i(c5155q, Integer.valueOf(m12223a));
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            AbstractC5433A.m9010d(2, this);
            m8541v.f20721d = this;
        }
        return mo3i;
    }

    /* renamed from: j */
    public final void m12221j(C5155q c5155q) {
        C5154p0 m8484B;
        if (!this.f27762n || (m8484B = c5155q.m8484B()) == null) {
            return;
        }
        c5155q.getClass();
        m8484B.f20718a |= 1;
        if (AbstractC6929b.m12225c(this.f27764p, m8484B)) {
            this.f27764p = m8484B;
            return;
        }
        ArrayList arrayList = this.f27765q;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f27765q = arrayList2;
            arrayList2.add(m8484B);
            return;
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (AbstractC6929b.m12225c((C5154p0) arrayList.get(i8), m8484B)) {
                arrayList.set(i8, m8484B);
                return;
            }
        }
        arrayList.add(m8484B);
    }

    /* renamed from: k */
    public final void m12222k(InterfaceC0906e interfaceC0906e) {
        if (AbstractC5444k.m9023c(this.f27763o, interfaceC0906e)) {
            return;
        }
        boolean z8 = this.f27763o == null;
        this.f27763o = interfaceC0906e;
        if (z8 || !this.f27762n) {
            return;
        }
        C5154p0 c5154p0 = this.f27764p;
        if (c5154p0 != null) {
            C5165v c5165v = c5154p0.f20719b;
            if (c5165v != null) {
                c5165v.m8622p(c5154p0, null);
            }
            this.f27764p = null;
        }
        ArrayList arrayList = this.f27765q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                C5154p0 c5154p02 = (C5154p0) arrayList.get(i8);
                C5165v c5165v2 = c5154p02.f20719b;
                if (c5165v2 != null) {
                    c5165v2.m8622p(c5154p02, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        return m12219g(obj, obj2, (C5155q) obj3, ((Number) obj4).intValue());
    }
}
