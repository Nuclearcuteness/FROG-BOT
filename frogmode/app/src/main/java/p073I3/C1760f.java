package p073I3;

import android.os.Bundle;
import androidx.lifecycle.C6218k;
import java.util.Iterator;
import java.util.Map;
import p195W6.AbstractC5444k;
import p376r.C10734b;
import p376r.C10735c;
import p376r.C10738f;

/* renamed from: I3.f */
/* loaded from: classes.dex */
public final class C1760f {

    /* renamed from: b */
    public boolean f6283b;

    /* renamed from: c */
    public Bundle f6284c;

    /* renamed from: d */
    public boolean f6285d;

    /* renamed from: e */
    public C1755a f6286e;

    /* renamed from: a */
    public final C10738f f6282a = new C10738f();

    /* renamed from: f */
    public boolean f6287f = true;

    /* renamed from: a */
    public final Bundle m3839a(String str) {
        AbstractC5444k.m9028h(str, "key");
        if (!this.f6285d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f6284c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f6284c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f6284c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f6284c = null;
        return bundle2;
    }

    /* renamed from: b */
    public final InterfaceC1759e m3840b() {
        String str;
        InterfaceC1759e interfaceC1759e;
        Iterator it = this.f6282a.iterator();
        do {
            C10734b c10734b = (C10734b) it;
            if (!c10734b.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) c10734b.next();
            AbstractC5444k.m9027g(entry, "components");
            str = (String) entry.getKey();
            interfaceC1759e = (InterfaceC1759e) entry.getValue();
        } while (!AbstractC5444k.m9023c(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return interfaceC1759e;
    }

    /* renamed from: c */
    public final void m3841c(String str, InterfaceC1759e interfaceC1759e) {
        Object obj;
        AbstractC5444k.m9028h(interfaceC1759e, "provider");
        C10738f c10738f = this.f6282a;
        C10735c mo17206a = c10738f.mo17206a(str);
        if (mo17206a != null) {
            obj = mo17206a.f45686n;
        } else {
            C10735c c10735c = new C10735c(str, interfaceC1759e);
            c10738f.f45695p++;
            C10735c c10735c2 = c10738f.f45693n;
            if (c10735c2 == null) {
                c10738f.f45692m = c10735c;
                c10738f.f45693n = c10735c;
            } else {
                c10735c2.f45687o = c10735c;
                c10735c.f45688p = c10735c2;
                c10738f.f45693n = c10735c;
            }
            obj = null;
        }
        if (((InterfaceC1759e) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* renamed from: d */
    public final void m3842d() {
        if (!this.f6287f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C1755a c1755a = this.f6286e;
        if (c1755a == null) {
            c1755a = new C1755a(this);
        }
        this.f6286e = c1755a;
        try {
            C6218k.class.getDeclaredConstructor(null);
            C1755a c1755a2 = this.f6286e;
            if (c1755a2 != null) {
                c1755a2.m3838b(C6218k.class.getName());
            }
        } catch (NoSuchMethodException e3) {
            throw new IllegalArgumentException("Class " + C6218k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
        }
    }
}
