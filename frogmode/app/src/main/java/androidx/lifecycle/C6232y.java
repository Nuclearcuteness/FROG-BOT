package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p071I1.C1708s;
import p106M1.AbstractC2997b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p367q.C10654b;
import p376r.C10733a;
import p376r.C10734b;
import p376r.C10735c;
import p376r.C10736d;

/* renamed from: androidx.lifecycle.y */
/* loaded from: classes.dex */
public final class C6232y extends AbstractC2997b {

    /* renamed from: b */
    public final boolean f24889b;

    /* renamed from: c */
    public C10733a f24890c;

    /* renamed from: d */
    public EnumC6223p f24891d;

    /* renamed from: e */
    public final WeakReference f24892e;

    /* renamed from: f */
    public int f24893f;

    /* renamed from: g */
    public boolean f24894g;

    /* renamed from: h */
    public boolean f24895h;

    /* renamed from: i */
    public final ArrayList f24896i;

    /* renamed from: j */
    public final C9528m0 f24897j;

    public C6232y(InterfaceC6230w interfaceC6230w) {
        super(1);
        this.f24889b = true;
        this.f24890c = new C10733a();
        EnumC6223p enumC6223p = EnumC6223p.f24877n;
        this.f24891d = enumC6223p;
        this.f24896i = new ArrayList();
        this.f24892e = new WeakReference(interfaceC6230w);
        this.f24897j = AbstractC9502Z.m15748b(enumC6223p);
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: a */
    public final void mo5282a(InterfaceC6229v interfaceC6229v) {
        InterfaceC6228u c6219l;
        Object obj;
        InterfaceC6230w interfaceC6230w;
        ArrayList arrayList = this.f24896i;
        int i8 = 1;
        AbstractC5444k.m9028h(interfaceC6229v, "observer");
        m10602j("addObserver");
        EnumC6223p enumC6223p = this.f24891d;
        EnumC6223p enumC6223p2 = EnumC6223p.f24876m;
        if (enumC6223p != enumC6223p2) {
            enumC6223p2 = EnumC6223p.f24877n;
        }
        C6231x c6231x = new C6231x();
        HashMap hashMap = AbstractC6178A.f24768a;
        boolean z8 = interfaceC6229v instanceof InterfaceC6228u;
        boolean z9 = interfaceC6229v instanceof InterfaceC6211e;
        if (z8 && z9) {
            c6219l = new C6214g((InterfaceC6211e) interfaceC6229v, (InterfaceC6228u) interfaceC6229v);
        } else if (z9) {
            c6219l = new C6214g((InterfaceC6211e) interfaceC6229v, null);
        } else if (z8) {
            c6219l = (InterfaceC6228u) interfaceC6229v;
        } else {
            Class<?> cls = interfaceC6229v.getClass();
            if (AbstractC6178A.m10558b(cls) == 2) {
                Object obj2 = AbstractC6178A.f24769b.get(cls);
                AbstractC5444k.m9025e(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC6178A.m10557a((Constructor) list.get(0), interfaceC6229v);
                    throw null;
                }
                int size = list.size();
                InterfaceC6216i[] interfaceC6216iArr = new InterfaceC6216i[size];
                if (size > 0) {
                    AbstractC6178A.m10557a((Constructor) list.get(0), interfaceC6229v);
                    throw null;
                }
                c6219l = new C1708s(i8, interfaceC6216iArr);
            } else {
                c6219l = new C6219l(interfaceC6229v);
            }
        }
        c6231x.f24888b = c6219l;
        c6231x.f24887a = enumC6223p2;
        C10733a c10733a = this.f24890c;
        C10735c mo17206a = c10733a.mo17206a(interfaceC6229v);
        if (mo17206a != null) {
            obj = mo17206a.f45686n;
        } else {
            HashMap hashMap2 = c10733a.f45681q;
            C10735c c10735c = new C10735c(interfaceC6229v, c6231x);
            c10733a.f45695p++;
            C10735c c10735c2 = c10733a.f45693n;
            if (c10735c2 == null) {
                c10733a.f45692m = c10735c;
                c10733a.f45693n = c10735c;
            } else {
                c10735c2.f45687o = c10735c;
                c10735c.f45688p = c10735c2;
                c10733a.f45693n = c10735c;
            }
            hashMap2.put(interfaceC6229v, c10735c);
            obj = null;
        }
        if (((C6231x) obj) == null && (interfaceC6230w = (InterfaceC6230w) this.f24892e.get()) != null) {
            boolean z10 = this.f24893f != 0 || this.f24894g;
            EnumC6223p m10601i = m10601i(interfaceC6229v);
            this.f24893f++;
            while (c6231x.f24887a.compareTo(m10601i) < 0 && this.f24890c.f45681q.containsKey(interfaceC6229v)) {
                arrayList.add(c6231x.f24887a);
                C6220m c6220m = EnumC6222o.Companion;
                EnumC6223p enumC6223p3 = c6231x.f24887a;
                c6220m.getClass();
                AbstractC5444k.m9028h(enumC6223p3, "state");
                int ordinal = enumC6223p3.ordinal();
                EnumC6222o enumC6222o = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : EnumC6222o.ON_RESUME : EnumC6222o.ON_START : EnumC6222o.ON_CREATE;
                if (enumC6222o == null) {
                    throw new IllegalStateException("no event up from " + c6231x.f24887a);
                }
                c6231x.m10600a(interfaceC6230w, enumC6222o);
                arrayList.remove(arrayList.size() - 1);
                m10601i = m10601i(interfaceC6229v);
            }
            if (!z10) {
                m10606n();
            }
            this.f24893f--;
        }
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: b */
    public final EnumC6223p mo5283b() {
        return this.f24891d;
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: e */
    public final void mo5286e(InterfaceC6229v interfaceC6229v) {
        AbstractC5444k.m9028h(interfaceC6229v, "observer");
        m10602j("removeObserver");
        this.f24890c.mo17207b(interfaceC6229v);
    }

    /* renamed from: i */
    public final EnumC6223p m10601i(InterfaceC6229v interfaceC6229v) {
        C6231x c6231x;
        HashMap hashMap = this.f24890c.f45681q;
        C10735c c10735c = hashMap.containsKey(interfaceC6229v) ? ((C10735c) hashMap.get(interfaceC6229v)).f45688p : null;
        EnumC6223p enumC6223p = (c10735c == null || (c6231x = (C6231x) c10735c.f45686n) == null) ? null : c6231x.f24887a;
        ArrayList arrayList = this.f24896i;
        EnumC6223p enumC6223p2 = arrayList.isEmpty() ? null : (EnumC6223p) AbstractC5147m.m8441l(1, arrayList);
        EnumC6223p enumC6223p3 = this.f24891d;
        AbstractC5444k.m9028h(enumC6223p3, "state1");
        if (enumC6223p == null || enumC6223p.compareTo(enumC6223p3) >= 0) {
            enumC6223p = enumC6223p3;
        }
        return (enumC6223p2 == null || enumC6223p2.compareTo(enumC6223p) >= 0) ? enumC6223p : enumC6223p2;
    }

    /* renamed from: j */
    public final void m10602j(String str) {
        if (this.f24889b) {
            C10654b.m17147y0().f45402a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC5147m.m8443n("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* renamed from: k */
    public final void m10603k(EnumC6222o enumC6222o) {
        AbstractC5444k.m9028h(enumC6222o, "event");
        m10602j("handleLifecycleEvent");
        m10604l(enumC6222o.m10599a());
    }

    /* renamed from: l */
    public final void m10604l(EnumC6223p enumC6223p) {
        EnumC6223p enumC6223p2 = this.f24891d;
        if (enumC6223p2 == enumC6223p) {
            return;
        }
        EnumC6223p enumC6223p3 = EnumC6223p.f24877n;
        EnumC6223p enumC6223p4 = EnumC6223p.f24876m;
        if (enumC6223p2 == enumC6223p3 && enumC6223p == enumC6223p4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC6223p + ", but was " + this.f24891d + " in component " + this.f24892e.get()).toString());
        }
        this.f24891d = enumC6223p;
        if (this.f24894g || this.f24893f != 0) {
            this.f24895h = true;
            return;
        }
        this.f24894g = true;
        m10606n();
        this.f24894g = false;
        if (this.f24891d == enumC6223p4) {
            this.f24890c = new C10733a();
        }
    }

    /* renamed from: m */
    public final void m10605m(EnumC6223p enumC6223p) {
        AbstractC5444k.m9028h(enumC6223p, "state");
        m10602j("setCurrentState");
        m10604l(enumC6223p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r12.f24895h = false;
        r12.f24897j.m15772i(r12.f24891d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10606n() {
        InterfaceC6230w interfaceC6230w = (InterfaceC6230w) this.f24892e.get();
        if (interfaceC6230w == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C10733a c10733a = this.f24890c;
            if (c10733a.f45695p != 0) {
                C10735c c10735c = c10733a.f45692m;
                AbstractC5444k.m9025e(c10735c);
                EnumC6223p enumC6223p = ((C6231x) c10735c.f45686n).f24887a;
                C10735c c10735c2 = this.f24890c.f45693n;
                AbstractC5444k.m9025e(c10735c2);
                EnumC6223p enumC6223p2 = ((C6231x) c10735c2.f45686n).f24887a;
                if (enumC6223p == enumC6223p2 && this.f24891d == enumC6223p2) {
                    break;
                }
                this.f24895h = false;
                EnumC6223p enumC6223p3 = this.f24891d;
                C10735c c10735c3 = this.f24890c.f45692m;
                AbstractC5444k.m9025e(c10735c3);
                if (enumC6223p3.compareTo(((C6231x) c10735c3.f45686n).f24887a) < 0) {
                    C10733a c10733a2 = this.f24890c;
                    C10734b c10734b = new C10734b(c10733a2.f45693n, c10733a2.f45692m, 1);
                    c10733a2.f45694o.put(c10734b, Boolean.FALSE);
                    while (c10734b.hasNext() && !this.f24895h) {
                        Map.Entry entry = (Map.Entry) c10734b.next();
                        AbstractC5444k.m9027g(entry, "next()");
                        InterfaceC6229v interfaceC6229v = (InterfaceC6229v) entry.getKey();
                        C6231x c6231x = (C6231x) entry.getValue();
                        while (c6231x.f24887a.compareTo(this.f24891d) > 0 && !this.f24895h && this.f24890c.f45681q.containsKey(interfaceC6229v)) {
                            C6220m c6220m = EnumC6222o.Companion;
                            EnumC6223p enumC6223p4 = c6231x.f24887a;
                            c6220m.getClass();
                            AbstractC5444k.m9028h(enumC6223p4, "state");
                            int ordinal = enumC6223p4.ordinal();
                            EnumC6222o enumC6222o = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EnumC6222o.ON_PAUSE : EnumC6222o.ON_STOP : EnumC6222o.ON_DESTROY;
                            if (enumC6222o == null) {
                                throw new IllegalStateException("no event down from " + c6231x.f24887a);
                            }
                            this.f24896i.add(enumC6222o.m10599a());
                            c6231x.m10600a(interfaceC6230w, enumC6222o);
                            ArrayList arrayList = this.f24896i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                C10735c c10735c4 = this.f24890c.f45693n;
                if (!this.f24895h && c10735c4 != null && this.f24891d.compareTo(((C6231x) c10735c4.f45686n).f24887a) > 0) {
                    C10733a c10733a3 = this.f24890c;
                    c10733a3.getClass();
                    C10736d c10736d = new C10736d(c10733a3);
                    c10733a3.f45694o.put(c10736d, Boolean.FALSE);
                    while (c10736d.hasNext() && !this.f24895h) {
                        Map.Entry entry2 = (Map.Entry) c10736d.next();
                        InterfaceC6229v interfaceC6229v2 = (InterfaceC6229v) entry2.getKey();
                        C6231x c6231x2 = (C6231x) entry2.getValue();
                        while (c6231x2.f24887a.compareTo(this.f24891d) < 0 && !this.f24895h && this.f24890c.f45681q.containsKey(interfaceC6229v2)) {
                            this.f24896i.add(c6231x2.f24887a);
                            C6220m c6220m2 = EnumC6222o.Companion;
                            EnumC6223p enumC6223p5 = c6231x2.f24887a;
                            c6220m2.getClass();
                            AbstractC5444k.m9028h(enumC6223p5, "state");
                            int ordinal2 = enumC6223p5.ordinal();
                            EnumC6222o enumC6222o2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : EnumC6222o.ON_RESUME : EnumC6222o.ON_START : EnumC6222o.ON_CREATE;
                            if (enumC6222o2 == null) {
                                throw new IllegalStateException("no event up from " + c6231x2.f24887a);
                            }
                            c6231x2.m10600a(interfaceC6230w, enumC6222o2);
                            ArrayList arrayList2 = this.f24896i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
