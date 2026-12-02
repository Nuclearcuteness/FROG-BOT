package p328l4;

import android.net.Uri;
import p041E6.C0916o;
import p195W6.AbstractC5444k;
import p380r4.C10786m;

/* renamed from: l4.i */
/* loaded from: classes.dex */
public final class C9583i implements InterfaceC9580f {

    /* renamed from: a */
    public final C0916o f40388a;

    /* renamed from: b */
    public final C0916o f40389b;

    /* renamed from: c */
    public final boolean f40390c;

    public C9583i(C0916o c0916o, C0916o c0916o2, boolean z8) {
        this.f40388a = c0916o;
        this.f40389b = c0916o2;
        this.f40390c = z8;
    }

    @Override // p328l4.InterfaceC9580f
    /* renamed from: a */
    public final InterfaceC9581g mo15888a(Object obj, C10786m c10786m) {
        Uri uri = (Uri) obj;
        if (AbstractC5444k.m9023c(uri.getScheme(), "http") || AbstractC5444k.m9023c(uri.getScheme(), "https")) {
            return new C9586l(uri.toString(), c10786m, this.f40388a, this.f40389b, this.f40390c);
        }
        return null;
    }
}
