package p187V7;

import android.support.v4.media.session.C6062z;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import p003A2.C0070g0;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p169T7.AbstractC4587d;
import p169T7.C4588e;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p304j$.util.stream.Stream;

/* renamed from: V7.q */
/* loaded from: classes3.dex */
public abstract class AbstractC5065q implements Cloneable {

    /* renamed from: o */
    public static final List f20496o = Collections.EMPTY_LIST;

    /* renamed from: m */
    public C5060l f20497m;

    /* renamed from: n */
    public int f20498n;

    /* renamed from: A */
    public abstract String mo8254A();

    /* renamed from: B */
    public String mo8255B() {
        return mo8242y();
    }

    /* renamed from: C */
    public String mo8245C() {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        AbstractC4069E1.m7223i(C6062z.m10066U(this, C4806a.m7962e(m7970c)), this);
        return AbstractC4814i.m7980m(m7970c);
    }

    /* renamed from: D */
    public abstract void mo8239D(C4806a c4806a, C5055g c5055g);

    /* renamed from: E */
    public final C5056h m8284E() {
        for (AbstractC5065q abstractC5065q = this; abstractC5065q != null; abstractC5065q = abstractC5065q.f20497m) {
            if (abstractC5065q instanceof C5056h) {
                return (C5056h) abstractC5065q;
            }
        }
        return null;
    }

    /* renamed from: F */
    public abstract C5060l mo8256F();

    /* renamed from: G */
    public final AbstractC5065q m8285G() {
        if (this.f20497m == null || m8292O() <= 0) {
            return null;
        }
        return (AbstractC5065q) ((ArrayList) this.f20497m.mo8273q()).get(this.f20498n - 1);
    }

    /* renamed from: H */
    public final void m8286H() {
        C5060l c5060l = this.f20497m;
        if (c5060l != null) {
            c5060l.mo8278I(this);
        }
    }

    /* renamed from: I */
    public void mo8278I(AbstractC5065q abstractC5065q) {
        AbstractC4587d.m7625C(abstractC5065q.f20497m == this);
        C5060l c5060l = (C5060l) this;
        if (c5060l.f20479q.f20474m) {
            ((ArrayList) mo8273q()).remove(abstractC5065q.f20498n);
        } else {
            ((ArrayList) mo8273q()).remove(abstractC5065q);
        }
        c5060l.f20479q.f20474m = false;
        abstractC5065q.f20497m = null;
    }

    /* renamed from: J */
    public final void m8287J(AbstractC5065q abstractC5065q) {
        abstractC5065q.getClass();
        C5060l c5060l = abstractC5065q.f20497m;
        if (c5060l != null) {
            c5060l.mo8278I(abstractC5065q);
        }
        abstractC5065q.f20497m = (C5060l) this;
    }

    /* renamed from: K */
    public final void m8288K(AbstractC5065q abstractC5065q) {
        AbstractC4587d.m7631I(abstractC5065q);
        if (this.f20497m == null) {
            this.f20497m = abstractC5065q.f20497m;
        }
        AbstractC4587d.m7631I(this.f20497m);
        C5060l c5060l = this.f20497m;
        c5060l.getClass();
        AbstractC4587d.m7625C(this.f20497m == c5060l);
        if (this == abstractC5065q) {
            return;
        }
        C5060l c5060l2 = abstractC5065q.f20497m;
        if (c5060l2 != null) {
            c5060l2.mo8278I(abstractC5065q);
        }
        int m8292O = m8292O();
        ((ArrayList) c5060l.mo8273q()).set(m8292O, abstractC5065q);
        abstractC5065q.f20497m = c5060l;
        abstractC5065q.f20498n = m8292O;
        this.f20497m = null;
        c5060l.f20479q.m8251a();
    }

    /* renamed from: L */
    public final AbstractC5065q m8289L() {
        AbstractC5065q abstractC5065q = this;
        while (true) {
            C5060l c5060l = abstractC5065q.f20497m;
            if (c5060l == null) {
                return abstractC5065q;
            }
            abstractC5065q = c5060l;
        }
    }

