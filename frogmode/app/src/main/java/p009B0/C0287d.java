package p009B0;

import android.os.Bundle;
import androidx.lifecycle.EnumC6223p;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p073I3.C1756b;
import p073I3.C1757c;
import p073I3.C1760f;
import p073I3.InterfaceC1759e;
import p073I3.InterfaceC1761g;
import p095L.C2770w;
import p106M1.AbstractC2997b;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p260e.C6924l;
import p260e.C6925m;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p313j7.C8947e;
import p313j7.EnumC8943a;
import p316k1.AbstractC8970b;
import p340m7.C10207e;
import p342n0.C10263v;
import p342n0.EnumC10262u;
import p376r.C10736d;
import p376r.C10738f;
import p384s.AbstractC10815F;
import p384s.C10833m;
import p384s.C10846z;

/* renamed from: B0.d */
/* loaded from: classes.dex */
public final class C0287d {

    /* renamed from: a */
    public boolean f934a;

    /* renamed from: b */
    public final Object f935b;

    /* renamed from: c */
    public final Object f936c;

    public C0287d(C10833m c10833m, C2770w c2770w) {
        this.f935b = c10833m;
        this.f936c = c2770w;
    }

    /* renamed from: a */
    public static final void m640a(C0287d c0287d) {
        ((C10846z) c0287d.f935b).m17462a();
        int i8 = 0;
        c0287d.f934a = false;
        C5707d c5707d = (C5707d) c0287d.f936c;
        int i9 = c5707d.f22632o;
        if (i9 > 0) {
            Object[] objArr = c5707d.f22630m;
            do {
                ((InterfaceC5040a) objArr[i8]).mo15a();
                i8++;
            } while (i8 < i9);
        }
        c5707d.m9507g();
    }

    /* renamed from: b */
    public static final void m641b(C0287d c0287d) {
        C10846z c10846z = (C10846z) c0287d.f935b;
        Object[] objArr = c10846z.f46119b;
        long[] jArr = c10846z.f46118a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128) {
                            C10263v c10263v = (C10263v) objArr[(i8 << 3) + i10];
                            c10263v.getClass();
                            EnumC10262u enumC10262u = (EnumC10262u) ((C10846z) AbstractC8970b.m15010K(c10263v).f935b).m17466e(c10263v);
                            if (enumC10262u == null) {
                                AbstractC5779a.m9578V("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            c10263v.f43734B = enumC10262u;
                        }
                        j8 >>= 8;
                    }
                    if (i9 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        c10846z.m17462a();
        c0287d.f934a = false;
        ((C5707d) c0287d.f936c).m9507g();
    }

    /* renamed from: c */
    public boolean m642c(long j8) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((C2770w) this.f936c).m5061u();
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i8);
            if (C0304u.m692a(((C0308y) obj).m751d(), j8)) {
                break;
            }
            i8++;
        }
        C0308y c0308y = (C0308y) obj;
        if (c0308y != null) {
            return c0308y.m748a();
        }
        return false;
    }

    /* renamed from: d */
    public void m643d() {
        ((C8947e) this.f935b).m14932h(new CancellationException("onBack cancelled"), true);
        ((C7636F0) this.f936c).mo13203c(null);
    }

    /* renamed from: e */
    public void m644e() {
        InterfaceC1761g interfaceC1761g = (InterfaceC1761g) this.f935b;
        AbstractC2997b mo3697h = interfaceC1761g.mo3697h();
        if (mo3697h.mo5283b() != EnumC6223p.f24877n) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        mo3697h.mo5282a(new C1756b(0, interfaceC1761g));
        C1760f c1760f = (C1760f) this.f936c;
        if (c1760f.f6283b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        mo3697h.mo5282a(new C1757c(0, c1760f));
        c1760f.f6283b = true;
        this.f934a = true;
    }

    /* renamed from: f */
    public void m645f(Bundle bundle) {
        if (!this.f934a) {
            m644e();
        }
        AbstractC2997b mo3697h = ((InterfaceC1761g) this.f935b).mo3697h();
        if (mo3697h.mo5283b().compareTo(EnumC6223p.f24879p) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + mo3697h.mo5283b()).toString());
        }
        C1760f c1760f = (C1760f) this.f936c;
        if (!c1760f.f6283b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (c1760f.f6285d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        c1760f.f6284c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        c1760f.f6285d = true;
    }

    /* renamed from: g */
    public void m646g(Bundle bundle) {
        C1760f c1760f = (C1760f) this.f936c;
        c1760f.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = c1760f.f6284c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C10738f c10738f = c1760f.f6282a;
        c10738f.getClass();
        C10736d c10736d = new C10736d(c10738f);
        c10738f.f45694o.put(c10736d, Boolean.FALSE);
        while (c10736d.hasNext()) {
            Map.Entry entry = (Map.Entry) c10736d.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC1759e) entry.getValue()).mo3269a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public C0287d(InterfaceC1761g interfaceC1761g) {
        this.f935b = interfaceC1761g;
        this.f936c = new C1760f();
    }

    public C0287d() {
        long[] jArr = AbstractC10815F.f46021a;
        this.f935b = new C10846z();
        this.f936c = new C5707d(new InterfaceC5040a[16]);
    }

    public C0287d(C10207e c10207e, boolean z8, InterfaceC5044e interfaceC5044e, C6925m c6925m) {
        this.f934a = z8;
        this.f935b = AbstractC3488b.m6384a(-2, 4, EnumC8943a.f37468m);
        this.f936c = AbstractC7635F.m13243x(c10207e, null, null, new C6924l(c6925m, interfaceC5044e, this, null), 3);
    }
}
