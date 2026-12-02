package p125O4;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p302i7.C8383e;
import p304j$.util.Map;
import p310j4.C8937g;
import p322k7.C9528m0;
import p340m7.AbstractC10217o;
import p357o7.C10363e;
import p395t2.C10978a;
import p395t2.C10979b;
import p395t2.C10989l;

/* renamed from: O4.w0 */
/* loaded from: classes.dex */
public final class C3459w0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12485q;

    /* renamed from: r */
    public /* synthetic */ Object f12486r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3459w0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3459w0 c3459w0 = new C3459w0(2, interfaceC2717d);
        c3459w0.f12486r = obj;
        return c3459w0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        LinkedHashMap m2235n0;
        C10989l c10989l;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12485q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f12486r;
            C10363e c10363e = AbstractC7655P.f31475a;
            C8383e c8383e = AbstractC10217o.f43607a;
            C3455v0 c3455v0 = new C3455v0(2, null);
            this.f12486r = interfaceC7631D;
            this.f12485q = 1;
            obj = AbstractC7635F.m13216H(c8383e, c3455v0, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        try {
            m2235n0 = AbstractC1125G.m2235n0((Map) obj);
            c10989l = C3467y0.f12562x;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (c10989l == null) {
            AbstractC5444k.m9032l("manager");
            throw null;
        }
        C10978a c10978a = c10989l.f46700b;
        c10978a.m17909b();
        C8937g c8937g = new C8937g(c10978a.m17910c(C10978a.m17907g(new int[0]), null), 1);
        Cursor cursor = (Cursor) c8937g.f37462n;
        while (cursor.moveToPosition(cursor.getPosition() + 1)) {
            try {
                C10979b m17905e = C10978a.m17905e(cursor);
                Map.EL.putIfAbsent(m2235n0, m17905e.f46637a.f46720m, m17905e);
            } finally {
            }
        }
        c8937g.close();
        Collection<C10979b> values = m2235n0.values();
        ArrayList arrayList = new ArrayList();
        for (C10979b c10979b : values) {
            C3467y0 c3467y0 = C3467y0.f12539a;
            AbstractC5444k.m9025e(c10979b);
            C3467y0.m6254a(c10979b);
            C3374e0 m6256c = C3467y0.m6256c(c10979b);
            if (m6256c != null) {
                arrayList.add(m6256c);
            }
        }
        m7903z = AbstractC1147p.m2324j1(arrayList, new C3364c0(1));
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Episode download index query failed", m1988a);
        }
        C9528m0 c9528m0 = C3467y0.f12542d;
        Object value = c9528m0.getValue();
        if (m7903z instanceof C0913l) {
            m7903z = value;
        }
        List list = (List) m7903z;
        c9528m0.m15772i(list);
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((C3374e0) it.next()).m6063h() == EnumC3399j0.f12288n) {
                    C7636F0 c7636f0 = C3467y0.f12557s;
                    if (c7636f0 == null || !c7636f0.mo13202b()) {
                        C3467y0.f12557s = AbstractC7635F.m13243x(C3467y0.f12541c, null, null, new C3463x0(), 3);
                    }
                    return C0900B.f3255a;
                }
            }
        }
        C7636F0 c7636f02 = C3467y0.f12557s;
        if (c7636f02 != null) {
            c7636f02.mo13203c(null);
        }
        C3467y0.f12557s = null;
        return C0900B.f3255a;
    }
}
