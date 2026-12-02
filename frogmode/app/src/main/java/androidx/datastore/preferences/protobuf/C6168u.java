package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.u */
/* loaded from: classes.dex */
public final class C6168u implements InterfaceC6117O {

    /* renamed from: b */
    public static final C6168u f24748b = new C6168u(0);

    /* renamed from: a */
    public final /* synthetic */ int f24749a;

    public /* synthetic */ C6168u(int i8) {
        this.f24749a = i8;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6117O
    /* renamed from: a */
    public final C6127Z mo10321a(Class cls) {
        switch (this.f24749a) {
            case 0:
                if (!AbstractC6174x.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C6127Z) AbstractC6174x.m10548d(cls.asSubclass(AbstractC6174x.class)).mo778c(3);
                } catch (Exception e3) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e3);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6117O
    /* renamed from: b */
    public final boolean mo10322b(Class cls) {
        switch (this.f24749a) {
            case 0:
                return AbstractC6174x.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
