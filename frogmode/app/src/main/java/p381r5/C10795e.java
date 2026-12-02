package p381r5;

import android.content.Context;
import p101L5.C2967i;
import p397t5.C11136c;
import p397t5.InterfaceC11135b;
import p438y5.C12272i;

/* renamed from: r5.e */
/* loaded from: classes3.dex */
public final class C10795e implements InterfaceC11135b {

    /* renamed from: m */
    public final /* synthetic */ int f45969m;

    /* renamed from: n */
    public final C11136c f45970n;

    public /* synthetic */ C10795e(C11136c c11136c, int i8) {
        this.f45969m = i8;
        this.f45970n = c11136c;
    }

    @Override // p033D6.InterfaceC0639a
    public final Object get() {
        switch (this.f45969m) {
            case 0:
                return new C10794d((Context) this.f45970n.f47413m, new C2967i(3), new C2967i(2));
            case 1:
                String packageName = ((Context) this.f45970n.f47413m).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            default:
                return new C12272i(Integer.valueOf(C12272i.f51848p).intValue(), (Context) this.f45970n.f47413m, "com.google.android.datatransport.events");
        }
    }
}
