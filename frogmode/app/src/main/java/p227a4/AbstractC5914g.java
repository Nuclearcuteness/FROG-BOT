package p227a4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import p008B.C0208P;
import p050F6.AbstractC1147p;
import p109M4.RunnableC3045h0;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p263e4.ExecutorC6943a;
import p266e7.AbstractC7049p;
import p290h4.C7572c;
import p333m0.AbstractC10108l;
import p408v0.C11424c;
import p442z0.AbstractC12295c;
import p445z3.AbstractC12377S;
import p445z3.AbstractC12403y;
import p445z3.C12385g;
import p445z3.C12400v;

/* renamed from: a4.g */
/* loaded from: classes.dex */
public abstract class AbstractC5914g {

    /* renamed from: a */
    public final Object f23362a;

    /* renamed from: b */
    public final Object f23363b;

    /* renamed from: c */
    public final Object f23364c;

    /* renamed from: d */
    public Object f23365d;

    /* renamed from: e */
    public final Object f23366e;

    public AbstractC5914g(Context context, C6507p c6507p) {
        this.f23362a = c6507p;
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "context.applicationContext");
        this.f23363b = applicationContext;
        this.f23364c = new Object();
        this.f23366e = new LinkedHashSet();
    }

    /* renamed from: a */
    public AbstractC12403y mo366a() {
        LinkedHashMap linkedHashMap;
        AbstractC12403y mo367b = mo367b();
        mo367b.getClass();
        Iterator it = ((LinkedHashMap) this.f23364c).entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = mo367b.f52359q;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            C12385g c12385g = (C12385g) entry.getValue();
            AbstractC5444k.m9028h(str, "argumentName");
            AbstractC5444k.m9028h(c12385g, "argument");
            linkedHashMap.put(str, c12385g);
        }
        ArrayList arrayList = (ArrayList) this.f23365d;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C12400v c12400v = (C12400v) obj;
            AbstractC5444k.m9028h(c12400v, "navDeepLink");
            ArrayList m16132k0 = AbstractC10108l.m16132k0(linkedHashMap, new C0208P(29, c12400v));
            if (!m16132k0.isEmpty()) {
                throw new IllegalArgumentException(("Deep link " + c12400v.f52335a + " can't be used to open destination " + mo367b + ".\nFollowing required arguments are missing: " + m16132k0).toString());
            }
            mo367b.f52357o.add(c12400v);
        }
        Iterator it2 = ((LinkedHashMap) this.f23366e).entrySet().iterator();
        if (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            ((Number) entry2.getKey()).intValue();
            if (entry2.getValue() != null) {
                throw new ClassCastException();
            }
            AbstractC5444k.m9028h(null, "action");
            throw null;
        }
        String str2 = (String) this.f23363b;
        if (str2 != null) {
            if (AbstractC7049p.m12354c1(str2)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String concat = "android-app://androidx.navigation/".concat(str2);
            AbstractC5444k.m9028h(concat, "uriPattern");
            ArrayList m16132k02 = AbstractC10108l.m16132k0(linkedHashMap, new C11424c(7, new C12400v(concat)));
            if (!m16132k02.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str2 + "\" for destination " + mo367b + ". Following required arguments are missing: " + m16132k02).toString());
            }
            mo367b.f52362t = AbstractC12295c.m19507B(new C7572c(9, concat));
            mo367b.f52360r = concat.hashCode();
            mo367b.f52361s = str2;
        }
        return mo367b;
    }

    /* renamed from: b */
    public AbstractC12403y mo367b() {
        return ((AbstractC12377S) this.f23362a).mo361a();
    }

    /* renamed from: c */
    public abstract Object mo9783c();

    /* renamed from: d */
    public void m9791d(Object obj) {
        synchronized (this.f23364c) {
            Object obj2 = this.f23365d;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f23365d = obj;
                ((ExecutorC6943a) ((C6507p) this.f23362a).f26252d).execute(new RunnableC3045h0(AbstractC1147p.m2332r1((LinkedHashSet) this.f23366e), 2, this));
            }
        }
    }

    /* renamed from: e */
    public abstract void mo9788e();

    /* renamed from: f */
    public abstract void mo9789f();

    public AbstractC5914g(AbstractC12377S abstractC12377S, String str) {
        this.f23362a = abstractC12377S;
        this.f23363b = str;
        this.f23364c = new LinkedHashMap();
        this.f23365d = new ArrayList();
        this.f23366e = new LinkedHashMap();
    }
}
