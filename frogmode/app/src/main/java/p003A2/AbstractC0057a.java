package p003A2;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p037E2.C0723e;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p225a2.InterfaceC5874I;
import p288h2.C7557r;
import p335m2.C10131l;
import p335m2.C10132m;
import p335m2.InterfaceC10133n;

/* renamed from: A2.a */
/* loaded from: classes3.dex */
public abstract class AbstractC0057a {

    /* renamed from: m */
    public final ArrayList f134m = new ArrayList(1);

    /* renamed from: n */
    public final HashSet f135n = new HashSet(1);

    /* renamed from: o */
    public final C0047P f136o = new C0047P(new CopyOnWriteArrayList(), 0, (C0039H) null);

    /* renamed from: p */
    public final C10132m f137p = new C10132m(new CopyOnWriteArrayList(), 0, null);

    /* renamed from: q */
    public Looper f138q;

    /* renamed from: r */
    public AbstractC4706p0 f139r;

    /* renamed from: s */
    public C7557r f140s;

    /* renamed from: a */
    public boolean mo50a(C4662M c4662m) {
        return false;
    }

    /* renamed from: b */
    public final C0047P m164b(C0039H c0039h) {
        return new C0047P((CopyOnWriteArrayList) this.f136o.f107p, 0, c0039h);
    }

    /* renamed from: c */
    public abstract InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8);

    /* renamed from: d */
    public final void m165d(InterfaceC0040I interfaceC0040I) {
        HashSet hashSet = this.f135n;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(interfaceC0040I);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        mo166e();
    }

    /* renamed from: f */
    public final void m167f(InterfaceC0040I interfaceC0040I) {
        this.f138q.getClass();
        HashSet hashSet = this.f135n;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(interfaceC0040I);
        if (isEmpty) {
            mo168g();
        }
    }

    /* renamed from: h */
    public AbstractC4706p0 mo62h() {
        return null;
    }

    /* renamed from: i */
    public abstract C4662M mo63i();

    /* renamed from: j */
    public boolean mo64j() {
        return true;
    }

    /* renamed from: l */
    public abstract void mo162l();

    /* renamed from: m */
    public final void m169m(InterfaceC0040I interfaceC0040I, InterfaceC5874I interfaceC5874I, C7557r c7557r) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f138q;
        AbstractC3489c.m6489z(looper == null || looper == myLooper);
        this.f140s = c7557r;
        AbstractC4706p0 abstractC4706p0 = this.f139r;
        this.f134m.add(interfaceC0040I);
        if (this.f138q == null) {
            this.f138q = myLooper;
            this.f135n.add(interfaceC0040I);
            mo65o(interfaceC5874I);
        } else if (abstractC4706p0 != null) {
            m167f(interfaceC0040I);
            interfaceC0040I.mo86a(this, abstractC4706p0);
        }
    }

    /* renamed from: o */
    public abstract void mo65o(InterfaceC5874I interfaceC5874I);

    /* renamed from: p */
    public final void m170p(AbstractC4706p0 abstractC4706p0) {
        this.f139r = abstractC4706p0;
        ArrayList arrayList = this.f134m;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((InterfaceC0040I) obj).mo86a(this, abstractC4706p0);
        }
    }

    /* renamed from: r */
    public abstract void mo52r(InterfaceC0037F interfaceC0037F);

    /* renamed from: s */
    public final void m171s(InterfaceC0040I interfaceC0040I) {
        ArrayList arrayList = this.f134m;
        arrayList.remove(interfaceC0040I);
        if (!arrayList.isEmpty()) {
            m165d(interfaceC0040I);
            return;
        }
        this.f138q = null;
        this.f139r = null;
        this.f140s = null;
        this.f135n.clear();
        mo53t();
    }

    /* renamed from: t */
    public abstract void mo53t();

    /* renamed from: u */
    public final void m172u(InterfaceC10133n interfaceC10133n) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f137p.f43385c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C10131l c10131l = (C10131l) it.next();
            if (c10131l.f43382b == interfaceC10133n) {
                copyOnWriteArrayList.remove(c10131l);
            }
        }
    }

    /* renamed from: v */
    public final void m173v(InterfaceC0048Q interfaceC0048Q) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f136o.f107p;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C0046O c0046o = (C0046O) it.next();
            if (c0046o.f103b == interfaceC0048Q) {
                copyOnWriteArrayList.remove(c0046o);
            }
        }
    }

    /* renamed from: w */
    public void mo54w(C4662M c4662m) {
    }

    /* renamed from: e */
    public void mo166e() {
    }

    /* renamed from: g */
    public void mo168g() {
    }
}
