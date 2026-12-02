package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p108M3.InterfaceC3001b;
import p166T3.C4491G;
import p166T3.C4500a;
import p166T3.C4521v;
import p174U3.C4757s;
import p195W6.AbstractC5444k;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC3001b {

    /* renamed from: a */
    public static final String f25388a = C4521v.m7576g("WrkMgrInitializer");

    @Override // p108M3.InterfaceC3001b
    /* renamed from: a */
    public final List mo5295a() {
        return Collections.EMPTY_LIST;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r2 = r5.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (p174U3.C4757s.f18816l != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        p174U3.C4757s.f18816l = p174U3.AbstractC4759u.m7860B(r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        p174U3.C4757s.f18815k = p174U3.C4757s.f18816l;
     */
    @Override // p108M3.InterfaceC3001b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5296b(Context context) {
        C4521v.m7575e().m7577a(f25388a, "Initializing WorkManager with default configuration.");
        C4500a c4500a = new C4500a(new C4491G());
        AbstractC5444k.m9028h(context, "context");
        synchronized (C4757s.f18817m) {
            try {
                C4757s c4757s = C4757s.f18815k;
                if (c4757s != null && C4757s.f18816l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return C4757s.m7851g(context);
    }
}
