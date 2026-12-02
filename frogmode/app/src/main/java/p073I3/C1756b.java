package p073I3;

import android.os.Bundle;
import androidx.lifecycle.C6196T;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.C6218k;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p251d.AbstractActivityC6803m;
import p251d.C6798h;

/* renamed from: I3.b */
/* loaded from: classes.dex */
public final class C1756b implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ int f6278m;

    /* renamed from: n */
    public final Object f6279n;

    public /* synthetic */ C1756b(int i8, Object obj) {
        this.f6278m = i8;
        this.f6279n = obj;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        switch (this.f6278m) {
            case 0:
                if (enumC6222o != EnumC6222o.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC6230w.mo3697h().mo5286e(this);
                InterfaceC1761g interfaceC1761g = (InterfaceC1761g) this.f6279n;
                Bundle m3839a = interfaceC1761g.mo3691b().m3839a("androidx.savedstate.Restarter");
                if (m3839a == null) {
                    return;
                }
                ArrayList<String> stringArrayList = m3839a.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                int size = stringArrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    String str = stringArrayList.get(i8);
                    i8++;
                    String str2 = str;
                    try {
                        Class<? extends U> asSubclass = Class.forName(str2, false, C1756b.class.getClassLoader()).asSubclass(InterfaceC1758d.class);
                        AbstractC5444k.m9027g(asSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(null);
                                AbstractC5444k.m9027g(newInstance, "{\n                constr…wInstance()\n            }");
                                ((C6218k) ((InterfaceC1758d) newInstance)).m10598a(interfaceC1761g);
                            } catch (Exception e3) {
                                throw new RuntimeException(AbstractC5147m.m8427F("Failed to instantiate ", str2), e3);
                            }
                        } catch (NoSuchMethodException e8) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e8);
                        }
                    } catch (ClassNotFoundException e9) {
                        throw new RuntimeException(AbstractC5147m.m8443n("Class ", str2, " wasn't found"), e9);
                    }
                }
                return;
            case 1:
                if (enumC6222o == EnumC6222o.ON_CREATE) {
                    interfaceC6230w.mo3697h().mo5286e(this);
                    ((C6196T) this.f6279n).m10584b();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC6222o).toString());
                }
            default:
                AbstractActivityC6803m abstractActivityC6803m = (AbstractActivityC6803m) this.f6279n;
                if (abstractActivityC6803m.f27272q == null) {
                    C6798h c6798h = (C6798h) abstractActivityC6803m.getLastNonConfigurationInstance();
                    if (c6798h != null) {
                        abstractActivityC6803m.f27272q = c6798h.f27244a;
                    }
                    if (abstractActivityC6803m.f27272q == null) {
                        abstractActivityC6803m.f27272q = new C6208c0();
                    }
                }
                abstractActivityC6803m.f37197m.mo5286e(this);
                return;
        }
    }
}