    /* renamed from: M */
    public final void m8290M(String str) {
        AbstractC4587d.m7631I(str);
        mo8272p(str);
    }

    /* renamed from: N */
    public final void m8291N(int i8) {
        this.f20498n = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O */
    public final int m8292O() {
        C5060l c5060l = this.f20497m;
        if (c5060l != null) {
            C5059k c5059k = c5060l.f20479q;
            if (!c5059k.f20474m) {
                int size = c5059k.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((AbstractC5065q) c5060l.f20479q.get(i8)).f20498n = i8;
                }
                c5060l.f20479q.f20474m = true;
            }
        }
        return this.f20498n;
    }

    /* renamed from: P */
    public final void m8293P(C0070g0 c0070g0) {
        AbstractC4069E1.m7223i(c0070g0, this);
    }

    /* renamed from: a */
    public String mo8282a(String str) {
        AbstractC4587d.m7629G(str);
        if (!mo8274u() || mo8268j().m8234p(str) == -1) {
            return "";
        }
        String mo8269k = mo8269k();
        String m8229k = mo8268j().m8229k(str);
        Pattern pattern = AbstractC4814i.f19076d;
        String replaceAll = pattern.matcher(mo8269k).replaceAll("");
        String replaceAll2 = pattern.matcher(m8229k).replaceAll("");
        try {
            try {
                return AbstractC4814i.m7981n(new URL(replaceAll), replaceAll2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(replaceAll2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return AbstractC4814i.f19075c.matcher(replaceAll2).find() ? replaceAll2 : "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m8294b(int i8, AbstractC5065q... abstractC5065qArr) {
        AbstractC4587d.m7631I(abstractC5065qArr);
        if (abstractC5065qArr.length == 0) {
            return;
        }
        List mo8273q = mo8273q();
        C5060l mo8256F = abstractC5065qArr[0].mo8256F();
        if (mo8256F != null && mo8256F.f20479q.size() == abstractC5065qArr.length) {
            List mo8273q2 = mo8256F.mo8273q();
            int length = abstractC5065qArr.length;
            while (true) {
                int i9 = length - 1;
                if (length <= 0) {
                    int size = mo8256F.f20479q.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((AbstractC5065q) mo8256F.f20479q.get(i10)).f20497m = null;
                    }
                    mo8256F.f20479q.clear();
                    mo8273q.addAll(i8, Arrays.asList(abstractC5065qArr));
                    int length2 = abstractC5065qArr.length;
                    while (true) {
                        int i11 = length2 - 1;
                        if (length2 <= 0) {
                            ((C5060l) this).f20479q.f20474m = false;
                            return;
                        } else {
                            abstractC5065qArr[i11].f20497m = (C5060l) this;
                            length2 = i11;
                        }
                    }
                } else if (abstractC5065qArr[i9] != ((ArrayList) mo8273q2).get(i9)) {
                    break;
                } else {
                    length = i9;
                }
            }
        }
        for (AbstractC5065q abstractC5065q : abstractC5065qArr) {
            if (abstractC5065q == null) {
                throw new C4588e("Array must not contain any null objects");
            }
        }
        for (AbstractC5065q abstractC5065q2 : abstractC5065qArr) {
            m8287J(abstractC5065q2);
        }
        mo8273q.addAll(i8, Arrays.asList(abstractC5065qArr));
        ((C5060l) this).f20479q.f20474m = false;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    /* renamed from: h */
    public String mo8283h(String str) {
        AbstractC4587d.m7631I(str);
        if (!mo8274u()) {
            return "";
        }
        String m8229k = mo8268j().m8229k(str);
        return m8229k.length() > 0 ? m8229k : str.startsWith("abs:") ? mo8282a(str.substring(4)) : "";
    }

    /* renamed from: j */
    public abstract C5051c mo8268j();

    /* renamed from: k */
    public abstract String mo8269k();

    /* renamed from: l */
    public abstract int mo8270l();

    /* renamed from: m */
    public final List m8295m() {
        if (mo8270l() == 0) {
            return f20496o;
        }
        List mo8273q = mo8273q();
        ArrayList arrayList = new ArrayList(mo8273q.size());
        arrayList.addAll(mo8273q);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // 
    /* renamed from: n */
    public AbstractC5065q mo8241n() {
        AbstractC5065q mo8271o = mo8271o(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(mo8271o);
        while (!linkedList.isEmpty()) {
            AbstractC5065q abstractC5065q = (AbstractC5065q) linkedList.remove();
            int mo8270l = abstractC5065q.mo8270l();
            for (int i8 = 0; i8 < mo8270l; i8++) {
                List mo8273q = abstractC5065q.mo8273q();
                AbstractC5065q mo8271o2 = ((AbstractC5065q) mo8273q.get(i8)).mo8271o(abstractC5065q);
                mo8273q.set(i8, mo8271o2);
                linkedList.add(mo8271o2);
            }
        }
        return mo8271o;
    }

    /* renamed from: o */
    public AbstractC5065q mo8271o(AbstractC5065q abstractC5065q) {
        C5056h m8284E;
        try {
            AbstractC5065q abstractC5065q2 = (AbstractC5065q) super.clone();
            abstractC5065q2.f20497m = (C5060l) abstractC5065q;
            abstractC5065q2.f20498n = abstractC5065q == null ? 0 : m8292O();
            if (abstractC5065q == null && !(this instanceof C5056h) && (m8284E = m8284E()) != null) {
                C5056h c5056h = new C5056h(m8284E.f20478p.f22191m, m8284E.mo8269k(), m8284E.f20471w);
                C5051c c5051c = m8284E.f20480r;
                if (c5051c != null) {
                    c5056h.f20480r = c5051c.clone();
                }
                c5056h.f20470v = m8284E.f20470v.clone();
                abstractC5065q2.f20497m = c5056h;
                ((ArrayList) c5056h.mo8273q()).add(abstractC5065q2);
            }
            return abstractC5065q2;
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* renamed from: p */
    public abstract void mo8272p(String str);

    /* renamed from: q */
    public abstract List mo8273q();

    /* renamed from: s */
    public final AbstractC5065q m8296s() {
        if (mo8270l() == 0) {
            return null;
        }
        return (AbstractC5065q) mo8273q().get(0);
    }

    /* renamed from: t */
    public final boolean m8297t(String str) {
        AbstractC4587d.m7631I(str);
        if (!mo8274u()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (mo8268j().m8234p(substring) != -1 && !mo8282a(substring).isEmpty()) {
                return true;
            }
        }
        return mo8268j().m8234p(str) != -1;
    }

    public String toString() {
        return mo8245C();
    }

    /* renamed from: u */
    public abstract boolean mo8274u();

    /* renamed from: v */
    public final boolean m8298v(String str) {
        return mo8255B().equals(str);
    }

    /* renamed from: w */
    public final C5060l m8299w() {
        AbstractC5065q abstractC5065q = this;
        do {
            abstractC5065q = abstractC5065q.m8300x();
            if (abstractC5065q == null) {
                return null;
            }
        } while (!(abstractC5065q instanceof C5060l));
        return (C5060l) abstractC5065q;
    }

    /* renamed from: x */
    public final AbstractC5065q m8300x() {
        C5060l c5060l = this.f20497m;
        if (c5060l == null) {
            return null;
        }
        List mo8273q = c5060l.mo8273q();
        int m8292O = m8292O() + 1;
        ArrayList arrayList = (ArrayList) mo8273q;
        if (arrayList.size() > m8292O) {
            return (AbstractC5065q) arrayList.get(m8292O);
        }
        return null;
    }

    /* renamed from: y */
    public abstract String mo8242y();

    /* renamed from: z */
    public final Stream m8301z() {
        return AbstractC4002a.m7157H(this, AbstractC5065q.class);
    }
}
