package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.I */
/* loaded from: classes.dex */
public final class C6111I implements InterfaceC6117O {

    /* renamed from: a */
    public InterfaceC6117O[] f24629a;

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6117O
    /* renamed from: a */
    public final C6127Z mo10321a(Class cls) {
        for (InterfaceC6117O interfaceC6117O : this.f24629a) {
            if (interfaceC6117O.mo10322b(cls)) {
                return interfaceC6117O.mo10321a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6117O
    /* renamed from: b */
    public final boolean mo10322b(Class cls) {
        for (InterfaceC6117O interfaceC6117O : this.f24629a) {
            if (interfaceC6117O.mo10322b(cls)) {
                return true;
            }
        }
        return false;
    }
}
