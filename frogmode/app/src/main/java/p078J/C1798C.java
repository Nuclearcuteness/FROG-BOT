package p078J;

import androidx.compose.p231ui.focus.C6094b;
import java.util.List;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1148q;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p121O0.C3223k;
import p129P.AbstractC3489c;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p186V6.InterfaceC5042c;
import p188W.C5154p0;
import p188W.C5165v;
import p189W0.C5176B;
import p189W0.C5183I;
import p189W0.C5187a;
import p189W0.C5193g;
import p189W0.C5199m;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p342n0.InterfaceC10248g;

/* renamed from: J.C */
/* loaded from: classes3.dex */
public final class C1798C extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6421n;

    /* renamed from: o */
    public final /* synthetic */ C1860h0 f6422o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1798C(C1860h0 c1860h0, int i8) {
        super(1);
        this.f6421n = i8;
        this.f6422o = c1860h0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC5042c interfaceC5042c;
        C0900B c0900b;
        InterfaceC1599e1 interfaceC1599e1;
        boolean z8 = false;
        C0900B c0900b2 = null;
        C0900B c0900b3 = C0900B.f3255a;
        C1860h0 c1860h0 = this.f6422o;
        switch (this.f6421n) {
            case 0:
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) obj;
                C1825P0 m3921d = c1860h0.m3921d();
                if (m3921d != null) {
                    m3921d.f6544c = interfaceC1041r;
                }
                return c0900b3;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                c1860h0.f6658q.setValue(bool);
                return c0900b3;
            case 2:
                List list = (List) obj;
                if (c1860h0.m3921d() != null) {
                    C1825P0 m3921d2 = c1860h0.m3921d();
                    AbstractC5444k.m9025e(m3921d2);
                    list.add(m3921d2.f6542a);
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 3:
                C3625f c3625f = (C3625f) obj;
                C5183I c5183i = c1860h0.f6646e;
                C1798C c1798c = c1860h0.f6661t;
                if (c5183i != null) {
                    C5176B m5050h = c1860h0.f6645d.m5050h(AbstractC1148q.m2345h0(new C5193g(), new C5187a(c3625f, 1)));
                    c5183i.m8672a(null, m5050h);
                    c1798c.mo350c(m5050h);
                    c0900b2 = c0900b3;
                }
                if (c0900b2 == null) {
                    String str = c3625f.f13147m;
                    int length = str.length();
                    c1798c.mo350c(new C5176B(str, AbstractC3489c.m6471m(length, length), 4));
                }
                return Boolean.TRUE;
            case 4:
                int i8 = ((C5199m) obj).f20939a;
                C1854e0 c1854e0 = c1860h0.f6659r;
                c1854e0.getClass();
                if (i8 == 7) {
                    interfaceC5042c = c1854e0.m3915a().f6624a;
                } else {
                    if (i8 == 2) {
                        c1854e0.m3915a();
                    } else if (i8 == 6) {
                        c1854e0.m3915a();
                    } else if (i8 == 5) {
                        c1854e0.m3915a();
                    } else if (i8 == 3) {
                        interfaceC5042c = c1854e0.m3915a().f6625b;
                    } else if (i8 == 4) {
                        c1854e0.m3915a();
                    } else if (i8 != 1 && i8 != 0) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                    interfaceC5042c = null;
                }
                if (interfaceC5042c != null) {
                    interfaceC5042c.mo350c(c1854e0);
                    c0900b = c0900b3;
                } else {
                    c0900b = null;
                }
                if (c0900b == null) {
                    if (i8 == 6) {
                        InterfaceC10248g interfaceC10248g = c1854e0.f6621c;
                        if (interfaceC10248g == null) {
                            AbstractC5444k.m9032l("focusManager");
                            throw null;
                        }
                        ((C6094b) interfaceC10248g).m10262d(1);
                    } else if (i8 == 5) {
                        InterfaceC10248g interfaceC10248g2 = c1854e0.f6621c;
                        if (interfaceC10248g2 == null) {
                            AbstractC5444k.m9032l("focusManager");
                            throw null;
                        }
                        ((C6094b) interfaceC10248g2).m10262d(2);
                    } else if (i8 == 7 && (interfaceC1599e1 = c1854e0.f6619a) != null) {
                        ((C1655x0) interfaceC1599e1).m3563a();
                    }
                }
                return c0900b3;
            default:
                C5176B c5176b = (C5176B) obj;
                String str2 = c5176b.f20867a.f13147m;
                C3625f c3625f2 = c1860h0.f6651j;
                if (!AbstractC5444k.m9023c(str2, c3625f2 != null ? c3625f2.f13147m : null)) {
                    c1860h0.f6652k.setValue(EnumC1837W.f6573m);
                }
                long j8 = C3616L.f13119b;
                c1860h0.m3923f(j8);
                c1860h0.m3922e(j8);
                c1860h0.f6660s.mo350c(c5176b);
                C5154p0 c5154p0 = c1860h0.f6643b;
                C5165v c5165v = c5154p0.f20719b;
                if (c5165v != null) {
                    c5165v.m8622p(c5154p0, null);
                }
                return c0900b3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1798C(C1860h0 c1860h0, C3223k c3223k) {
        super(1);
        this.f6421n = 3;
        this.f6422o = c1860h0;
    }
}
