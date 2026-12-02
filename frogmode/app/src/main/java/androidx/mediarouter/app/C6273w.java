package androidx.mediarouter.app;

import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.w */
/* loaded from: classes3.dex */
public final class C6273w {

    /* renamed from: a */
    public final Object f25241a;

    /* renamed from: b */
    public final int f25242b;

    public C6273w(Object obj) {
        this.f25241a = obj;
        if (obj instanceof String) {
            this.f25242b = 1;
        } else {
            if (!(obj instanceof C12066A)) {
                throw new IllegalArgumentException();
            }
            this.f25242b = 2;
        }
    }
}
