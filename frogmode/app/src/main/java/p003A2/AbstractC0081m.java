package p003A2;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p225a2.InterfaceC5874I;
import p288h2.C7557r;
import p335m2.C10131l;
import p335m2.C10132m;

/* renamed from: A2.m */
/* loaded from: classes3.dex */
public abstract class AbstractC0081m extends AbstractC0057a {

    /* renamed from: t */
    public final HashMap f286t = new HashMap();

    /* renamed from: u */
    public Handler f287u;

    /* renamed from: v */
    public InterfaceC5874I f288v;

    /* renamed from: B */
    public abstract void mo60B(Object obj, AbstractC0057a abstractC0057a, AbstractC4706p0 abstractC4706p0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [A2.I, A2.j] */
    /* renamed from: C */
    public final void m283C(final Object obj, AbstractC0057a abstractC0057a) {
        HashMap hashMap = this.f286t;
        AbstractC3489c.m6489z(!hashMap.containsKey(obj));
        ?? r12 = new InterfaceC0040I() { // from class: A2.j
            @Override // p003A2.InterfaceC0040I
            /* renamed from: a */
            public final void mo86a(AbstractC0057a abstractC0057a2, AbstractC4706p0 abstractC4706p0) {
                AbstractC0081m.this.mo60B(obj, abstractC0057a2, abstractC4706p0);
            }
        };
        C0077k c0077k = new C0077k(this, obj);
        hashMap.put(obj, new C0079l(abstractC0057a, r12, c0077k));
        Handler handler = this.f287u;
        handler.getClass();
        abstractC0057a.getClass();
        C0047P c0047p = abstractC0057a.f136o;
        c0047p.getClass();
        C0046O c0046o = new C0046O();
        c0046o.f102a = handler;
        c0046o.f103b = c0077k;
        ((CopyOnWriteArrayList) c0047p.f107p).add(c0046o);
        Handler handler2 = this.f287u;
        handler2.getClass();
        C10132m c10132m = abstractC0057a.f137p;
        c10132m.getClass();
        C10131l c10131l = new C10131l();
        c10131l.f43381a = handler2;
        c10131l.f43382b = c0077k;
        c10132m.f43385c.add(c10131l);
        InterfaceC5874I interfaceC5874I = this.f288v;
        C7557r c7557r = this.f140s;
        AbstractC3489c.m6427G(c7557r);
        abstractC0057a.m169m(r12, interfaceC5874I, c7557r);
        if (this.f135n.isEmpty()) {
            abstractC0057a.m165d(r12);
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: e */
    public final void mo166e() {
        for (C0079l c0079l : this.f286t.values()) {
            c0079l.f280a.m165d(c0079l.f281b);
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: g */
    public final void mo168g() {
        for (C0079l c0079l : this.f286t.values()) {
            c0079l.f280a.m167f(c0079l.f281b);
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: l */
    public void mo162l() {
        Iterator it = this.f286t.values().iterator();
        while (it.hasNext()) {
            ((C0079l) it.next()).f280a.mo162l();
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: t */
    public void mo53t() {
        HashMap hashMap = this.f286t;
        for (C0079l c0079l : hashMap.values()) {
            c0079l.f280a.m171s(c0079l.f281b);
            C0077k c0077k = c0079l.f282c;
            AbstractC0057a abstractC0057a = c0079l.f280a;
            abstractC0057a.m173v(c0077k);
            abstractC0057a.m172u(c0077k);
        }
        hashMap.clear();
    }

    /* renamed from: x */
    public abstract C0039H mo66x(Object obj, C0039H c0039h);

    /* renamed from: A */
    public int mo59A(int i8, Object obj) {
        return i8;
    }

    /* renamed from: z */
    public long mo67z(long j8, Object obj) {
        return j8;
    }
}
