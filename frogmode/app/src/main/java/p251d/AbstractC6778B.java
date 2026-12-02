package p251d;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;

/* renamed from: d.B */
/* loaded from: classes.dex */
public abstract class AbstractC6778B {

    /* renamed from: a */
    public boolean f27202a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f27203b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public AbstractC5442i f27204c;

    public AbstractC6778B(boolean z8) {
        this.f27202a = z8;
    }

    /* renamed from: b */
    public abstract void mo3598b();

    /* renamed from: c */
    public void mo3599c(C6792b c6792b) {
        AbstractC5444k.m9028h(c6792b, "backEvent");
    }

    /* renamed from: d */
    public void mo3600d(C6792b c6792b) {
        AbstractC5444k.m9028h(c6792b, "backEvent");
    }

    /* renamed from: e */
    public final void m12106e() {
        Iterator it = this.f27203b.iterator();
        while (it.hasNext()) {
            ((InterfaceC6793c) it.next()).cancel();
        }
    }

    /* renamed from: a */
    public void mo3597a() {
    }
}
