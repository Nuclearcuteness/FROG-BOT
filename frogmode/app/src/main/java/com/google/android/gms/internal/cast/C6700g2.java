package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.g2 */
/* loaded from: classes3.dex */
public final class C6700g2 implements InterfaceC6572A2 {

    /* renamed from: b */
    public static final C6700g2 f27043b = new C6700g2(0);

    /* renamed from: a */
    public final /* synthetic */ int f27044a;

    public /* synthetic */ C6700g2(int i8) {
        this.f27044a = i8;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6572A2
    /* renamed from: a */
    public final C6608J2 mo11683a(Class cls) {
        switch (this.f27044a) {
            case 0:
                if (!AbstractC6708i2.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C6608J2) AbstractC6708i2.m12005k(cls.asSubclass(AbstractC6708i2.class)).mo11682h(3, null);
                } catch (Exception e3) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e3);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6572A2
    /* renamed from: b */
    public final boolean mo11684b(Class cls) {
        switch (this.f27044a) {
            case 0:
                return AbstractC6708i2.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
