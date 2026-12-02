package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* renamed from: androidx.datastore.preferences.protobuf.J */
/* loaded from: classes.dex */
public final class C6112J {

    /* renamed from: b */
    public static final C6168u f24630b = new C6168u(1);

    /* renamed from: a */
    public final Object f24631a;

    public C6112J(C6150l c6150l) {
        AbstractC6103A.m10311a(c6150l, "output");
        this.f24631a = c6150l;
        c6150l.f24720l = this;
    }

    /* renamed from: a */
    public void m10323a(int i8, Object obj, InterfaceC6129a0 interfaceC6129a0) {
        C6150l c6150l = (C6150l) this.f24631a;
        c6150l.m10511m0(i8, 3);
        interfaceC6129a0.mo10350b((AbstractC6128a) obj, c6150l.f24720l);
        c6150l.m10511m0(i8, 4);
    }

    public C6112J() {
        C6125X c6125x = C6125X.f24658c;
        Object obj = f24630b;
        try {
            obj = (InterfaceC6117O) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
        }
        InterfaceC6117O[] interfaceC6117OArr = {C6168u.f24748b, obj};
        C6111I c6111i = new C6111I();
        c6111i.f24629a = interfaceC6117OArr;
        Charset charset = AbstractC6103A.f24613a;
        this.f24631a = c6111i;
    }
}
