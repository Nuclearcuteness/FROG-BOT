package p306j0;

import android.view.autofill.AutofillManager;
import p070I0.AbstractC1573U;
import p070I0.C1660z;

/* renamed from: j0.a */
/* loaded from: classes.dex */
public final class C8883a implements InterfaceC8884b {

    /* renamed from: a */
    public final C1660z f37177a;

    /* renamed from: b */
    public final C8888f f37178b;

    /* renamed from: c */
    public final AutofillManager f37179c;

    public C8883a(C1660z c1660z, C8888f c8888f) {
        Object systemService;
        this.f37177a = c1660z;
        this.f37178b = c8888f;
        systemService = c1660z.getContext().getSystemService((Class<Object>) AbstractC1573U.m3462j());
        AutofillManager m3461i = AbstractC1573U.m3461i(systemService);
        if (m3461i == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f37179c = m3461i;
        c1660z.setImportantForAutofill(1);
    }
}
