package p004A3;

import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.C6193P;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p268f0.InterfaceC7061c;

/* renamed from: A3.a */
/* loaded from: classes.dex */
public final class C0127a extends AbstractC6201Y {

    /* renamed from: b */
    public final String f502b = "SaveableStateHolder_BackStackEntryKey";

    /* renamed from: c */
    public final UUID f503c;

    /* renamed from: d */
    public WeakReference f504d;

    public C0127a(C6193P c6193p) {
        Object obj;
        LinkedHashMap linkedHashMap = c6193p.f24824a;
        try {
            obj = linkedHashMap.get("SaveableStateHolder_BackStackEntryKey");
        } catch (ClassCastException unused) {
            linkedHashMap.remove("SaveableStateHolder_BackStackEntryKey");
            AbstractC0203L.m524y(c6193p.f24826c.remove("SaveableStateHolder_BackStackEntryKey"));
            c6193p.f24827d.remove("SaveableStateHolder_BackStackEntryKey");
            obj = null;
        }
        UUID uuid = (UUID) obj;
        if (uuid == null) {
            uuid = UUID.randomUUID();
            c6193p.m10570b(uuid, this.f502b);
        }
        this.f503c = uuid;
    }

    @Override // androidx.lifecycle.AbstractC6201Y
    /* renamed from: d */
    public final void mo359d() {
        WeakReference weakReference = this.f504d;
        if (weakReference == null) {
            AbstractC5444k.m9032l("saveableStateHolderRef");
            throw null;
        }
        InterfaceC7061c interfaceC7061c = (InterfaceC7061c) weakReference.get();
        if (interfaceC7061c != null) {
            interfaceC7061c.mo1557e(this.f503c);
        }
        WeakReference weakReference2 = this.f504d;
        if (weakReference2 != null) {
            weakReference2.clear();
        } else {
            AbstractC5444k.m9032l("saveableStateHolderRef");
            throw null;
        }
    }
}
